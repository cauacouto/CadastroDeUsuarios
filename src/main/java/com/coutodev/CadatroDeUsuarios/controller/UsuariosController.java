package com.coutodev.CadatroDeUsuarios.controller;

import com.coutodev.CadatroDeUsuarios.DTO.UsuarioDto;
import com.coutodev.CadatroDeUsuarios.domin.Usuarios;
import com.coutodev.CadatroDeUsuarios.service.UsuariosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Usuarios")
public class UsuariosController {

    @Autowired
    private UsuariosService service;

    @PostMapping
    public ResponseEntity<UsuarioDto> SalvarUsuario(@RequestBody UsuarioDto dto){
        service.SalvaUsuarios(dto);
        return ResponseEntity.ok().build();

    }

    @GetMapping
    public ResponseEntity<Usuarios> BuscarPorEmail(@RequestParam String email){
        return ResponseEntity.ok(service.buscarPorEmail(email));
    }

    @PutMapping
    public ResponseEntity<Void> AtualizarPorId(@RequestParam Integer id , @RequestBody Usuarios usuarios){
        service.AtualizarPorId(id,usuarios);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping

    public ResponseEntity<Void> deletarPorEmail(@RequestParam String email){
        service.deletePorEmail(email);

        return ResponseEntity.ok().build();
    }
}
