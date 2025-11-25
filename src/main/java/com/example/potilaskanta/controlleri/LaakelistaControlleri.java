package com.example.potilaskanta.controlleri;
import com.example.potilaskanta.moduuli.LaakeLista;
import com.example.potilaskanta.service.LaakeListaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/laakelista")
public class LaakelistaControlleri {


    @Autowired
    LaakeListaService laakeListaService;

    @PostMapping("potilas/{potilasId}/lisaa")
    public LaakeLista lisaaLaake(@PathVariable Long potilasId, @RequestBody LaakeLista laakeLista) {
        return laakeListaService.lisaaLaake(potilasId,laakeLista);
    }

    @DeleteMapping("/poista/{laakeId}")
    public boolean poistaLaake(@PathVariable Long laakeId) {
        return laakeListaService.poistaLaake(laakeId);
    }

}
