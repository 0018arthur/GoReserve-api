package goreserve.app.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.ImageChambre;

public interface ImageChambreRepository extends JpaRepository<ImageChambre, Long> {

    @Query("SELECT i FROM ImageChambre i WHERE i.chambre.trackingId = :trackingId")
    List<ImageChambre> findAllImagesParChambre(@Param("trackingId") UUID trackingId);

}
