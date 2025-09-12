package goreserve.app.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.ImagePieceIdentite;
import goreserve.app.entity.PieceIdentite;


public interface ImagePieceIdentiteRepository extends JpaRepository<ImagePieceIdentite, Long>{
	
	@Query("SELECT i FROM ImagePieceIdentite i WHERE i.pieceIdentite.trackingId= :x")
	List<ImagePieceIdentite> findAllImagesParPieceIdentite(@Param("x") UUID trackingId);
	
	List<ImagePieceIdentite> findByPieceIdentite(PieceIdentite pieceIdentite);

}
