package goreserve.app.serviceImpl;


import java.util.UUID;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import goreserve.app.dto.LoginRequest;
import goreserve.app.dto.RegisterUserRequest;
import goreserve.app.entity.Utilisateur;
import goreserve.app.enums.Role;
import goreserve.app.enums.TypeDeDemande;
import goreserve.app.repository.UtilisateurRepository;
import jakarta.transaction.Transactional;

@Service
public class AuthenticationService {
    private final UtilisateurRepository utilisateurRepository;
    
    private final PasswordEncoder passwordEncoder;
    
    private final AuthenticationManager authenticationManager;

    public AuthenticationService(
    		UtilisateurRepository utilisateurRepository,
        AuthenticationManager authenticationManager,
        PasswordEncoder passwordEncoder
    ) {
        this.authenticationManager = authenticationManager;
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
    }
    
    @Transactional
    public Utilisateur signup(RegisterUserRequest registerUserDto) {
    	Utilisateur utilisateur = new Utilisateur();
    	utilisateur.setNom(registerUserDto.getNom());
    	utilisateur.setPrenom(registerUserDto.getPrenom());
    	utilisateur.setAdresse("");
    	utilisateur.setTelephone(registerUserDto.getTelephone());
    	utilisateur.setEmail(registerUserDto.getEmail());
    	utilisateur.setRole(Role.CLIENT);
    	utilisateur.setTypeDeDemande(TypeDeDemande.AUCUN);
    	utilisateur.setTrackingId(UUID.randomUUID());
    	utilisateur.setPassword(passwordEncoder.encode(registerUserDto.getPassword()));

        return utilisateurRepository.save(utilisateur);
    }

    public Utilisateur authenticate(LoginRequest input) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        input.getEmail(),
                        input.getPassword()
                )
        );

        return utilisateurRepository.findByEmail(input.getEmail())
                .orElseThrow();
    }
}