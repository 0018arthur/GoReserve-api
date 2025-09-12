package goreserve.app.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import goreserve.app.dto.TableRestaurantRequest;
import goreserve.app.dto.TableRestaurantResponse;
import goreserve.app.service.TableRestaurantService;

@RestController
@RequestMapping("goreserve/v1/tableRestaurant/")
@CrossOrigin(origins = "*")
public class TableRestaurantController {

    private final TableRestaurantService tableRestaurantService;

    public TableRestaurantController(TableRestaurantService tableRestaurantService) {
        this.tableRestaurantService = tableRestaurantService;
    }

    @GetMapping
    public ResponseEntity<List<TableRestaurantResponse>> getAllTables() {
        List<TableRestaurantResponse> list = tableRestaurantService.listeTablesRestaurants();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<TableRestaurantResponse> getTable(@PathVariable("id") UUID trackingId) {
        TableRestaurantResponse response = tableRestaurantService.getTableRestaurant(trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<TableRestaurantResponse> createTable(@RequestBody TableRestaurantRequest request) {
        TableRestaurantResponse response = tableRestaurantService.createTableRestaurant(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("{id}")
    public ResponseEntity<TableRestaurantResponse> updateTable(@RequestBody TableRestaurantRequest request, @PathVariable("id") UUID trackingId) {
        TableRestaurantResponse response = tableRestaurantService.updateTableRestaurant(request, trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteTable(@PathVariable("id") UUID trackingId) {
        tableRestaurantService.deleteTableRestaurant(trackingId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
