package com.diegodmol.usuario.infrasctruture.repository;

import com.diegodmol.usuario.infrasctruture.entities.Telefone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TelefoneRepository extends JpaRepository<Telefone, Long> {


}
