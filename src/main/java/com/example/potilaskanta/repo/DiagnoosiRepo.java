package com.example.potilaskanta.repo;

import com.example.potilaskanta.moduuli.Diagnoosi;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DiagnoosiRepo extends JpaRepository<Diagnoosi, Long> {
}
