package com.example.potilaskanta.service;
import com.example.potilaskanta.moduuli.Hoitojakso;
import com.example.potilaskanta.moduuli.Hoitoyksikko;
import com.example.potilaskanta.repo.HoitojaksoRepo;
import com.example.potilaskanta.repo.HoitoyksikkoRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HoitoyksikkoService {

    @Autowired
    HoitoyksikkoRepo hoitoyksikkoRepo;


    public List<Hoitoyksikko> haekaikkiHoitoyksikot() {
        return hoitoyksikkoRepo.findAll();
    }

    public Hoitoyksikko luoHoitoyksikko(Hoitoyksikko hoitoyksikko) {
        return hoitoyksikkoRepo.save(hoitoyksikko);
    }

    public boolean poistaHoitoyksikko(Long hoitoyksikkoId) {
        if (hoitoyksikkoRepo.existsById(hoitoyksikkoId)) {
            hoitoyksikkoRepo.deleteById(hoitoyksikkoId);
            return true;
        }
        return false;
    }
}
