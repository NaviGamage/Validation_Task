package model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Users {
        private int id;
        private String firstName;
        private String lastName;
        private String email;
        private String passwordHash;


        public Users(String firstName, String lastName, String email, String passwordHash) {
                this.firstName = firstName;
                this.lastName = lastName;
                this.email = email;
                this.passwordHash = passwordHash;
        }
}
