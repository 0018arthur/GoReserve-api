package goreserve.app.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import goreserve.app.entity.TableRestaurant;

public interface TableRestaurantRepository extends JpaRepository<TableRestaurant, Long> {

    @Query("SELECT t FROM TableRestaurant t WHERE t.trackingId = :x")
    Optional<TableRestaurant> findByTrackingId(@Param("x") UUID trackingId);

}
