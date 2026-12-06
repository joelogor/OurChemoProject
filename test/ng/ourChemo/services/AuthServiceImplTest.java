package ng.ourChemo.services;

import ng.ourChemo.data.models.User;
import ng.ourChemo.data.repositories.UserRepositoryImpl;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.requests.UserLoginRequest;
import ng.ourChemo.dtos.requests.UserLogoutRequest;
import ng.ourChemo.dtos.responses.RegisterUserResponse;
import ng.ourChemo.dtos.responses.UserLoginResponse;
import ng.ourChemo.dtos.responses.UserLogoutResponse;
import ng.ourChemo.exceptions.AuthException;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class AuthServiceImplTest {
    private AuthService authService;
    private UserRepositoryImpl userRepository;

    @BeforeMethod
    public void setUp() {
        userRepository = new UserRepositoryImpl();
        userRepository.deleteAll();
        authService = new AuthServiceImpl();
    }

    @Test
    public void registerStoresUserAndNormalizesUsername() {
        RegisterUserResponse response = authService.registerChemist(registerRequest("Jay", "1234", "Joel Ogor"));

        assertEquals(response.getUsername(), "jay");
        assertEquals(response.getFullName(), "Joel Ogor");
        assertEquals(userRepository.count(), 1);
        assertNotNull(userRepository.findByUsername("jay"));
    }

    @Test
    public void registerRejectsDuplicateUsernameIgnoringCase() {
        authService.registerChemist(registerRequest("Jay", "1234", "Joel Ogor"));

        assertThrows(AuthException.class,
                () -> authService.registerChemist(registerRequest("JAY", "5678", "Another User")));
        assertEquals(userRepository.count(), 1);
    }

    @Test
    public void registerRejectsMissingRequiredFields() {
        RegisterUserRequest request = registerRequest(" ", "1234", "Joel Ogor");

        assertThrows(AuthException.class, () -> authService.registerChemist(request));
        assertEquals(userRepository.count(), 0);
    }

    @Test
    public void loginReturnsLoggedInUserAndUpdatesStoredState() {
        authService.registerChemist(registerRequest("Jay", "1234", "Joel Ogor"));

        UserLoginResponse response = authService.login(loginRequest("jay", "1234"));

        assertEquals(response.getUsername(), "jay");
        assertTrue(response.isLoggedIn());
        User user = userRepository.findByUsername("jay");
        assertNotNull(user);
        assertTrue(user.isLoggedIn());
    }

    @Test
    public void loginRejectsUnknownUsername() {
        assertThrows(AuthException.class, () -> authService.login(loginRequest("missing", "1234")));
    }

    @Test
    public void loginRejectsIncorrectPassword() {
        authService.registerChemist(registerRequest("Jay", "1234", "Joel Ogor"));

        assertThrows(AuthException.class, () -> authService.login(loginRequest("jay", "wrong")));
        assertFalse(userRepository.findByUsername("jay").isLoggedIn());
    }

    @Test
    public void logoutMarksUserAsLoggedOut() {
        authService.registerChemist(registerRequest("Jay", "1234", "Joel Ogor"));
        authService.login(loginRequest("jay", "1234"));
        UserLogoutRequest request = new UserLogoutRequest();
        request.setUsername("jay");

        UserLogoutResponse response = authService.logout(request);

        assertEquals(response.getUsername(), "jay");
        assertTrue(response.isLoggedOut());
        assertFalse(userRepository.findByUsername("jay").isLoggedIn());
    }

    @Test
    public void logoutRejectsUnknownUsername() {
        UserLogoutRequest request = new UserLogoutRequest();
        request.setUsername("missing");

        assertThrows(AuthException.class, () -> authService.logout(request));
    }

    private RegisterUserRequest registerRequest(String username, String password, String fullName) {
        RegisterUserRequest request = new RegisterUserRequest();
        request.setUsername(username);
        request.setPassword(password);
        request.setFullName(fullName);
        return request;
    }

    private UserLoginRequest loginRequest(String username, String password) {
        UserLoginRequest request = new UserLoginRequest();
        request.setUsername(username);
        request.setPassword(password);
        return request;
    }
}
