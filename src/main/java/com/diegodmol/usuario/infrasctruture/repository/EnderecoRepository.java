package com.diegodmol.usuario.infrasctruture.repository;

import com.diegodmol.usuario.infrasctruture.entities.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnderecoRepository extends JpaRepository<Endereco, Long> {


}
