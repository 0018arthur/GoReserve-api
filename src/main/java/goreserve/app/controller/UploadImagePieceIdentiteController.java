package goreserve.app.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import goreserve.app.entity.ImagePieceIdentite;
import goreserve.app.entity.PieceIdentite;
import goreserve.app.repository.ImagePieceIdentiteRepository;
import goreserve.app.repository.PieceIdentiteRepository;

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

@RestController
@RequestMapping("goreserve/v1/UploadImagePieceIdentite/upload-multiple/")
@CrossOrigin(origins = "*")
public class UploadImagePieceIdentiteController {

    private final String UPLOAD_DIR = "src/main/resources/static/assets/pieceIdentite/";
    private final PieceIdentiteRepository pieceIdentiteRepository;
    private final ImagePieceIdentiteRepository imagePieceIdentiteRepository;

    public UploadImagePieceIdentiteController(PieceIdentiteRepository pieceIdentiteRepository, ImagePieceIdentiteRepository imagePieceIdentiteRepository) {
        this.pieceIdentiteRepository = pieceIdentiteRepository;
        this.imagePieceIdentiteRepository = imagePieceIdentiteRepository;
    }
    
    
    @PostMapping("{x}")
    public ResponseEntity<?> uploadImages(@PathVariable("x") UUID x, @RequestParam("files") List<MultipartFile> files) {
        Optional<PieceIdentite> pieceIdentiteOpt = pieceIdentiteRepository.findByTrackingId(x);
        if (pieceIdentiteOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "piece d'identite non trouvé"));
        }
        PieceIdentite pieceIdentite = pieceIdentiteOpt.get();
        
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

                String imageUrl = "/assets/pieceIdentite/" + fileName;
                imageUrls.add(imageUrl);

                // Associer l'image a la piece d'identite
                ImagePieceIdentite iP = new ImagePieceIdentite();
                iP.setPieceIdentite(pieceIdentite);
                iP.setUrl(imageUrl);
                imagePieceIdentiteRepository.save(iP);
            }
            return ResponseEntity.ok(Map.of("imageUrls", imageUrls));
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Erreur de stockage"));
        }
    }
}

