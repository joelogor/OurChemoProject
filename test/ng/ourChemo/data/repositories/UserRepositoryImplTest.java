package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.User;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertEquals;

public class UserRepositoryImplTest {
    UserRepository userRepository;

    @BeforeMethod
    public void Setup(){
        userRepository = new UserRepositoryImpl();
        userRepository.deleteAll();

    }

    @Test
    public void newRepositoryShouldBeEmptyTest(){


        assertEquals(0,userRepository.count());
    }
    @Test
    public void saveNewUser_countIsOneTest(){


        User user = new User("joel", "1234", "Joel Ebuka");
        userRepository.save(user);
        assertEquals(1,userRepository.count());
    }
    @Test
    public void newUserRepo_FindUserByID_returns_User() {

        User user = new User("joel", "1234", "Joel Ebuka");
        userRepository.save(user);
        assertEquals(1, userRepository.count());

        assertEquals(user, userRepository.findById(1));
    }


    @Test
    public void updateUser_findUserByid_returns_updatedUser() {

        User user = new User("joel", "1234", "Joel Ebuka");
        userRepository.save(user);
        assertEquals(1, userRepository.count());

        User userTwo = new User("joel1", "1234", "Joel2 Ebuka");
        userRepository.save(userTwo);
        assertEquals(2, userRepository.count());
        int id = user.getId();

        userRepository.save(user);

        assertEquals(user, userRepository.findById(id));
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
        assertEquals(user, userRepository.findByUsername("joel"));


    }

}
