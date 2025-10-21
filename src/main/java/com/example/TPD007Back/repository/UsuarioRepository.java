package com.example.TPD007Back.repository;

import com.example.TPD007Back.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    // Ejemplo: buscar usuario por login
    Usuario findByLogiUsua(String logiUsua);
}