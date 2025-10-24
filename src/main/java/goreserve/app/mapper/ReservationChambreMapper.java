package goreserve.app.mapper;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import goreserve.app.dto.ReservationChambreRequest;
import goreserve.app.dto.ReservationChambreResponse;
import goreserve.app.dto.ServiceReservationChambreResponse;
import goreserve.app.entity.Chambre;
import goreserve.app.entity.ImageChambre;
import goreserve.app.entity.ReservationChambre;
import goreserve.app.entity.ServiceReservationChambre;
import goreserve.app.entity.Utilisateur;
import goreserve.app.enums.StatutReservationChambre;
import goreserve.app.repository.ChambreRepository;
import goreserve.app.repository.UtilisateurRepository;

@Component
public class ReservationChambreMapper {

    private final UtilisateurRepository utilisateurRepository;
    private final ChambreRepository chambreRepository;

    public ReservationChambreMapper(UtilisateurRepository utilisateurRepository, ChambreRepository chambreRepository) {
        this.utilisateurRepository = utilisateurRepository;
        this.chambreRepository = chambreRepository;
    }

    // ---------- Request -> Entity ----------
    public ReservationChambre toEntity(ReservationChambreRequest req) {
        ReservationChambre r = new ReservationChambre();
        r.setTrackingId(UUID.randomUUID());

        // Dates et heures
        r.setDateArrivee(req.getDateArrivee());
        r.setDateDepart(req.getDateDepart());
        r.setHeureArrivee(req.getHeureArrivee());
        r.setHeureDepart(req.getHeureDepart());

        // Infos invités
        r.setNombreAdultes(req.getNombreAdultes());
        r.setNombreEnfants(req.getNombreEnfants());

        // Infos client
        r.setNomComplet(req.getNomComplet());
        r.setEmail(req.getEmail());
        r.setTelephone(req.getTelephone());

        // Paiement et réservation
        r.setMoyenPaiement(req.getMoyenPaiement());
        r.setCommentaires(req.getCommentaires());

        r.setTotal(req.getTotal());
        r.setNombreNuits(req.getNombreNuits());
        r.setMontantPayeEnLigne(req.getMontantPayeEnLigne());
        r.setMontantAPayerALArrivee(req.getMontantAPayerALArrivee());

        r.setStatut(req.getStatut() != null ? req.getStatut() : StatutReservationChambre.CONFIRMEE);

        // Récupérer la chambre
        if (req.getChambreId() != null) {
            Chambre chambre = chambreRepository.findByTrackingId(req.getChambreId())
                    .orElseThrow(() -> new RuntimeException("Chambre non trouvée pour l'identifiant fourni."));
            r.setChambre(chambre);
        } else {
            throw new RuntimeException("Le trackingId de la chambre est requis.");
        }

        // Récupérer l'utilisateur via le trackingId
        if (req.getUtilisateurTrackingId() != null) {
            Utilisateur utilisateur = utilisateurRepository.findByTrackingId(req.getUtilisateurTrackingId())
                    .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé pour l'identifiant fourni."));
            r.setClient(utilisateur);
        } else {
            throw new RuntimeException("Le trackingId de l'utilisateur est requis.");
        }

        return r;
    }

    // ---------- Entity -> Response ----------
    public ReservationChambreResponse toResponse(ReservationChambre r) {
        ReservationChambreResponse res = new ReservationChambreResponse();
        res.setTrackingId(r.getTrackingId());

        // Dates et heures
        res.setDateArrivee(r.getDateArrivee());
        res.setDateDepart(r.getDateDepart());
        res.setHeureArrivee(r.getHeureArrivee());
        res.setHeureDepart(r.getHeureDepart());

        // Infos invités
        res.setNombreAdultes(r.getNombreAdultes());
        res.setNombreEnfants(r.getNombreEnfants());

        // Infos client
        res.setNomComplet(r.getNomComplet());
        res.setEmail(r.getEmail());
        res.setTelephone(r.getTelephone());

        // Paiement et réservation
        res.setMoyenPaiement(r.getMoyenPaiement());
        res.setCommentaires(r.getCommentaires());
        res.setTotal(r.getTotal());
        res.setNombreNuits(r.getNombreNuits());
        res.setMontantPayeEnLigne(r.getMontantPayeEnLigne());
        res.setMontantAPayerALArrivee(r.getMontantAPayerALArrivee());
        res.setQrCode(r.getQrCode());
        res.setStatut(r.getStatut());

        // Chambre et client
        res.setChambreId(r.getChambre().getTrackingId());
        res.setUtilisateurTrackingId(r.getClient().getTrackingId());
        res.setNomUtilisateur(r.getClient().getNom());
        res.setPrenomUtilisateur(r.getClient().getPrenom());
        res.setTypeChambre(r.getChambre().getType());
        res.setNumeroChambre(r.getChambre().getNumero());
        res.setEtablissementTrackingId(r.getChambre().getEtablissement().getTrackingId());
        res.setEtablissementNom(r.getChambre().getEtablissement().getNom());
        
        if (r.getChambre().getImages() != null && !r.getChambre().getImages().isEmpty()) {
            List<String> imageUrls = r.getChambre().getImages().stream()
                    .map(ImageChambre::getUrl)
                    .collect(Collectors.toList());
            res.setImagesChambre(imageUrls);
        } else {
            res.setImagesChambre(List.of());
        }

        return res;
    }
}
