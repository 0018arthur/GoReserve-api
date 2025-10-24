package goreserve.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import goreserve.app.entity.PanierItem;

public interface PanierItemRepository extends JpaRepository<PanierItem, Long>{

}
