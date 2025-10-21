package com.example.TPD007Back.service;

import com.example.TPD007Back.entity.Usuario;
import com.example.TPD007Back.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    /*public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> obtenerPorId(Integer id) {
        return usuarioRepository.findById(id);
    }

    public Usuario guardar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public void eliminar(Integer id) {
        usuarioRepository.deleteById(id);
    }

    public Usuario buscarPorLogin(String login) {
        return usuarioRepository.findByLogiUsua(login);
    }*/

    public boolean validarUsuario(String login, String pass) {
        Usuario u= usuarioRepository.findByLogiUsua(login);
        if(u!=null){
            return u.getPassUsua().equals(pass);
        }
        return false;
    }
}
