package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.User;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertEquals;

public class UserRepositoryImplTest {

    @Test
    public void newRepositoryShouldBeEmptyTest(){

        UserRepository userRepository = new UserRepositoryImpl();
        assertEquals(0,userRepository.count());
    }
    @Test
    public void saveNewUser_countIsOneTest(){

        UserRepository userRepository = new UserRepositoryImpl();
        User user = new User("joel", "1234", "Joel Ebuka");
        userRepository.save(user);
        assertEquals(1,userRepository.count());
    }
    @Test
    public void newUserRepo_FindUserByID_returns_User() {
        UserRepository userRepository = new UserRepositoryImpl();
        User user = new User("joel", "1234", "Joel Ebuka");
        userRepository.save(user);
        assertEquals(1, userRepository.count());

        assertEquals(user, userRepository.findById(1));
    }


    @Test
    public void updateUser_findUserByid_returns_updatedUser() {
        UserRepository userRepository = new UserRepositoryImpl();
        User user = new User("joel", "1234", "Joel Ebuka");
        userRepository.save(user);
        assertEquals(1, userRepository.count());

        User userTwo = new User("joel", "1234", "Joel Ebuka");
        userRepository.save(userTwo);
        assertEquals(2, userRepository.count());

        userRepository.save(user);
        assertEquals(user, userRepository.findById(1));
        assertEquals(2, userRepository.count());
    }


    @Test
    public void saveTwoUsers_deleteAll_findUserReturnsNull() {
        UserRepository userRepository = new UserRepositoryImpl();
        User user = new User("joel", "1234", "Joel Ebuka");
        userRepository.save(user);
        assertEquals(1, userRepository.count());

        User userTwo = new User("joel", "1234", "Joel Ebuka");
        userRepository.save(userTwo);
        assertEquals(2, userRepository.count());

        userRepository.save(user);
        userRepository.deleteAll();
        assertEquals(null, userRepository.findById(1));
        assertEquals(0, userRepository.count());
    }

    @Test
    public void saveTwoUsers_deleteByID_findUserReturnsNull() {
        UserRepository userRepository = new UserRepositoryImpl();
        User user = new User("joel", "1234", "Joel Ebuka");
        userRepository.save(user);
        assertEquals(1, userRepository.count());

        int id = user.getId();
        userRepository.delete(user);
        assertEquals(null, userRepository.findById(id));
        assertEquals(0, userRepository.count());
    }
    
    @Test
    public void saveUserCountIsOne_findByUsername(){
        UserRepositoryImpl userRepository = new UserRepositoryImpl();
        User user = new User("joel", "1234", "Joel Ebuka");
        userRepository.save(user);
        assertEquals("joel", userRepository.findByUsername("joel"));

        
    }

}

