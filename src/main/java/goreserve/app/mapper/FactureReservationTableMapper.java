package goreserve.app.mapper;

import java.time.LocalDate;
import java.util.UUID;

import org.springframework.stereotype.Component;

import goreserve.app.dto.FactureReservationTableRequest;
import goreserve.app.dto.FactureReservationTableResponse;
import goreserve.app.entity.FactureReservationTable;
import goreserve.app.entity.ReservationTable;
import goreserve.app.repository.ReservationTableRepository;

@Component
public class FactureReservationTableMapper {

    private final ReservationTableRepository reservationTableRepository;

    public FactureReservationTableMapper(ReservationTableRepository reservationTableRepository) {
        this.reservationTableRepository = reservationTableRepository;
    }

    // 🔹 Convertir un Request DTO → Entity
    public FactureReservationTable toEntity(FactureReservationTableRequest req) {
        FactureReservationTable facture = new FactureReservationTable();

        facture.setTrackingId(UUID.randomUUID());
        facture.setDateEmission(LocalDate.now());
        facture.setMontantTotal(req.getMontantTotal());
        facture.setEstPaye(false); // Par défaut non payé
        facture.setModePaiement(req.getModePaiement());

        // Récupération de la réservation associée
        if (req.getReservationTrackingId() != null) {
            ReservationTable reservation = reservationTableRepository.findByTrackingId(req.getReservationTrackingId())
                    .orElseThrow(() -> new RuntimeException("Réservation non trouvée pour l'identifiant fourni."));
            facture.setReservationTable(reservation);
        } else {
            throw new RuntimeException("Le trackingId de la réservation est requis pour créer une facture.");
        }

        return facture;
    }

    // 🔹 Convertir une Entity → Response DTO
    public FactureReservationTableResponse toResponse(FactureReservationTable facture) {
        FactureReservationTableResponse res = new FactureReservationTableResponse();

        res.setTrackingId(facture.getTrackingId());
        res.setDateEmission(facture.getDateEmission());
        res.setMontantTotal(facture.getMontantTotal());
        res.setEstPaye(facture.isEstPaye());
        res.setModePaiement(facture.getModePaiement());

        if (facture.getReservationTable() != null) {
            res.setReservationTrackingId(facture.getReservationTable().getTrackingId());
            res.setNomClient(facture.getReservationTable().getNomClient());
            res.setEmailClient(facture.getReservationTable().getEmail());
            res.setTelephoneClient(facture.getReservationTable().getTelephone());
            res.setDateReservation(facture.getReservationTable().getDateReservation());
            res.setHeureReservation(facture.getReservationTable().getHeureReservation());
        }

        return res;
    }
}
