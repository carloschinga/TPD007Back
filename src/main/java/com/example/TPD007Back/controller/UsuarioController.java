package com.example.TPD007Back.controller;


import java.util.List;
import java.util.Optional;

import com.example.TPD007Back.dto.CredencialMensaje;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.TPD007Back.entity.Usuario;
import com.example.TPD007Back.service.UsuarioService;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*") // Permite llamadas desde cualquier frontend
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public CredencialMensaje validarUsuario(@RequestBody Usuario usuario) {

        boolean b= usuarioService.validarUsuario(usuario.getLogiUsua(),usuario.getPassUsua());
        if(b){
            return new  CredencialMensaje("ok","Credenciales Correctas");
        }
        else
            return new  CredencialMensaje("error","Credenciales Incorrectas");

    }

    /*
    // Listar todos
    @GetMapping
    public List<Usuario> listar() {
        return usuarioService.listarTodos();
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtenerPorId(@PathVariable Integer id) {
        Optional<Usuario> usuario = usuarioService.obtenerPorId(id);
        return usuario.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Crear nuevo usuario
    @PostMapping
    public Usuario crear(@RequestBody Usuario usuario) {
        return usuarioService.guardar(usuario);
    }

    // Actualizar usuario
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizar(@PathVariable Integer id, @RequestBody Usuario usuario) {
        Optional<Usuario> usuarioExistente = usuarioService.obtenerPorId(id);
        if (usuarioExistente.isPresent()) {
            Usuario u = usuarioExistente.get();
            u.setLogiUsua(usuario.getLogiUsua());
            u.setPassUsua(usuario.getPassUsua());
            return ResponseEntity.ok(usuarioService.guardar(u));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Eliminar usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        usuarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }*/
}