package goreserve.app.controller;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import goreserve.app.dto.RegisterUserRequest;
import goreserve.app.dto.TableRestaurantRequest;
import goreserve.app.dto.TableRestaurantResponse;
import goreserve.app.entity.Utilisateur;
import goreserve.app.serviceImpl.UtilisateurService;

import java.util.List;
import java.util.UUID;

@RequestMapping("goreserve/v1/users")
@RestController
public class UtilisateurController {
	
	    private final UtilisateurService utilisateurService;

	    public UtilisateurController(UtilisateurService utilisateurService) {
	        this.utilisateurService = utilisateurService;
	    }

	    @GetMapping("/me")
	    public ResponseEntity<Utilisateur> authenticatedUser() {
	        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

	        Utilisateur currentUser = (Utilisateur) authentication.getPrincipal();

	        return ResponseEntity.ok(currentUser);
	    }

	    @GetMapping("/")
	    public ResponseEntity<List<Utilisateur>> allUsers() {
	        List <Utilisateur> users = utilisateurService.allUsers();

	        return ResponseEntity.ok(users);
	    }
	    
	    
	    @PutMapping("/updateUser/{id}")
	    public ResponseEntity<Utilisateur> updateTable(@RequestBody RegisterUserRequest userRequest, @PathVariable("id") UUID trackingId) {
	        Utilisateur user  = utilisateurService.updateUser(userRequest, trackingId);
	        return new ResponseEntity<>(user, HttpStatus.OK);
	    }
	    
	    @GetMapping("/{id}")
	    public ResponseEntity<Utilisateur> getUserById(@PathVariable("id") UUID trackingId) {
	        Utilisateur user = utilisateurService.getUserById(trackingId);
	        return ResponseEntity.ok(user);
	    }

	
}
