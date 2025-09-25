package com.contatos.Contatos.Controller;

import com.contatos.Contatos.Entity.ContatoEntity;
import com.contatos.Contatos.Repository.ContatoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contatos")

public class ContatoController {

    private final ContatoRepository repository;

    public ContatoController(ContatoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<ContatoEntity> listarContato() {
        return repository.findAll();
    }

    @PostMapping
    public  ContatoEntity criarContato(@RequestBody ContatoEntity contato) {
        return repository.save(contato);
    }

    @PutMapping("/{id}")
    public ContatoEntity atualizarContato(@PathVariable Long id, @RequestBody ContatoEntity contato) {
        contato.setId(id);
        return repository.save(contato);
    }

    @DeleteMapping("/{id}")
    public void deletarContato(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
