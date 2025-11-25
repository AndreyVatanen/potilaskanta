package com.example.potilaskanta.service;
import com.example.potilaskanta.moduuli.Diagnoosi;
import com.example.potilaskanta.moduuli.Potilas;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.potilaskanta.repo.PotilasRepo;
import java.util.List;


@Service
public class PotilasService {

    @Autowired
    private PotilasRepo potilasRepo;

    public Potilas lisaaPotilas(Potilas potilas) {
        if (potilas.getDiagnoosit() != null) {
            for (Diagnoosi d : potilas.getDiagnoosit()) {
                d.setPotilas(potilas); //asetetaan potilaaseen
            }
        }
        return potilasRepo.save(potilas);
    }

    public List<Potilas> naytaPotilaat() {
        List<Potilas> kaikki = potilasRepo.findAll();
        return kaikki;
    }

    public Potilas haePotilas(long id) {
        return potilasRepo.findById(id).orElse(null);
    }

    public boolean  poistaPotilas(long id) {
        if (potilasRepo.existsById(id)) {
            potilasRepo.deleteById(id);
            System.out.println("poistettu");
            return true;
        }
        System.out.println("ei poistettavaa kyseisellä id:llä");
        return false;
    }
}
