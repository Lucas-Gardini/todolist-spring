package com.lucasgardini.todolist.tarefas;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lucasgardini.todolist.utils.Utils;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {
	@Autowired
	private ITarefaRepository tarefaRepository;

	@GetMapping("/")
	public ResponseEntity<List<TarefaModel>> listar(@RequestParam("start") Integer start,
			@RequestParam("size") Integer size,
			HttpServletRequest request) {
		var usuarioId = (UUID) request.getAttribute("usuarioId");
		var tarefas = tarefaRepository.findByIdUsuario(usuarioId, PageRequest.of(start, size));
		return ResponseEntity.ok(tarefas);
	}

	@PostMapping("/")
	public ResponseEntity<?> criar(@RequestBody TarefaModel tarefa, HttpServletRequest request) {
		tarefa.setIdUsuario((UUID) request.getAttribute("usuarioId"));

		if (tarefa.getDataInicio() != null && tarefa.getDataFim() != null) {
			var dataInicio = tarefa.getDataInicio();
			var dataFim = tarefa.getDataFim();

			if (dataInicio.isAfter(dataFim)) {
				return ResponseEntity.badRequest().body("Data de início não pode ser após a data de fim");
			}
		}

		try {
			tarefaRepository.save(tarefa);
			return ResponseEntity.ok(tarefa);
		} catch (Exception e) {
			return ResponseEntity.badRequest().body("Erro ao criar tarefa: " + e.getMessage());
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> atualizar(@RequestBody TarefaModel tarefa, @PathVariable UUID id,
			HttpServletRequest request) {
		var usuarioId = (UUID) request.getAttribute("usuarioId");
		var tarefaDB = tarefaRepository.findByIdAndIdUsuario(id, usuarioId).orElse(null);
		if (tarefaDB == null) {
			return ResponseEntity.notFound().build();
		}

		// Validação caso a query seja feita com findById ao invés de
		// findByIdAndIdUsuario
		// if (!tarefaDB.getIdUsuario().equals(usuarioId)) {
		// return ResponseEntity.status(401).body("Usuário não autorizado a atualizar
		// esta tarefa");
		// }

		Utils.copyNonNullProperties(tarefa, tarefaDB);

		try {
			tarefaRepository.save(tarefaDB);
			return ResponseEntity.ok(tarefaDB);
		} catch (Exception e) {
			return ResponseEntity.badRequest().body("Erro ao atualizar tarefa: " + e.getMessage());
		}
	}
}
