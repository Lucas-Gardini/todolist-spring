package com.lucasgardini.todolist.tarefas;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ITarefaRepository extends JpaRepository<TarefaModel, UUID> {
	List<TarefaModel> findByIdUsuario(UUID idUsuario, Pageable pageable);

	Optional<TarefaModel> findByIdAndIdUsuario(UUID id, UUID idUsuario);
}
