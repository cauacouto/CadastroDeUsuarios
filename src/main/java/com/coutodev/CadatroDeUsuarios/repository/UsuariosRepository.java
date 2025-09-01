package com.coutodev.CadatroDeUsuarios.repository;

import com.coutodev.CadatroDeUsuarios.DTO.UsuarioDto;
import com.coutodev.CadatroDeUsuarios.domin.Usuarios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface UsuariosRepository extends JpaRepository<Usuarios,Integer> {


    Optional<Usuarios> findByEmail(String email);


    @Transactional
    void deleteByEmail(String email);

    void saveAndFlush(UsuarioDto usuario);
}
