package goreserve.app.dto;


public class RegisterUserRequest {
	
	private String email;
    
    private String password;
    
    private String nom;
    
    private String prenom;
    
    private String adresse;
    
    private String telephone;
    
    private String role;
    
    private String typeDeDemande;
    
    private boolean soumisFormulaireDemande;


	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}


	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	public String getAdresse() {
		return adresse;
	}

	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}

	public String getTelephone() {
		return telephone;
	}

	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public boolean isSoumisFormulaireDemande() {
		return soumisFormulaireDemande;
	}

	public void setSoumisFormulaireDemande(boolean soumisFormulaireDemande) {
		this.soumisFormulaireDemande = soumisFormulaireDemande;
	}

	public String getTypeDeDemande() {
		return typeDeDemande;
	}

	public void setTypeDeDemande(String typeDeDemande) {
		this.typeDeDemande = typeDeDemande;
	}
    
	
    
}
