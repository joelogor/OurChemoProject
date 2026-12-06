package ng.ourChemo.dtos.requests;

import lombok.Data;

@Data
public class UserLoginRequest {
    private String password;
    private String username;


}
