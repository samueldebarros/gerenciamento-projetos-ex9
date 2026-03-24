package com.samuel.gerenciamento_projetos.service;

import com.samuel.gerenciamento_projetos.entity.ProjetoEntity;
import com.samuel.gerenciamento_projetos.repository.ProjetoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjetoService {

    @Autowired
    private ProjetoRepository projetoRepository;

    public ProjetoEntity save(ProjetoEntity novoProjeto) {
        return projetoRepository.save(novoProjeto);
    }

    public List<ProjetoEntity> findAll() {
        return projetoRepository.findAll();
    }

    public Optional<ProjetoEntity> findById(Long id) {
        return projetoRepository.findById(id);
    }

    public void deleteById(Long id) {
        projetoRepository.deleteById(id);
    }

    public ProjetoEntity atualizar(Long id, ProjetoEntity atualizarProjeto) {
        ProjetoEntity entity = projetoRepository.findById(id).get();

        entity.setName(atualizarProjeto.getName());
        entity.setStartDate(atualizarProjeto.getStartDate());
        entity.setEndDate(atualizarProjeto.getEndDate());

        return projetoRepository.save(entity);
    }

}
