package com.example.potilaskanta.controlleri;
import com.example.potilaskanta.moduuli.Hoitojakso;
import com.example.potilaskanta.service.HoitojaksoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/hoitojakso")
public class HoitojaksoControlleri {

    @Autowired
    HoitojaksoService hoitojaksoService;

    @PostMapping("/lisaa/{potilasId}/hoitojakso")
    public Hoitojakso lisaapotilasHoitojaksolle(@PathVariable Long potilasId, @RequestBody Hoitojakso hoitojakso) {
        return hoitojaksoService.lisaapotilasHoitojaksolle(potilasId,hoitojakso);
    }
    @PostMapping("/lisaa/hoitojakso")
    public Hoitojakso lisaahoitojakso(@RequestBody Hoitojakso hoitojakso) {
        return hoitojaksoService.luohoitojakso(hoitojakso);
    }

    @DeleteMapping("/poista/{hoitojaksoId}")
    public boolean poistaHoitojakso(@PathVariable Long hoitojaksoId) {
        return hoitojaksoService.poistaHoitojakso(hoitojaksoId);
    }

    @GetMapping("/naytahoitojaksot/{potilasId}")
    public List<Hoitojakso> naytapotilaanHoitojaksot(@PathVariable Long potilasId) {
        return hoitojaksoService.naytaPotilaanhoitojaksot(potilasId);
    }

    @PostMapping("/viehoitoyksikkoon/{hoitoyksikkoId}/{hoitojaksoId}")
    public Hoitojakso viehoitojaksoYksikkoon(@PathVariable Long hoitoyksikkoId, @PathVariable Long hoitojaksoId) {
        return hoitojaksoService.vieHoitojaksoYksikkoon(hoitoyksikkoId,hoitojaksoId);
    }

    @GetMapping("/kaikki")
    public List<Hoitojakso> kaikkihoitojaksot() {
        return hoitojaksoService.haekaikkiHoitojaksot();
    }
}
