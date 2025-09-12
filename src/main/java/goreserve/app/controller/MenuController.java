package goreserve.app.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import goreserve.app.dto.MenuRequest;
import goreserve.app.dto.MenuResponse;
import goreserve.app.service.MenuService;

@RestController
@RequestMapping("goreserve/v1/menu/")
@CrossOrigin(origins = "*")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping
    public ResponseEntity<List<MenuResponse>> getAllMenus() {
        List<MenuResponse> list = menuService.listeMenus();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<MenuResponse> getMenu(@PathVariable("id") UUID trackingId) {
        MenuResponse response = menuService.getMenu(trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<MenuResponse> createMenu(@RequestBody MenuRequest request) {
        MenuResponse response = menuService.createMenu(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("{id}")
    public ResponseEntity<MenuResponse> updateMenu(@RequestBody MenuRequest request, @PathVariable("id") UUID trackingId) {
        MenuResponse response = menuService.updateMenu(request, trackingId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteMenu(@PathVariable("id") UUID trackingId) {
        menuService.deleteMenu(trackingId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
