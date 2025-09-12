package goreserve.app.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.ImageEtablissement;

public interface ImageEtablissementRepository extends JpaRepository<ImageEtablissement, Long>{
	
	@Query("SELECT i FROM ImageEtablissement i WHERE i.etablissement.trackingId= :x")
	List<ImageEtablissement> findAllImagesParEtablissement(@Param("x") UUID trackingId);

}
