package com.example.pirataslabo2.domain.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "Pirate")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class Pirate {

    @Id
    @GeneratedValue
    private UUID id;
    private String name;
    private Double bounty;
    private String crew;
    private Boolean isAlive;
}
