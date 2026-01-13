package Service;

import model.dto.Users;

public interface SingUpService {

    boolean registerUser(String firstName, String lastName, String email, String password);


    boolean isValidEmail(String email);


    boolean emailExists(String email);


    boolean isValidPassword(String password);

    String getPasswordError(String password);
}