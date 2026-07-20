package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.User;

import java.util.ArrayList;
import java.util.List;

public class UserRepositoryImpl implements UserRepository {
    private int count;
    private List<User> users = new ArrayList<>();

    @Override
    public User save(User user) {
        if (isNew(user)) {
            saveNew(user);
        } else {
            updateUser(user);
        }
        return user;
    }
    private void updateUser(User user) {
        deleteById(user.getId());
        users.add(user);
    }

    private void saveNew(User user) {
        user.setId(++count);
        users.add(user);
    }

    private boolean isNew(User user) {
        if (user.getId() == 0) {
            return true;
        }
        return false;
    }

    public void deleteById(int id) {

        delete(findById(id));

    }

    @Override
    public void delete(User user) {
        users.remove(user);
    }

    @Override
    public void deleteAll() {
        users.clear();
    }

    @Override
    public long count() {
        return users.size();
    }

    @Override
    public User findById(int id) {
        for (User user : users) {
            if (user.getId() == id) {
                return user;
            }
        }
        return null;
    }

    public String findByUsername(String joel) {

    }
}