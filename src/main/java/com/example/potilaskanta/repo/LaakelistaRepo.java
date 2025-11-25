package com.example.potilaskanta.repo;

import com.example.potilaskanta.moduuli.LaakeLista;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LaakelistaRepo extends JpaRepository<LaakeLista, Long> {
}
