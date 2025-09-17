package be.mateo.clubstack.clubstack_backend.controller;

import be.mateo.clubstack.clubstack_backend.model.User;
import be.mateo.clubstack.clubstack_backend.payload.request.AuthenticationRequest;
import be.mateo.clubstack.clubstack_backend.payload.request.RegisterRequest;
import be.mateo.clubstack.clubstack_backend.payload.response.AuthenticationResponse;
import be.mateo.clubstack.clubstack_backend.service.UserService;
import be.mateo.clubstack.clubstack_backend.service.security.AuthenticationService;
import be.mateo.clubstack.clubstack_backend.service.security.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;


@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthenticationController {

    private final JwtService jwtService;
    private final UserService userService;
    private final AuthenticationService authenticationService;

    public AuthenticationController(JwtService jwtService, UserService userService, AuthenticationService authenticationService) {
        this.jwtService = jwtService;
        this.userService = userService;
        this.authenticationService = authenticationService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthenticationResponse> register(@RequestBody RegisterRequest request) {
        AuthenticationResponse authenticationResponse = authenticationService.register(request);
        return ResponseEntity.ok(authenticationResponse);
    }

    @PostMapping("/authenticate")
    public ResponseEntity<AuthenticationResponse> authenticate(@RequestBody AuthenticationRequest request) {
        AuthenticationResponse authenticationResponse = authenticationService.authenticate(request);
        return ResponseEntity.ok(authenticationResponse);
    }

    @GetMapping("/info")
    public ResponseEntity<Optional<User>> getUserInfo(HttpServletRequest request) {
        String token = request.getHeader("Authorization");

        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);

            String email = jwtService.extractUserName(token);

            if (email != null) {
                Optional<User> gebruiker = userService.findByEmail(email);

                if (gebruiker != null) {
                    return ResponseEntity.ok(gebruiker);
                }
            }
        }

        return ResponseEntity.status(401).body(null);
    }
}

