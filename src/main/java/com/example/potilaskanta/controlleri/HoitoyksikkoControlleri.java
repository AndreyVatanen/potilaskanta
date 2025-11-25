package com.example.potilaskanta.controlleri;


import com.example.potilaskanta.moduuli.Hoitoyksikko;
import com.example.potilaskanta.service.HoitoyksikkoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hoitoyksikko")
public class HoitoyksikkoControlleri {

    @Autowired
    HoitoyksikkoService hoitoyksikkoService;


    @PostMapping("/uusiyksikko")
    public Hoitoyksikko luohoitoyksikko(@RequestBody Hoitoyksikko uusihoitoyksikko) {
        return hoitoyksikkoService.luoHoitoyksikko(uusihoitoyksikko);
    }

    @GetMapping("/kaikki")
    public List<Hoitoyksikko> kaikkiyksikot() {
        return hoitoyksikkoService.haekaikkiHoitoyksikot();
    }

    @DeleteMapping("/poista/{yksikkoId}")
    public boolean poistaYksikko(@PathVariable Long yksikkoId) {
        return hoitoyksikkoService.poistaHoitoyksikko(yksikkoId);
    }
}
