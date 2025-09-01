package com.coutodev.CadatroDeUsuarios.domin;

import com.coutodev.CadatroDeUsuarios.DTO.UsuarioDto;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "usuarios")
@Entity

public class Usuarios {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    @Column(name = "email",unique = true)
    private String email;
    private String nome;




}
