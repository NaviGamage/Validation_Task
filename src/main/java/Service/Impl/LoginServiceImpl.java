package Service.Impl;

import Repository.LoginRepository;
import Repository.Impl.LoginRepositoryImpl;
import Service.LoginService;
import at.favre.lib.crypto.bcrypt.BCrypt;
import model.dto.Users;

public class LoginServiceImpl implements LoginService {

    private final LoginRepository loginRepository;

    public LoginServiceImpl() {
        this.loginRepository = new LoginRepositoryImpl();
    }

    @Override
    public Users authenticate(String email, String password) {
        // Find user by email
        Users user = loginRepository.findUserByEmail(email);

        if (user == null) {
            return null; // User not found
        }

        // Verify password using BCrypt
        BCrypt.Result result = BCrypt.verifyer().verify(password.toCharArray(), user.getPasswordHash());

        if (result.verified) {
            return user; // Authentication successful
        }

        return null; // Password incorrect
    }

    @Override
    public boolean isValidEmail(String email) {
        return email != null && email.endsWith("@gmail.com");
    }
}