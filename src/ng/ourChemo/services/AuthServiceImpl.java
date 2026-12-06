package ng.ourChemo.services;

import ng.ourChemo.data.models.User;
import ng.ourChemo.data.repositories.UserRepository;
import ng.ourChemo.data.repositories.UserRepositoryImpl;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.requests.UserLoginRequest;
import ng.ourChemo.dtos.requests.UserLogoutRequest;
import ng.ourChemo.dtos.responses.RegisterUserResponse;
import ng.ourChemo.dtos.responses.UserLoginResponse;
import ng.ourChemo.dtos.responses.UserLogoutResponse;
import ng.ourChemo.exceptions.AuthException;
import ng.ourChemo.utils.Mapper;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService{
    private final UserRepository userRepository = new UserRepositoryImpl();

    @Override
    public RegisterUserResponse registerChemist(RegisterUserRequest request) {

        if(request.getUsername() == null || request.getUsername().isBlank()){
            throw new AuthException("Username is required");
        }
        if(request.getFullName() == null || request.getFullName().isBlank()){
            throw new AuthException("FullName is required");
        }
        if(request.getPassword() == null || request.getPassword().isBlank()){
            throw new AuthException("Password is required");
        }
        request.setUsername(request.getUsername().toLowerCase());
        User user = userRepository.findByUsername(request.getUsername());
        if (user != null ) {
            throw new AuthException("Username " + request.getUsername() + " already exists");
        }

        RegisterUserResponse response = new RegisterUserResponse();
        response.setFullName(request.getFullName());
        response.setUsername(request.getUsername());
        userRepository.save(Mapper.mapToUser(request));
        return response;
    }

    @Override
    public UserLoginResponse login(UserLoginRequest request) {
        if(request.getUsername() == null || request.getUsername().isBlank()){
            throw new AuthException("Invalid details");
        }
        if(request.getPassword() == null || request.getPassword().isBlank()){
            throw new AuthException("Invalid details");
        }
        User user = userRepository.findByUsername(request.getUsername().trim());
        if(user == null){
            throw new AuthException("Username " + request.getUsername() + "does not exist");
        }
        if(!user.getPassword().equals(request.getPassword())){
            throw new AuthException("incorrect Password");
        }


        user.setLoggedIn(true);
        userRepository.save(user);
        UserLoginResponse response = new UserLoginResponse();
        response.setUsername(user.getUsername().toLowerCase());
        response.setLoggedIn(user.isLoggedIn());
        return response;
    }

    @Override
    public UserLogoutResponse logout(UserLogoutRequest request) {
        User user = userRepository.findByUsername(request.getUsername().trim());
        if (user == null) {
            throw new AuthException("User not found");
        }
        user.setLoggedIn(false);
        UserLogoutResponse response = new UserLogoutResponse();
        response.setUsername(user.getUsername().toLowerCase());
        response.setLoggedOut(true);
        return response;
    }

}