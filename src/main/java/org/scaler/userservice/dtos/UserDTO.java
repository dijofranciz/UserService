package org.scaler.userservice.dtos;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.scaler.userservice.models.Role;
import org.scaler.userservice.models.User;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {

    private Long id;
    private String email;
    private List<Role> roles;

    public static UserDTO from(User user) {
        if(user == null) return null;
        return new UserDTO(user.getId(), user.getEmail(), user.getRoles());
    }
}
