package goreserve.app.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import goreserve.app.dto.TableRestaurantRequest;
import goreserve.app.dto.TableRestaurantResponse;
import goreserve.app.entity.TableRestaurant;
import goreserve.app.entity.Etablissement;
import goreserve.app.mapper.TableRestaurantMapper;
import goreserve.app.repository.TableRestaurantRepository;
import goreserve.app.repository.EtablissementRepository;
import goreserve.app.service.TableRestaurantService;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class TableRestaurantServiceImpl implements TableRestaurantService {

    private final TableRestaurantMapper tableRestaurantMapper;
    private final TableRestaurantRepository tableRestaurantRepository;
    private final EtablissementRepository etablissementRepository;

    public TableRestaurantServiceImpl(
            TableRestaurantMapper tableRestaurantMapper,
            TableRestaurantRepository tableRestaurantRepository,
            EtablissementRepository etablissementRepository) {
        this.tableRestaurantMapper = tableRestaurantMapper;
        this.tableRestaurantRepository = tableRestaurantRepository;
        this.etablissementRepository = etablissementRepository;
    }

    @Override
    public TableRestaurantResponse createTableRestaurant(TableRestaurantRequest request) {
        TableRestaurant tableRestaurant = tableRestaurantMapper.toEntity(request);
        TableRestaurant saved = tableRestaurantRepository.save(tableRestaurant);
        return tableRestaurantMapper.toResponse(saved);
    }

    @Override
    public TableRestaurantResponse updateTableRestaurant(TableRestaurantRequest request, UUID trackingId) {
        TableRestaurant tableRestaurant = tableRestaurantRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La table restaurant n'existe pas."));

        tableRestaurant.setNumero(request.getNumero());
        tableRestaurant.setCapacite(request.getCapacite());
        tableRestaurant.setEtat(request.getEtat());

        Etablissement etablissement = etablissementRepository.findByTrackingId(request.getEtablissementTrackingId())
                .orElseThrow(() -> new RuntimeException("Établissement introuvable pour le trackingId fourni."));
        tableRestaurant.setEtablissement(etablissement);

        TableRestaurant updated = tableRestaurantRepository.save(tableRestaurant);
        return tableRestaurantMapper.toResponse(updated);
    }

    @Override
    public void deleteTableRestaurant(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        TableRestaurant tableRestaurant = tableRestaurantRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La table restaurant n'existe pas."));

        tableRestaurantRepository.delete(tableRestaurant);
    }

    @Override
    public List<TableRestaurantResponse> listeTablesRestaurants() {
        return tableRestaurantRepository.findAll()
                .stream()
                .map(tableRestaurantMapper::toResponse)
                .toList();
    }

    @Override
    public TableRestaurantResponse getTableRestaurant(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        TableRestaurant tableRestaurant = tableRestaurantRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La table restaurant n'existe pas."));

        return tableRestaurantMapper.toResponse(tableRestaurant);
    }
}
