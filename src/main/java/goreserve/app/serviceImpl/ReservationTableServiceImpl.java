package goreserve.app.serviceImpl;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import goreserve.app.dto.ReservationTableRequest;
import goreserve.app.dto.ReservationTableResponse;
import goreserve.app.entity.ReservationTable;
import goreserve.app.entity.TableRestaurant;
import goreserve.app.mapper.ReservationTableMapper;
import goreserve.app.repository.ReservationTableRepository;
import goreserve.app.repository.TableRestaurantRepository;
import goreserve.app.service.ReservationTableService;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class ReservationTableServiceImpl implements ReservationTableService {

    private final ReservationTableMapper reservationTableMapper;
    private final ReservationTableRepository reservationTableRepository;
    private final TableRestaurantRepository tableRestaurantRepository;

    public ReservationTableServiceImpl(
            ReservationTableMapper reservationTableMapper,
            ReservationTableRepository reservationTableRepository,
            TableRestaurantRepository tableRestaurantRepository) {
        this.reservationTableMapper = reservationTableMapper;
        this.reservationTableRepository = reservationTableRepository;
        this.tableRestaurantRepository = tableRestaurantRepository;
    }

    @Override
    public ReservationTableResponse createReservationTable(ReservationTableRequest request) {
        ReservationTable r = reservationTableMapper.toEntity(request);
        ReservationTable saved = reservationTableRepository.save(r);
        return reservationTableMapper.toResponse(saved);
    }

    @Override
    public ReservationTableResponse updateReservationTable(ReservationTableRequest request, UUID trackingId) {
        ReservationTable r = reservationTableRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La réservation n'existe pas."));

        r.setDate(request.getDate());
        r.setNombreDePersonnes(request.getNombreDePersonnes());
        r.setHeure(request.getHeure());
        r.setStatut(request.getStatut());
        if (request.getTableTrackingIds() != null && !request.getTableTrackingIds().isEmpty()) {
            List<TableRestaurant> tables = request.getTableTrackingIds().stream()
                    .map(id -> tableRestaurantRepository.findByTrackingId(id)
                            .orElseThrow(() -> new RuntimeException("Table non trouvée pour l'identifiant : " + id)))
                    .collect(Collectors.toList());

            r.setTablesRestaurant(tables);
        } else {
            throw new RuntimeException("Au moins un trackingId de table est requis.");
        }

        ReservationTable updated = reservationTableRepository.save(r);
        return reservationTableMapper.toResponse(updated);
    }

    @Override
    public void deleteReservationTable(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        ReservationTable r = reservationTableRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La réservation n'existe pas."));

        reservationTableRepository.delete(r);
    }

    @Override
    public List<ReservationTableResponse> listeReservationTable() {
        return reservationTableRepository.findAll()
                .stream()
                .map(reservationTableMapper::toResponse)
                .toList();
    }

    @Override
    public ReservationTableResponse getReservationTable(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        ReservationTable r = reservationTableRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La réservation n'existe pas."));
        return reservationTableMapper.toResponse(r);
    }
}
