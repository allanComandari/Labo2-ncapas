package com.example.pirataslabo2.controller;


import com.example.pirataslabo2.domain.entity.Pirate;
import com.example.pirataslabo2.service.PirateService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/pirates")
public class PirateController {

    private final PirateService pirateService;

    public PirateController(PirateService pirateService){
        this.pirateService = pirateService;
    }

    @PostMapping
    public Pirate create(@RequestBody Pirate pirate){
        return pirateService.save(pirate);
    }

    @GetMapping
    public List<Pirate> getAll(){
        return pirateService.findAll();
    }

    @GetMapping("/{id}")
    public Pirate getById(@PathVariable UUID id){
        return pirateService.findById(id);
    }

    @PutMapping("/{id}")
    public Pirate update(
            @PathVariable UUID id,
            @RequestBody Pirate pirate
    ){
        return pirateService.update(id, pirate);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id){
        pirateService.delete(id);
    }


}


