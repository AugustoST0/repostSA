package com.example.InClass.model;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.*;

@Entity
@Getter
@Setter
public class Sala {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_tipo;
    private String data_hora;
    private String nome;
    private String professor;
    private String comentario;
    
    @ManyToOne
    private Usuario usuario;
}   
