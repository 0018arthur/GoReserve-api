package goreserve.app.service;

import java.util.List;
import java.util.UUID;

import goreserve.app.dto.MenuRequest;
import goreserve.app.dto.MenuResponse;

public interface MenuService {

    MenuResponse createMenu(MenuRequest request);

    MenuResponse updateMenu(MenuRequest request, UUID trackingId);

    void deleteMenu(UUID trackingId);

    List<MenuResponse> listeMenus();

    MenuResponse getMenu(UUID trackingId);
}

