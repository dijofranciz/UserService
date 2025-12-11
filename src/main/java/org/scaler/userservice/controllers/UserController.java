package org.scaler.userservice.controllers;

import org.scaler.userservice.dtos.LoginRequestDTO;
import org.scaler.userservice.dtos.SignUpRequestDTO;
import org.scaler.userservice.dtos.TokenDTO;
import org.scaler.userservice.dtos.UserDTO;
import org.scaler.userservice.models.User;
import org.scaler.userservice.services.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public UserDTO signUp(@RequestBody SignUpRequestDTO requestDTO) {
        User user = userService.signup(
                requestDTO.getName(),
                requestDTO.getEmail(),
                requestDTO.getPassword()
        );

        return UserDTO.from(user);

    }

    @PostMapping("/login")
    public TokenDTO login(@RequestBody LoginRequestDTO requestDTO){
        return null;
    }

    @GetMapping("/validate/{tokenValue}")
    public UserDTO validateToken(@PathVariable("tokenValue") String tokenValue){
        return null;
    }

    @GetMapping("/logout")
    public void logout(){

    }
}
