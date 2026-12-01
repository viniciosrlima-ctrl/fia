package com.senai.fia.repository;

import com.senai.fia.entity.Pista;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PistaRepository
        extends JpaRepository<Pista, Integer> {

}
