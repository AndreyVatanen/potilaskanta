package com.example.potilaskanta.repo;

import com.example.potilaskanta.moduuli.Henkilokunta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HenkilokuntaRepo extends JpaRepository<Henkilokunta, Long> {
}
