package com.example.potilaskanta.service;

import com.example.potilaskanta.moduuli.Diagnoosi;
import com.example.potilaskanta.moduuli.Potilas;
import com.example.potilaskanta.repo.DiagnoosiRepo;
import com.example.potilaskanta.repo.PotilasRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class DiagnoosiService {

    @Autowired
    private DiagnoosiRepo diagnoosiRepo;
    @Autowired
    PotilasRepo potilasRepo;

    public Diagnoosi lisaaDiagnoosi(Long potilasId, Diagnoosi diagnoosi) {
        Potilas potilas = potilasRepo.findById(potilasId) // etsitään oikea potilas reposta
                .orElseThrow(() -> new RuntimeException("Potilasta ei löytynyt"));


        diagnoosi.setPotilas(potilas); // asetetaan potilas diagnoosiin
        return  diagnoosiRepo.save(diagnoosi);

    }

    public boolean poistaDiagnoosi(Long diagnoosiid) {
        if (diagnoosiRepo.existsById(diagnoosiid)) {
            diagnoosiRepo.deleteById(diagnoosiid);
            System.out.println("onnistunut poisto: ");
            return true;
        }
        System.out.println("epäonnistunut poisto: ei diagnoosia id:lle");
        return false;
    }

}
