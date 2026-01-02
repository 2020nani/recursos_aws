package com.example.handler;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
public class Usuario extends PanacheEntity {
    public String nome;
    public String email;
    public String logradouro;
    public String urlS3;
}

