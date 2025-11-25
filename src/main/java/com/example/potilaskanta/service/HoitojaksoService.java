package com.example.potilaskanta.service;
import com.example.potilaskanta.moduuli.Hoitojakso;
import com.example.potilaskanta.moduuli.Hoitoyksikko;
import com.example.potilaskanta.moduuli.Potilas;
import com.example.potilaskanta.repo.HoitojaksoRepo;
import com.example.potilaskanta.repo.HoitoyksikkoRepo;
import com.example.potilaskanta.repo.PotilasRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HoitojaksoService {

    @Autowired
    HoitojaksoRepo hoitojaksoRepo;

    @Autowired
    PotilasRepo potilasRepo;

    @Autowired
    HoitoyksikkoRepo hoitoyksikkoRepo;

    public Hoitojakso lisaapotilasHoitojaksolle(Long potilasId, Hoitojakso hoitojakso) {
     Potilas potilas = potilasRepo.findById(potilasId).orElseThrow(() -> new RuntimeException("Potilasta ei löytynyt"));
     hoitojakso.setPotilas(potilas);
     return hoitojaksoRepo.save(hoitojakso);
    }

    public boolean poistaHoitojakso(Long hoitojaksoId) {
        if (hoitojaksoRepo.existsById(hoitojaksoId)) {
            hoitojaksoRepo.deleteById(hoitojaksoId);
            return true;
        }
        return false;
    }

    public List<Hoitojakso> naytaPotilaanhoitojaksot(Long potilasId) {
        Potilas potilas = potilasRepo.findById(potilasId)
                .orElseThrow(() -> new RuntimeException("Potilasta ei löytynyt"));
        return potilas.getHoitojaksot();
    }


    public Hoitojakso vieHoitojaksoYksikkoon(Long hoitoyksikkoId, Long hoitojaksoId){
        Hoitojakso hoitojakso = hoitojaksoRepo.findById(hoitojaksoId).orElseThrow(() -> new RuntimeException("hoitojaksoa ei löytynyt"));
        Hoitoyksikko hoitoyksikko = hoitoyksikkoRepo.findById(hoitoyksikkoId).orElseThrow(() -> new RuntimeException("hoitoyksikkoä ei löytynyt"));

        // lisätään hoitoyksikkö hoitojakson listaan
        hoitojakso.getHoitavataho().add(hoitoyksikko);

        // tallenetaan omistava entiteetti (Hoitojakso)
        return hoitojaksoRepo.save(hoitojakso);
    }

    public List<Hoitojakso> haekaikkiHoitojaksot() {
        return hoitojaksoRepo.findAll();
    }


    public Hoitojakso luohoitojakso(Hoitojakso hoitojakso)  {
        return hoitojaksoRepo.save(hoitojakso);
    }
}
