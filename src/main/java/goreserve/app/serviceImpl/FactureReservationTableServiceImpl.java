package goreserve.app.serviceImpl;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import goreserve.app.dto.FactureReservationTableRequest;
import goreserve.app.dto.FactureReservationTableResponse;
import goreserve.app.entity.FactureReservationTable;
import goreserve.app.entity.ReservationTable;
import goreserve.app.mapper.FactureReservationTableMapper;
import goreserve.app.repository.FactureReservationTableRepository;
import goreserve.app.repository.ReservationTableRepository;
import goreserve.app.service.FactureReservationTableService;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class FactureReservationTableServiceImpl implements FactureReservationTableService {

    private final FactureReservationTableRepository factureRepository;
    private final ReservationTableRepository reservationRepository;
    private final FactureReservationTableMapper factureMapper;

    public FactureReservationTableServiceImpl(
            FactureReservationTableRepository factureRepository,
            ReservationTableRepository reservationRepository,
            FactureReservationTableMapper factureMapper) {
        this.factureRepository = factureRepository;
        this.reservationRepository = reservationRepository;
        this.factureMapper = factureMapper;
    }

    @Override
    public FactureReservationTableResponse createFactureReservationTable(FactureReservationTableRequest request) {
        // Vérification de la réservation liée
        ReservationTable reservation = reservationRepository.findByTrackingId(request.getReservationTrackingId())
                .orElseThrow(() -> new RuntimeException("Réservation non trouvée pour l'identifiant fourni."));

        // Création de la facture
        FactureReservationTable facture = new FactureReservationTable();
        facture.setTrackingId(UUID.randomUUID());
        facture.setDateEmission(LocalDate.now());
        facture.setMontantTotal(request.getMontantTotal());
        facture.setModePaiement(request.getModePaiement());
        facture.setEstPaye(request.isEstPaye());
        facture.setReservationTable(reservation);

        // Sauvegarde
        FactureReservationTable saved = factureRepository.save(facture);

        return factureMapper.toResponse(saved);
    }

    @Override
    public FactureReservationTableResponse updateFactureReservationTable(FactureReservationTableRequest request, UUID trackingId) {
        FactureReservationTable facture = factureRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("Facture non trouvée."));

        if (request.getMontantTotal() != 0)
            facture.setMontantTotal(request.getMontantTotal());
        if (request.getModePaiement() != null)
            facture.setModePaiement(request.getModePaiement());

        facture.setEstPaye(request.isEstPaye());

        FactureReservationTable updated = factureRepository.save(facture);
        return factureMapper.toResponse(updated);
    }

    @Override
    public void deleteFactureReservationTable(UUID trackingId) {
        FactureReservationTable facture = factureRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("Facture non trouvée."));
        factureRepository.delete(facture);
    }

    @Override
    public List<FactureReservationTableResponse> listeFactureReservationTable() {
        return factureRepository.findAll()
                .stream()
                .map(factureMapper::toResponse)
                .toList();
    }

    @Override
    public FactureReservationTableResponse getFactureReservationTable(UUID trackingId) {
        FactureReservationTable facture = factureRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("Facture non trouvée."));
        return factureMapper.toResponse(facture);
    }

    // 🆕 Nouvelle méthode : récupérer une facture par réservation
    @Override
    public FactureReservationTableResponse getFactureByReservation(UUID reservationTrackingId) {
        // Vérifie d’abord que la réservation existe
        ReservationTable reservation = reservationRepository.findByTrackingId(reservationTrackingId)
                .orElseThrow(() -> new RuntimeException("Réservation non trouvée pour l'identifiant fourni."));

        // Trouve la facture liée à cette réservation
        FactureReservationTable facture = factureRepository.findByReservationTable(reservation)
                .orElseThrow(() -> new RuntimeException("Aucune facture trouvée pour cette réservation."));

        return factureMapper.toResponse(facture);
    }
}
