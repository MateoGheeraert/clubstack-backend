package be.mateo.clubstack.clubstack_backend.controller;

import be.mateo.clubstack.clubstack_backend.exceptions.ResourceNotFoundException;
import be.mateo.clubstack.clubstack_backend.response.UserResponse;
import be.mateo.clubstack.clubstack_backend.service.UserService;
import be.mateo.clubstack.clubstack_backend.service.security.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/users")
@CrossOrigin(origins = "*")
public class UserController {
    private final UserService userService;
    private final JwtService jwtService;


    public UserController(UserService userService, JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<UserResponse> users = userService.getAllUsers()
                .stream()
                .map(UserResponse::new)
                .collect(Collectors.toList());

        if (users.isEmpty()) {
            throw new ResourceNotFoundException("User niet gevonden!");
        }

        return ResponseEntity.ok(users);
    }

}
