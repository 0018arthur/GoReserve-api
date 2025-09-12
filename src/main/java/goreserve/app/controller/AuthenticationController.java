package goreserve.app.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import goreserve.app.dto.LoginRequest;
import goreserve.app.dto.LoginResponse;
import goreserve.app.dto.RegisterUserRequest;
import goreserve.app.entity.Utilisateur;
import goreserve.app.serviceImpl.AuthenticationService;
import goreserve.app.serviceImpl.JwtService;


@RequestMapping("goreserve/v1/auth")
@RestController
@CrossOrigin(origins = "*")
public class AuthenticationController {
    private final JwtService jwtService;
    
    private final AuthenticationService authenticationService;
    
    private final RedisTemplate<String, Object> redisTemplate;


    public AuthenticationController(JwtService jwtService, AuthenticationService authenticationService, RedisTemplate<String, Object> redisTemplate) {
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
        this.redisTemplate = redisTemplate;
    }

    @PostMapping("/signup")
    public ResponseEntity<Utilisateur> register(@RequestBody RegisterUserRequest registerUserDto) {
    	Utilisateur registeredUser = authenticationService.signup(registerUserDto);

        return ResponseEntity.ok(registeredUser);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> authenticate(@RequestBody LoginRequest loginUserDto) {
    	Utilisateur authenticatedUser = authenticationService.authenticate(loginUserDto);

        String jwtToken = jwtService.generateToken(authenticatedUser);
        
        
        LoginResponse loginResponse = new LoginResponse().setToken(jwtToken).setExpiresIn(jwtService.getExpirationTime());

        return ResponseEntity.ok(loginResponse);
    }
    
 

    @PostMapping("/logout/{userId}")
    public ResponseEntity<Map<String, Object>> logoutAndClearCache(@PathVariable UUID userId) {
        String redisKey = "user::" + userId;
        Boolean deleted = redisTemplate.delete(redisKey);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Déconnexion réussie");
        response.put("cacheDeleted", deleted);
        System.out.println("Déconnexion réussie. Cache supprimé");

        return ResponseEntity.ok(response);
    }
    
}
