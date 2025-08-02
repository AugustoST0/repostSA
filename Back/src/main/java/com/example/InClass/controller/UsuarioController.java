package com.example.InClass.controller;

import com.example.InClass.model.Usuario;
import com.example.InClass.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.http.ResponseEntity;

@CrossOrigin(origins = { "http://localhost:5173", "http://localhost:8081" }) // Endereco do front app
@RestController

@RequestMapping("/usuario")
public class UsuarioController {
    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    @PostMapping
    public Usuario criarUsuario(@RequestBody Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    @DeleteMapping("/{id_usuario}")
    public ResponseEntity<String> deletarUsuario(@PathVariable Integer id_usuario) {
        if (usuarioRepository.existsById(id_usuario)) {
            usuarioRepository.deleteById(id_usuario);
            return ResponseEntity.ok("Usuario deletado com sucesso");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id_usuario}")
    public ResponseEntity<Usuario> atualizarUsuario(@PathVariable Integer id_usuario,
            @RequestBody Usuario usuarioAtualizado) {
        if (usuarioRepository.existsById(id_usuario)) {
            Usuario usuario = usuarioRepository.findById(id_usuario).get();
            usuario.setNome(usuarioAtualizado.getNome());
            usuario.setSenha(usuarioAtualizado.getSenha());
            usuario.setEmail(usuarioAtualizado.getEmail());
            usuario.setTipo(usuarioAtualizado.getTipo());
            usuario.setCPF(usuarioAtualizado.getCPF());

            Usuario usuarioAtualizadoBD = usuarioRepository.save(usuario);
            return ResponseEntity.ok(usuarioAtualizadoBD);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}