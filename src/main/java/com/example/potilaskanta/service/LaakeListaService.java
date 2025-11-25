package com.example.potilaskanta.service;


import com.example.potilaskanta.moduuli.LaakeLista;
import com.example.potilaskanta.moduuli.Potilas;
import com.example.potilaskanta.repo.LaakelistaRepo;
import com.example.potilaskanta.repo.PotilasRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LaakeListaService {

    @Autowired
    LaakelistaRepo laakelistaRepo;

    @Autowired
    PotilasRepo potilasRepo;

    public LaakeLista lisaaLaake(Long potilasId, LaakeLista laakeLista) {
        Potilas potilas = potilasRepo.findById(potilasId) // etsitään oikea potilas reposta
                .orElseThrow(() -> new RuntimeException("Potilasta ei löytynyt"));
        laakeLista.setPotilas(potilas);
        potilas.getLääkkeet().add(laakeLista);
        return laakelistaRepo.save(laakeLista);
    }

    public boolean poistaLaake(Long laakeId) {
        if (laakelistaRepo.existsById(laakeId)) {
            laakelistaRepo.deleteById(laakeId);
            System.out.println("onnistunut poisto");
            return true;
        }
        return false;
    }
}
