package goreserve.app.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import goreserve.app.dto.ReservationTableRequest;
import goreserve.app.dto.ReservationTableResponse;
import goreserve.app.entity.Etablissement;
import goreserve.app.entity.ReservationTable;
import goreserve.app.entity.Utilisateur;
import goreserve.app.mapper.ReservationTableMapper;
import goreserve.app.repository.EtablissementRepository;
import goreserve.app.repository.ReservationTableRepository;
import goreserve.app.repository.UtilisateurRepository;
import goreserve.app.service.ReservationTableService;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class ReservationTableServiceImpl implements ReservationTableService {

    private final ReservationTableMapper reservationTableMapper;
    private final ReservationTableRepository reservationTableRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final EtablissementRepository etablissementRepository;

    public ReservationTableServiceImpl(
            ReservationTableMapper reservationTableMapper,
            ReservationTableRepository reservationTableRepository,
            UtilisateurRepository utilisateurRepository,
            EtablissementRepository etablissementRepository) {
        this.reservationTableMapper = reservationTableMapper;
        this.reservationTableRepository = reservationTableRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.etablissementRepository = etablissementRepository;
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

        r.setDateReservation(request.getDateReservation());
        r.setNombrePersonnes(request.getNombrePersonnes());
        r.setHeureReservation(request.getHeureReservation());
        r.setStatut(request.getStatut());
        r.setNomClient(request.getNomClient());
        r.setEmail(request.getEmail());
        r.setTelephone(request.getTelephone());
     // Récupérer l'utilisateur (client)
        if (request.getUtilisateurTrackingId() != null) {
            Utilisateur client = utilisateurRepository.findByTrackingId(request.getUtilisateurTrackingId())
                    .orElseThrow(() -> new RuntimeException("Client non trouvé pour l'identifiant fourni."));
            r.setClient(client);
        } else {
            throw new RuntimeException("Le trackingId du client est requis.");
        }
        
        // Récupérer l'etablissement
        if (request.getEtablissementTrackingId() != null) {
            Etablissement etablissement = etablissementRepository.findByTrackingId(request.getEtablissementTrackingId())
                    .orElseThrow(() -> new RuntimeException("Etablissement non trouvé pour l'identifiant fourni."));
            r.setEtablissement(etablissement);
        } else {
            throw new RuntimeException("Le trackingId du l'etablissement est requis.");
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
