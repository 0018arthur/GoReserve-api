package goreserve.app.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.Menu;

public interface MenuRepository extends JpaRepository<Menu, Long> {
    
    @Query("SELECT m FROM Menu m WHERE m.trackingId = :x")
    Optional<Menu> findByTrackingId(@Param("x") UUID trackingId);
}
