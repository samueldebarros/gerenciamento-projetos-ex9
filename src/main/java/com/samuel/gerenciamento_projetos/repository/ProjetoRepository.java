package com.samuel.gerenciamento_projetos.repository;

import com.samuel.gerenciamento_projetos.entity.ProjetoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjetoRepository extends JpaRepository<ProjetoEntity, Long> {
}
