package tn.esprit.autoloc.web.controller;
import jakarta.transaction.Transactional;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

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
}

