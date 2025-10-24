package goreserve.app.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import goreserve.app.dto.ReservationChambreRequest;
import goreserve.app.dto.ReservationChambreResponse;
import goreserve.app.entity.ReservationChambre;
import goreserve.app.enums.StatutReservationChambre;
import goreserve.app.mapper.ReservationChambreMapper;
import goreserve.app.repository.ReservationChambreRepository;
import goreserve.app.service.QrCodeService;
import goreserve.app.service.ReservationChambreService;
import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.util.Base64;

@Transactional
@Service
public class ReservationChambreServiceImpl implements ReservationChambreService {

    private final ReservationChambreMapper reservationChambreMapper;
    private final ReservationChambreRepository reservationChambreRepository;
    private final QrCodeService qrCodeService;

    public ReservationChambreServiceImpl(
            ReservationChambreMapper reservationChambreMapper,
            ReservationChambreRepository reservationChambreRepository,
            QrCodeService qrCodeService) {
        this.reservationChambreMapper = reservationChambreMapper;
        this.reservationChambreRepository = reservationChambreRepository;
        this.qrCodeService = qrCodeService;
    }

    @Override
    public ReservationChambreResponse createReservationChambre(ReservationChambreRequest request) {
        validateDates(request);

        ReservationChambre r = reservationChambreMapper.toEntity(request);
        r.setTrackingId(UUID.randomUUID());

        ReservationChambre saved = reservationChambreRepository.save(r);
        
     // QR data
        String qrData = String.format(
            "{ \"reservationId\": \"%s\", \"nom\": \"%s\", \"dateDebut\": \"%s\", \"dateFin\": \"%s\" }",
            saved.getTrackingId(),
            saved.getNomComplet(),
            saved.getDateArrivee(),
            saved.getDateDepart()
        );

        // Générer QR code
        byte[] qrImage = qrCodeService.generateQrCode(qrData, 250, 250);

        // Convertir en Base64
        String qrBase64 = Base64.getEncoder().encodeToString(qrImage);
        saved.setQrCode(qrBase64);
        
        return reservationChambreMapper.toResponse(saved);
    }

    @Override
    public ReservationChambreResponse updateReservationChambre(ReservationChambreRequest request, UUID trackingId) {
        ReservationChambre existing = reservationChambreRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La réservation avec l’identifiant fourni n’existe pas."));

        validateDates(request);

        // Mise à jour des informations principales
        existing.setDateArrivee(request.getDateArrivee());
        existing.setDateDepart(request.getDateDepart());
        existing.setHeureArrivee(request.getHeureArrivee());
        existing.setHeureDepart(request.getHeureDepart());

        existing.setNombreAdultes(request.getNombreAdultes());
        existing.setNombreEnfants(request.getNombreEnfants());

        existing.setNomComplet(request.getNomComplet());
        existing.setEmail(request.getEmail());
        existing.setTelephone(request.getTelephone());

        existing.setMoyenPaiement(request.getMoyenPaiement());
        existing.setCommentaires(request.getCommentaires());

        existing.setTotal(request.getTotal());
        existing.setNombreNuits(request.getNombreNuits());
        existing.setMontantPayeEnLigne(request.getMontantPayeEnLigne());
        existing.setMontantAPayerALArrivee(request.getMontantAPayerALArrivee());

        existing.setStatut(request.getStatut());

        // Mise à jour des relations (client, chambre, services) via le mapper
        ReservationChambre mapped = reservationChambreMapper.toEntity(request);
        existing.setClient(mapped.getClient());
        existing.setChambre(mapped.getChambre());

        ReservationChambre updated = reservationChambreRepository.save(existing);
        return reservationChambreMapper.toResponse(updated);
    }

    @Override
    public void deleteReservationChambre(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        ReservationChambre r = reservationChambreRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La réservation avec l’identifiant fourni n’existe pas."));

        reservationChambreRepository.delete(r);
    }

    @Override
    public List<ReservationChambreResponse> listeReservationChambre() {
        return reservationChambreRepository.findAll()
                .stream()
                .map(reservationChambreMapper::toResponse)
                .toList();
    }

    @Override
    public ReservationChambreResponse getReservationChambre(UUID trackingId) {
        if (trackingId == null) {
            throw new RuntimeException("Identifiant invalide.");
        }

        ReservationChambre r = reservationChambreRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new RuntimeException("La réservation avec l’identifiant fourni n’existe pas."));
        return reservationChambreMapper.toResponse(r);
    }
    
    public List<ReservationChambreResponse> getReservationsByGerant(UUID gerantId) {
        return reservationChambreRepository.findByGerantTrackingId(gerantId)
                .stream()
                .map(reservationChambreMapper::toResponse)
                .toList();
    }


    /**
     * Vérifie la cohérence des dates d’une réservation.
     */
    private void validateDates(ReservationChambreRequest request) {
        if (request.getDateArrivee() != null && request.getDateDepart() != null
                && request.getDateArrivee().isAfter(request.getDateDepart())) {
            throw new RuntimeException("La date d’arrivée doit être antérieure à la date de départ.");
        }
    }
    
    @Override
    public String checkIn(UUID trackingId) {
        ReservationChambre reservation = reservationChambreRepository.findByTrackingId(trackingId)
            .orElseThrow(() -> new RuntimeException("Réservation introuvable"));

        LocalDate today = LocalDate.now();

        // Vérification des dates
        if (today.isBefore(reservation.getDateArrivee()) || today.isAfter(reservation.getDateDepart())) {
            throw new RuntimeException("La réservation n'est pas valable aujourd'hui.");
        }

        // Vérification du statut
        if (reservation.getStatut() != StatutReservationChambre.EN_ATTENTE) {
            throw new RuntimeException("Cette réservation n'est pas valide pour un check-in.");
        }

        // Mise à jour
        reservation.setStatut(StatutReservationChambre.EN_COURS);
        reservation.setHeureArrivee(java.time.LocalTime.now().toString());

        reservationChambreRepository.save(reservation);

        return "Check-in réussi pour " + reservation.getNomComplet();
    }

    
}
