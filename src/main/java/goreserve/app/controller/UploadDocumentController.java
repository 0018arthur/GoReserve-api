package goreserve.app.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import goreserve.app.entity.DocumentLicenceExploitation;
import goreserve.app.entity.Etablissement;
import goreserve.app.repository.DocumentLicenceExploitationRepository;
import goreserve.app.repository.EtablissementRepository;

@RestController
@RequestMapping("goreserve/v1/UploadDocumentLicenceExploitation/upload-multiple/")
@CrossOrigin(origins = "*")
public class UploadDocumentController {
	
	private final String UPLOAD_DIR = "src/main/resources/static/assets/documentLicenceExploitation/";
	private EtablissementRepository etablissementRepository; 
	private DocumentLicenceExploitationRepository documentLicenceExploitationRepository;
	
	public UploadDocumentController(EtablissementRepository etablissementRepository, DocumentLicenceExploitationRepository documentLicenceExploitationRepository) {
        this.etablissementRepository = etablissementRepository;
        this.documentLicenceExploitationRepository = documentLicenceExploitationRepository;
    }
	
	@PostMapping("{x}")
	public ResponseEntity<?> uploadDocument(@PathVariable("x") UUID x,
			@RequestParam("files") List<MultipartFile> files) {
		Optional<Etablissement> etablissementOpt = etablissementRepository.findByTrackingId(x);
	    if (etablissementOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "etablissement non trouvé"));
        }
        Etablissement etablissement = etablissementOpt.get();
        
        List<String> documentUrls = new ArrayList<>();
        try {
        	Path uploadPath = Paths.get(UPLOAD_DIR);
        	if (!Files.exists(uploadPath)) {
        	    Files.createDirectories(uploadPath);
        	}
            for (MultipartFile file : files) {
                String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
                Path filePath = Paths.get(UPLOAD_DIR, fileName);
                Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

                String documentUrl = "/assets/documentLicenceExploitation/" + fileName;
                documentUrls.add(documentUrl);

                // Associer le document a l'etablissement
                DocumentLicenceExploitation dL = new DocumentLicenceExploitation();
                dL.setEtablissement(etablissement);
                dL.setUrl(documentUrl);
                dL.setTrackingId(UUID.randomUUID());
                documentLicenceExploitationRepository.save(dL);
            }
            return ResponseEntity.ok(Map.of("documentUrls", documentUrls));
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Erreur de stockage"));
        }
    }

}

