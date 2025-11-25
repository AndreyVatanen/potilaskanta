package com.example.potilaskanta.controlleri;
import com.example.potilaskanta.moduuli.Henkilokunta;
import com.example.potilaskanta.service.HenkilokuntaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/henkilokunta")
public class HenkilokuntaControlleri {

    @Autowired
    HenkilokuntaService henkilokuntaService;

    @PostMapping("/lisaajaksolle/{henkiloId}/{hoitojaksoId}")
    public Henkilokunta lisaahenkilokuntaHoitojaksolle(@PathVariable Long henkiloId, @PathVariable Long hoitojaksoId){
        return henkilokuntaService.lisaaHenkilokuntaHoitojaksolle(henkiloId, hoitojaksoId);
    }

    @PostMapping("/lisaayksikkoon/{henkiloId}/{yksikkoId}")
    public Henkilokunta lisaahenkilokuntaYksikkoon(@PathVariable Long henkiloId, @PathVariable Long yksikkoId) {
        return henkilokuntaService.lisaaHenkilokuntaYksikkoon(henkiloId, yksikkoId);
    }

    @GetMapping("/haetyontekija/{henkiloId}")
    public Henkilokunta haetyontekija(@PathVariable Long henkiloId) {
        return henkilokuntaService.haeHenkilokunnasta(henkiloId);
    }

    @DeleteMapping("/poistatyontekija/{henkiloId}")
    public boolean poistaTyontekija(@PathVariable  Long henkiloId) {
        return henkilokuntaService.poistaHenkilokunnasta(henkiloId);
    }

    @GetMapping("/kaikkityontekijat")
    public List<Henkilokunta> kaikkityontekijat() {
        return henkilokuntaService.haekaikkiHenkilokunta();
    }

    @PostMapping("/uusityontekija")
    public Henkilokunta luotyontekija(@RequestBody Henkilokunta uusityontekija) {
        return henkilokuntaService.luoTyontekija(uusityontekija);
    }
}
