package com.lucasgardini.todolist.tarefas;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import com.lucasgardini.todolist.tarefas.enums.TarefaPrioridade;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity(name = "tarefas")
public class TarefaModel {
	@Id
	@GeneratedValue(generator = "UUID")
	private UUID id;

	@Column(length = 50, nullable = false)
	private String titulo;

	@Column(length = 200, nullable = true)
	private String descricao;

	private LocalDateTime dataInicio;
	private LocalDateTime dataFim;

	@Enumerated(EnumType.STRING)
	private TarefaPrioridade prioridade = TarefaPrioridade.BAIXA;

	private UUID idUsuario;

	@CreationTimestamp
	private LocalDateTime dataCriacao;

	public void setTitulo(String titulo) {
		if (titulo.length() > 50) {
			throw new IllegalArgumentException("Título não pode ter mais de 50 caracteres!");
		}
		this.titulo = titulo;
	}

	public void setDescricao(String descricao) {
		if (descricao != null && descricao.length() > 200) {
			throw new IllegalArgumentException("Descrição não pode ter mais de 200 caracteres!");
		}
		this.descricao = descricao;
	}
}
