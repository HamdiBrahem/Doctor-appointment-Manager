package com.service.rdv.controller;

import com.service.rdv.clients.MedecinRestClient;
import com.service.rdv.clients.PatientRestClient;
import com.service.rdv.entities.Rdv;
import com.service.rdv.model.Medecin;
import com.service.rdv.model.Patient;
import com.service.rdv.service.IServiceRdv;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("/api/rdv/")
public class RdvRestController {

    private IServiceRdv iServiceRdv;
    private PatientRestClient patientRestClient;
    private MedecinRestClient medecinRestClient;

    @PostMapping("add")
    public ResponseEntity<Object>add(@RequestBody Rdv rdv){
        Rdv rdv1 = null;
        Optional<Patient> patient = patientRestClient.getPatientById(rdv.getPatientId());
        Optional<Medecin> medecin = medecinRestClient.getMedecinById(rdv.getMedecinId());
        if (patient.isPresent() && medecin.isPresent())
            rdv1 = iServiceRdv.addRdv(rdv);
        if(rdv1!=null)
            return new ResponseEntity<>(rdv, HttpStatus.CREATED);
        else
            return new ResponseEntity<>("Le Rdv ne peut pas etre crée !!",HttpStatus.CREATED);
    }

    @GetMapping("all")
    public List<Rdv> allRdv() {
        List<Rdv> rdvs = iServiceRdv.getAllRdvs();
        for (Rdv rdv : rdvs) {
        Optional<Patient> patient = patientRestClient.getPatientById(rdv.getPatientId());

        Optional<Medecin> medecin = medecinRestClient.getMedecinById(rdv.getMedecinId());
        rdv.setPatient(patient.get());
        rdv.setMedecin(medecin.get());
        }
        return rdvs;
    }

@GetMapping("{idp}/{idm}")
public List<Rdv> findRdvByPatientAndMedecin(@PathVariable int idp, @PathVariable int idm){
    return iServiceRdv.findRdvsByIds(idp,idm);
}

@GetMapping("bydate/{date}")
public List<Rdv> findRdvByDate(@PathVariable String date){
    return iServiceRdv.findRdvsByDate(date);
}

@GetMapping("{id}")
public Rdv getById(@PathVariable int id){
    Rdv rdv = iServiceRdv.getRdvById(id);
    Optional<Patient> patient = patientRestClient.getPatientById(rdv.getPatientId());
    Optional<Medecin> medecin = medecinRestClient.getMedecinById(rdv.getMedecinId());
    rdv.setPatient(patient.get());
    rdv.setMedecin(medecin.get());
    return rdv;
}
}
