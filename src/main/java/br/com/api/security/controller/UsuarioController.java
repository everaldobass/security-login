package br.com.api.security.controller;

import br.com.api.security.dto.UsuarioDTO;
import br.com.api.security.entity.Usuario;
import br.com.api.security.service.UsuarioService; 
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")

@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService service;

    @PostMapping
    public Usuario salvar(@RequestBody @Valid UsuarioDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
    public List<Usuario> listar() {
        return service.listar();
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
    
}
