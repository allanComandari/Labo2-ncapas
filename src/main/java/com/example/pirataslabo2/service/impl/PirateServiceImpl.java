package com.example.pirataslabo2.service.impl;

import com.example.pirataslabo2.domain.entity.Pirate;
import com.example.pirataslabo2.repository.PirateRepository;
import com.example.pirataslabo2.service.PirateService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;


@Service
public class PirateServiceImpl implements PirateService {

    private final PirateRepository pirateRepository;

    public PirateServiceImpl(PirateRepository pirateRepository){
        this.pirateRepository = pirateRepository;

    }

    @Override
    public Pirate save(Pirate pirate){
        return pirateRepository.save(pirate);
    }

    @Override
    public List<Pirate> findAll(){
        return pirateRepository.findAll();
    }

    @Override
    public Pirate findById(UUID id) {
        return pirateRepository.findById(id).orElse(null);
    }

    @Override
    public Pirate update(UUID id, Pirate pirate) {

        Pirate existingPirate = pirateRepository.findById(id).orElse(null);

        if(existingPirate != null){
            existingPirate.setName(pirate.getName());
            existingPirate.setBounty(pirate.getBounty());
            existingPirate.setCrew(pirate.getCrew());
            existingPirate.setIsAlive(pirate.getIsAlive());

            return pirateRepository.save(existingPirate);
        }
        return null;
    }

    @Override
    public void delete(UUID id) {
        pirateRepository.deleteById(id);

    }


}
