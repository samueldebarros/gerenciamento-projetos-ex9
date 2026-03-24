package com.samuel.gerenciamento_projetos.controller;

import com.samuel.gerenciamento_projetos.entity.ProjetoEntity;
import com.samuel.gerenciamento_projetos.service.ProjetoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path="/projetos")
public class ProjetoController {

    @Autowired
    private ProjetoService projetoService;

    @PostMapping
    public ResponseEntity<ProjetoEntity> save(@RequestBody ProjetoEntity novoProjeto)  {
        ProjetoEntity projeto = projetoService.save(novoProjeto);
        return ResponseEntity.status(201).body(projeto);
    }

    @GetMapping
    public ResponseEntity<List<ProjetoEntity>> findAll() {
        List<ProjetoEntity> projetoList = projetoService.findAll();
        return projetoList.isEmpty()
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok().body(projetoList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjetoEntity> findById(@PathVariable Long id) {
        Optional<ProjetoEntity> projeto = projetoService.findById(id);
        return projeto.isPresent()
                ? ResponseEntity.ok().body(projeto.get())
                : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Long id) {
        projetoService.deleteById(id);
        return ResponseEntity.status(204).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjetoEntity> atualizar(@PathVariable Long id, @RequestBody ProjetoEntity atualizarProjeto) {
        ProjetoEntity entity = projetoService.atualizar(id, atualizarProjeto);

        return ResponseEntity.ok(entity);
    }
}
