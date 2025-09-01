package com.coutodev.CadatroDeUsuarios.service;

import com.coutodev.CadatroDeUsuarios.DTO.UsuarioDto;
import com.coutodev.CadatroDeUsuarios.domin.Usuarios;
import com.coutodev.CadatroDeUsuarios.repository.UsuariosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuariosService {

    @Autowired
    private UsuariosRepository repository;

    public void SalvaUsuarios( UsuarioDto usuario){
        repository.saveAndFlush(usuario);
    }


    public Usuarios buscarPorEmail(String email)  {
        return repository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("email não encontrado"));

    }

    public void AtualizarPorId(Integer id , Usuarios usuarios){
        Usuarios usuarioEntity = repository.findById(id)
                .orElseThrow(()-> new RuntimeException("usuario não encontrado"));
        Usuarios usuarioAtualizado = usuarios.builder()
                .email(usuarios.getEmail() != null ? usuarios.getEmail() :
                        usuarioEntity.getEmail())
                .nome(usuarios.getNome() != null ? usuarios.getNome() : usuarioEntity.getNome())
                .id(usuarioEntity.getId())
                .build();
        repository.saveAndFlush(usuarioAtualizado);
    }

    public void deletePorEmail(String email){
        repository.deleteByEmail(email);
    }
}
