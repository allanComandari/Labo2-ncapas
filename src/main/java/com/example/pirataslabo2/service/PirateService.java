package com.example.pirataslabo2.service;

import com.example.pirataslabo2.domain.entity.Pirate;

import java.util.List;
import java.util.UUID;

public interface PirateService {

    Pirate save(Pirate pirate);

    List<Pirate> findAll();

    Pirate findById(UUID id);

    Pirate update(UUID id, Pirate pirate);

    void delete(UUID id);
}
