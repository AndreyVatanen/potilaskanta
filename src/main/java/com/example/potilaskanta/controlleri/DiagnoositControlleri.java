package com.example.potilaskanta.controlleri;
import com.example.potilaskanta.moduuli.Diagnoosi;
import com.example.potilaskanta.service.DiagnoosiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/diagnoosit")
public class DiagnoositControlleri {

    @Autowired
    DiagnoosiService diagnoosiService;

    @PostMapping("/potilas/{potilasId}/lisaa")
    public Diagnoosi lisaaDiagnoosi(@PathVariable Long potilasId,
                                    @RequestBody Diagnoosi diagnoosi) {
        return diagnoosiService.lisaaDiagnoosi(potilasId,diagnoosi);
    }

    @DeleteMapping("/poista/{diagnoosiId}")
    public boolean poistaDiagnoosi(@PathVariable Long diagnoosiId) {
        return diagnoosiService.poistaDiagnoosi(diagnoosiId);
    }

}
