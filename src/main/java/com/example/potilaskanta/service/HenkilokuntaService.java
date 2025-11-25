package com.example.potilaskanta.service;
import com.example.potilaskanta.moduuli.Henkilokunta;
import com.example.potilaskanta.moduuli.Hoitojakso;
import com.example.potilaskanta.moduuli.Hoitoyksikko;
import com.example.potilaskanta.repo.HenkilokuntaRepo;
import com.example.potilaskanta.repo.HoitojaksoRepo;
import com.example.potilaskanta.repo.HoitoyksikkoRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HenkilokuntaService {


    @Autowired
    HenkilokuntaRepo henkilokuntaRepo;

    @Autowired
    HoitojaksoRepo hoitojaksoRepo;

    @Autowired
    HoitoyksikkoRepo hoitoyksikkoRepo;

    public Henkilokunta lisaaHenkilokuntaHoitojaksolle(Long henkiloId, Long hoitojaksoId) {
        Henkilokunta henkilokunta = henkilokuntaRepo.findById(henkiloId).orElseThrow(() -> new RuntimeException("työntekijää ei löytynyt"));
        Hoitojakso hoitojakso = hoitojaksoRepo.findById(hoitojaksoId).orElseThrow(() -> new RuntimeException("hoitojaksoa ei löytynyt"));

        hoitojakso.getHenkilokunta().add(henkilokunta);

        hoitojaksoRepo.save(hoitojakso);
        return henkilokuntaRepo.save(henkilokunta);

    }

    public Henkilokunta lisaaHenkilokuntaYksikkoon(Long henkiloId, Long yksikkoId) {
        Henkilokunta henkilokunta = henkilokuntaRepo.findById(henkiloId).orElseThrow(() -> new RuntimeException("työntekijää ei löytynyt"));
        Hoitoyksikko hoitoyksikko = hoitoyksikkoRepo.findById(yksikkoId).orElseThrow(() -> new RuntimeException("yksikköä ei löytynyt"));

        henkilokunta.getYksikot().add(hoitoyksikko);

        return henkilokuntaRepo.save(henkilokunta);

    }


    public Henkilokunta haeHenkilokunnasta(Long henkiloId) {
        if (henkilokuntaRepo.existsById(henkiloId)) {
            Henkilokunta henkilo = henkilokuntaRepo.getReferenceById(henkiloId);
            return henkilo;
        }
        System.out.println("Ei löytynyt");
        return null;

    }

    public boolean poistaHenkilokunnasta(Long henkiloId) {
        if (henkilokuntaRepo.existsById(henkiloId)) {
            henkilokuntaRepo.deleteById(henkiloId);
            return true;
        }
        return false;
    }

    public Henkilokunta luoTyontekija(Henkilokunta henkilokunta) {
        return henkilokuntaRepo.save(henkilokunta);
    }

    public List<Henkilokunta> haekaikkiHenkilokunta() {
        List<Henkilokunta> kaikki = henkilokuntaRepo.findAll();
        return kaikki;
    }
}
