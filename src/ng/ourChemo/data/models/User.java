package ng.ourChemo.data.models;

import lombok.Data;

@Data
public class User {

    private String username;
    private String password;
    private String fullName;
    private int id;
    private boolean isLoggedIn;

    public User() {
    }

    public User(String username, String password, String fullName) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
    }


}
