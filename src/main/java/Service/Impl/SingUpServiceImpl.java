package Service.Impl;

import Repository.SingUpRepository;
import Repository.Impl.SingUpRepositoryImpl;
import Service.SingUpService;
import at.favre.lib.crypto.bcrypt.BCrypt;
import model.dto.Users;

public class SingUpServiceImpl implements SingUpService {

    private final SingUpRepository singUpRepository;

    public SingUpServiceImpl() {
        this.singUpRepository = new SingUpRepositoryImpl();
    }

    @Override
    public boolean registerUser(String firstName, String lastName, String email, String password) {
        // Hash the password using BCrypt
        String hashedPassword = BCrypt.withDefaults().hashToString(12, password.toCharArray());

        // Create user object
        Users newUser = new Users(firstName, lastName, email, hashedPassword);

        // Save to database
        return singUpRepository.saveUser(newUser);
    }

    @Override
    public boolean isValidEmail(String email) {
        return email != null && email.endsWith("@gmail.com");
    }

    @Override
    public boolean emailExists(String email) {
        return singUpRepository.emailExists(email);
    }

    @Override
    public boolean isValidPassword(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }

        boolean hasUppercase = false;
        boolean hasLowercase = false;
        boolean hasSpecial = false;

        String specialChars = "!@#$%^&*";

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUppercase = true;
            if (Character.isLowerCase(c)) hasLowercase = true;
            if (specialChars.indexOf(c) >= 0) hasSpecial = true;
        }

        return hasUppercase && hasLowercase && hasSpecial;
    }

    @Override
    public String getPasswordError(String password) {
        if (password == null || password.isEmpty()) {
            return "Password cannot be empty";
        }
        if (password.length() < 8) {
            return "Password must be at least 8 characters long";
        }

        boolean hasUppercase = false;
        boolean hasLowercase = false;
        boolean hasSpecial = false;

        String specialChars = "!@#$%^&*";

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUppercase = true;
            if (Character.isLowerCase(c)) hasLowercase = true;
            if (specialChars.indexOf(c) >= 0) hasSpecial = true;
        }

        if (!hasUppercase) {
            return "Password must contain at least one uppercase letter";
        }
        if (!hasLowercase) {
            return "Password must contain at least one lowercase letter";
        }
        if (!hasSpecial) {
            return "Password must contain at least one special character (!@#$%^&*)";
        }

        return null; // Password is valid
    }
}