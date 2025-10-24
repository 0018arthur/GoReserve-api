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

import goreserve.app.entity.Chambre;
import goreserve.app.entity.ImageChambre;
import goreserve.app.repository.ChambreRepository;
import goreserve.app.repository.ImageChambreRepository;

@RestController
@RequestMapping("goreserve/v1/UploadImageChambre/upload-multiple/")
@CrossOrigin(origins = "*")
public class UploadImageChambreController {

    private final String UPLOAD_DIR = "src/main/resources/static/assets/ImageChambre/";
    private final ChambreRepository chambreRepository;
    private final ImageChambreRepository imageChambreRepository;

    public UploadImageChambreController(ChambreRepository chambreRepository, ImageChambreRepository imageChambreRepository) {
        this.chambreRepository = chambreRepository;
        this.imageChambreRepository = imageChambreRepository;
    }

    @PostMapping("{trackingId}")
    public ResponseEntity<?> uploadImages(@PathVariable("trackingId") UUID trackingId,
                                          @RequestParam("files") List<MultipartFile> files) {
        Optional<Chambre> chambreOpt = chambreRepository.findByTrackingId(trackingId);
        if (chambreOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Chambre non trouvée"));
        }
        Chambre chambre = chambreOpt.get();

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

                String imageUrl = "/assets/ImageChambre/" + fileName;
                imageUrls.add(imageUrl);

                // Associer l'image à la chambre
                ImageChambre imageChambre = new ImageChambre();
                imageChambre.setChambre(chambre);
                imageChambre.setUrl(imageUrl);
                imageChambreRepository.save(imageChambre);
            }

            return ResponseEntity.ok(Map.of("imageUrls", imageUrls));
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Erreur de stockage"));
        }
    }
}
