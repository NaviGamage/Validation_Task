package Service;

import model.dto.Users;

public interface LoginService {

    Users authenticate(String email, String password);

    boolean isValidEmail(String email);
}