package com.example.potilaskanta.controlleri;
import com.example.potilaskanta.moduuli.Potilas;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.potilaskanta.service.PotilasService;
import java.util.List;


@RestController
@RequestMapping("/api")
public class PotilasControlleri {

    @Autowired
    PotilasService potilasService;

    @PostMapping("/lisaa")
    public Potilas lisaapotilas(@RequestBody Potilas potilas) {
        return potilasService.lisaaPotilas(potilas);
    }

    @GetMapping("/kaikki")
    public List<Potilas> naytaKaikki() {
        return potilasService.naytaPotilaat();
    }

    @GetMapping("/potilas/{id}")
    public Potilas haePotilas(@PathVariable long id) {
        return potilasService.haePotilas(id);
    }

    @DeleteMapping("/poista/{id}")
    public boolean poistaPotilas(@PathVariable  long id) {
        return potilasService.poistaPotilas(id);
    }
}
