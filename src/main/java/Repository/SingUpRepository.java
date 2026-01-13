package Repository;

import model.dto.Users;

public interface SingUpRepository {

    boolean saveUser(Users user);


    boolean emailExists(String email);
}