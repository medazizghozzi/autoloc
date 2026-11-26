package tn.esprit.autoloc.web.controller;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.web.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.web.dto.VehiculeResponseDTO;
import tn.esprit.autoloc.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.util.List;

@RequiredArgsConstructor
@RequestMapping("vehicules")
@RestController

public class VehiculeRestController {
    private final IVehiculeService vehiculeService;

    @PostMapping
    public Vehicule add (@RequestBody Vehicule vehicule){
        return vehiculeService.create(vehicule);
    }

    @GetMapping("{id}")
    public Vehicule getVehicule (@PathVariable Long id){
        return vehiculeService.findById(id);
    }

    @GetMapping
    public List<Vehicule> getVehicule (){
        return vehiculeService.findAll();
    }

    @DeleteMapping("{id}")
    public void delete (@PathVariable Long id){
        vehiculeService.deleteById(id);
    }

    @PutMapping("{id}")
    public Vehicule update (@PathVariable Long id, @RequestBody Vehicule vehicule){
        return vehiculeService.update(id, vehicule);
    }
    @PutMapping("{idVehicule}/agence/{idAgence}")
    public Vehicule assignAgence (@PathVariable Long idVehicule, @PathVariable Long idAgence){
        return vehiculeService.assignAgence(idVehicule, idAgence);
    }

    @PutMapping("{idVehicule}/equipement/{idEquipement}")
    public Vehicule assignEquipement (@PathVariable Long idVehicule, @PathVariable Long idEquipement){
        return vehiculeService.assignEquipement(idVehicule, idEquipement);
    }

    @DeleteMapping("{idVehicule}/equipement/{idEquipement}")
    public void unassignEquipement (@PathVariable Long idVehicule, @PathVariable Long idEquipement){
        vehiculeService.unassignEquipement(idVehicule, idEquipement);
    }
    @Transactional
    @PostMapping("agence/{idAgence}")
    public Vehicule addAndAssignAgence(@RequestBody Vehicule vehicule, @PathVariable Long idAgence) {
        return vehiculeService.addandassignAgence(vehicule, idAgence);
    }
    @GetMapping("/{id}")
    public VehiculeResponseDTO findById(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @PostMapping
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        VehiculeResponseDTO created = vehiculeService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/recherche/marque/{marque}")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @GetMapping("/recherche/categorie-statut/{categorie}/{statut}")
    public List<VehiculeResumeDTO> findByCategorieAndStatut(
            @PathVariable CategorieVehicule categorie,
            @PathVariable StatutVehicule statut) {
        return vehiculeService.findByCategorieAndStatut(categorie, statut);
    }

    @GetMapping("/recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findByTarifBetween(
            @PathVariable BigDecimal min,
            @PathVariable BigDecimal max) {
        return vehiculeService.findByTarifBetween(min, max);
    }

    @GetMapping("/recherche/modele/{motCle}")
    public List<VehiculeResumeDTO> findByModeleContaining(@PathVariable String motCle) {
        return vehiculeService.findByModeleContaining(motCle);
    }

    @GetMapping("/recherche/categories/{categories}")
    public List<VehiculeResumeDTO> findByCategories(@PathVariable List<CategorieVehicule> categories) {
        return vehiculeService.findByCategories(categories);
    }

    @GetMapping("/recherche/immatriculation-existe/{immatriculation}")
    public boolean existsByImmatriculation(@PathVariable String immatriculation) {
        return vehiculeService.existsByImmatriculation(immatriculation);
    }

    @GetMapping("/recherche/count-statut/{statut}")
    public long countByStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.countByStatut(statut);
    }

    @GetMapping("/recherche/top3-moins-chers")
    public List<VehiculeResumeDTO> findTop3MoinsChers() {
        return vehiculeService.findTop3MoinsChers();
    }

    @GetMapping("/recherche/agence/{agenceId}")
    public List<VehiculeResumeDTO> findByAgenceId(@PathVariable Long agenceId) {
        return vehiculeService.findByAgenceId(agenceId);
    }

    @GetMapping("/recherche/sans-agence")
    public List<VehiculeResumeDTO> findSansAgence() {
        return vehiculeService.findSansAgence();
    }
}


