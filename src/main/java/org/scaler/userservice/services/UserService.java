package org.scaler.userservice.services;

import org.scaler.userservice.dtos.SignUpRequestDTO;
import org.scaler.userservice.dtos.UserDTO;
import org.scaler.userservice.models.Token;
import org.scaler.userservice.models.User;

public interface UserService {

    User signup(String name, String email, String password);

    Token login(String email, String password);

    User validateToken(String tokenValue);
}
