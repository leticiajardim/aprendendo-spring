package com.Leticia.aprendendoSpring.infrastucture.repository;

import com.Leticia.aprendendoSpring.infrastucture.entity.Telefone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TelefoneRepository extends JpaRepository<Telefone, Long> {
}
