package ng.ourChemo.dtos.requests;

public class RegisterUserRequest {

    private String username;
    private String password;
    private String fullName;

    public void setUsernameString(String username) {
        this.username = username;
    }
    public void setPassword(String password) {
        this.password = password;
    }


    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getFullName() {
        return fullName;
    }
}