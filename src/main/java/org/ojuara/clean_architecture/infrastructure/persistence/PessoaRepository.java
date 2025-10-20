package org.ojuara.clean_architecture.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


public interface PessoaRepository extends JpaRepository<PessoaEntity, Long> {


    Optional<PessoaEntity> findByCpfCnpj(String cpfCnpj);
}
