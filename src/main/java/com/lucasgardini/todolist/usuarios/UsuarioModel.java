package com.lucasgardini.todolist.usuarios;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity(name = "usuarios")
public class UsuarioModel {
	@Id
	@GeneratedValue(generator = "UUID")
	private UUID id;

	@Column(unique = true, nullable = false)
	private String usuario;

	@Column(nullable = false)
	private String nome;

	@Column(nullable = false)
	private String senha;

	@CreationTimestamp
	private LocalDateTime dataCriacao;
}
