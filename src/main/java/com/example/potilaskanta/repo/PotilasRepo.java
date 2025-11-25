package com.example.potilaskanta.repo;

import com.example.potilaskanta.moduuli.Potilas;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PotilasRepo extends JpaRepository<Potilas, Long> {
}
