package Repository;

import model.dto.Users;

public interface LoginRepository {

    Users findUserByEmail(String email);
}
