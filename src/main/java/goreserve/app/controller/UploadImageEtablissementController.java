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

import goreserve.app.entity.Etablissement;
import goreserve.app.entity.ImageEtablissement;
import goreserve.app.repository.EtablissementRepository;
import goreserve.app.repository.ImageEtablissementRepository;


@RestController
@RequestMapping("goreserve/v1/UploadImageEtablissement/upload-multiple/")
@CrossOrigin(origins = "*")
public class UploadImageEtablissementController {
	
	private final String UPLOAD_DIR = "src/main/resources/static/assets/ImageEtablissement/";
    private final EtablissementRepository etablissementRepository;
    private final ImageEtablissementRepository imageEtablissementRepository;

    public UploadImageEtablissementController(EtablissementRepository etablissementRepository, ImageEtablissementRepository imageEtablissementRepository) {
        this.etablissementRepository = etablissementRepository;
        this.imageEtablissementRepository = imageEtablissementRepository;
    }
    
    
    @PostMapping("{x}")
    public ResponseEntity<?> uploadImages(@PathVariable("x") UUID x, @RequestParam("files") List<MultipartFile> files) {
        Optional<Etablissement> etablissementOpt = etablissementRepository.findByTrackingId(x);
        if (etablissementOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "etablissement non trouvé"));
        }
        Etablissement etablissement = etablissementOpt .get();
        
        List<String> imageUrls = new ArrayList<>();
        try {
        	Path uploadPath = Paths.get(UPLOAD_DIR);
        	if (!Files.exists(uploadPath)) {
        	    Files.createDirectories(uploadPath);
        	}
            for (MultipartFile file : files) {
                String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
                Path filePath = Paths.get(UPLOAD_DIR, fileName);
                Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

                String imageUrl = "/assets/ImageEtablissement/" + fileName;
                imageUrls.add(imageUrl);

                // Associer l'image a l'etablissement
                ImageEtablissement iP = new ImageEtablissement();
                iP.setEtablissement(etablissement);
                iP.setUrl(imageUrl);
                imageEtablissementRepository.save(iP);
            }
            return ResponseEntity.ok(Map.of("imageUrls", imageUrls));
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Erreur de stockage"));
        }
    }

}
