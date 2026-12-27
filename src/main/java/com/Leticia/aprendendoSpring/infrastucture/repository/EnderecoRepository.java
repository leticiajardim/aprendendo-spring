package com.Leticia.aprendendoSpring.infrastucture.repository;

import com.Leticia.aprendendoSpring.infrastucture.entity.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnderecoRepository extends JpaRepository<Endereco, Long>{

}
