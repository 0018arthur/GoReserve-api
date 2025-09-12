package goreserve.app.serviceImpl;


import org.springframework.stereotype.Service;

import goreserve.app.dto.RegisterUserRequest;
import goreserve.app.entity.PieceIdentite;
import goreserve.app.entity.Utilisateur;
import goreserve.app.enums.Role;
import goreserve.app.enums.TypeDeDemande;
import goreserve.app.repository.UtilisateurRepository;
import jakarta.transaction.Transactional;

import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Transactional
@Service
public class UtilisateurService {
	
	    private final UtilisateurRepository utilisateurRepository;
	    private final PasswordEncoder passwordEncoder;

	    public UtilisateurService(UtilisateurRepository utilisateurRepository,PasswordEncoder passwordEncoder) {
	        this.utilisateurRepository = utilisateurRepository;
	        this.passwordEncoder = passwordEncoder;
	    }

	    public List<Utilisateur> allUsers() {
	        List<Utilisateur> users = new ArrayList<>();

	        utilisateurRepository.findAll().forEach(users::add);

	        return users;
	    }
	    
	    public Utilisateur updateUser(RegisterUserRequest registerUserDto, UUID trackingId) {
	    	Utilisateur utilisateur = utilisateurRepository.findByTrackingId(trackingId).orElseThrow(()-> new RuntimeException("L'identifiant n'existe pas"));
	    	utilisateur.setNom(registerUserDto.getNom());
	    	utilisateur.setPrenom(registerUserDto.getPrenom());
	    	utilisateur.setAdresse(registerUserDto.getAdresse());
	    	utilisateur.setTelephone(registerUserDto.getTelephone());
	    	utilisateur.setEmail(registerUserDto.getEmail());
	    	utilisateur.setRole(Role.valueOf(registerUserDto.getRole().toUpperCase()));
	    	utilisateur.setTypeDeDemande(TypeDeDemande.valueOf(registerUserDto.getTypeDeDemande().toUpperCase()));
	    	utilisateur.setPassword(registerUserDto.getPassword());
	    	utilisateur.setSoumisFormulaireDemande(registerUserDto.isSoumisFormulaireDemande());
	    	Utilisateur user = utilisateurRepository.save(utilisateur);
	    	return user;
	    }
	    
	    public Utilisateur getUserById(UUID trackingId) {
	        return utilisateurRepository.findByTrackingId(trackingId)
	                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable avec l'id : " + trackingId));
	    }

	
}
