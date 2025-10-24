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

import goreserve.app.entity.Menu;
import goreserve.app.entity.ImageMenu;
import goreserve.app.repository.MenuRepository;
import goreserve.app.repository.ImageMenuRepository;

@RestController
@RequestMapping("goreserve/v1/UploadImageMenu/upload-multiple/")
@CrossOrigin(origins = "*")
public class UploadImageMenuController {

    private final String UPLOAD_DIR = "src/main/resources/static/assets/ImageMenu/";
    private final MenuRepository menuRepository;
    private final ImageMenuRepository imageMenuRepository;

    public UploadImageMenuController(MenuRepository menuRepository, ImageMenuRepository imageMenuRepository) {
        this.menuRepository = menuRepository;
        this.imageMenuRepository = imageMenuRepository;
    }

    @PostMapping("{trackingId}")
    public ResponseEntity<?> uploadImages(@PathVariable("trackingId") UUID trackingId,
                                          @RequestParam("files") List<MultipartFile> files) {
        Optional<Menu> menuOpt = menuRepository.findByTrackingId(trackingId);
        if (menuOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Menu non trouvé"));
        }
        Menu menu = menuOpt.get();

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

                String imageUrl = "/assets/ImageMenu/" + fileName;
                imageUrls.add(imageUrl);

                // Associer l'image au menu
                ImageMenu imageMenu = new ImageMenu();
                imageMenu.setMenu(menu);
                imageMenu.setUrl(imageUrl);
                imageMenuRepository.save(imageMenu);
            }

            return ResponseEntity.ok(Map.of("imageUrls", imageUrls));
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Erreur de stockage"));
        }
    }
}
