package goreserve.app.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.ImageMenu;

public interface ImageMenuRepository extends JpaRepository<ImageMenu, Long> {

    @Query("SELECT i FROM ImageMenu i WHERE i.menu.trackingId = :trackingId")
    List<ImageMenu> findAllImagesParMenu(@Param("trackingId") UUID trackingId);

}
