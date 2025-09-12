package goreserve.app.service;

import java.util.List;
import java.util.UUID;

import goreserve.app.dto.TableRestaurantRequest;
import goreserve.app.dto.TableRestaurantResponse;

public interface TableRestaurantService {

    TableRestaurantResponse createTableRestaurant(TableRestaurantRequest request);

    TableRestaurantResponse updateTableRestaurant(TableRestaurantRequest request, UUID trackingId);

    void deleteTableRestaurant(UUID trackingId);

    List<TableRestaurantResponse> listeTablesRestaurants();

    TableRestaurantResponse getTableRestaurant(UUID trackingId);
}
