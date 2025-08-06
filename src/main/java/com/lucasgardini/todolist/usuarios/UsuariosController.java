package com.lucasgardini.todolist.usuarios;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import at.favre.lib.crypto.bcrypt.BCrypt;

@RestController
@RequestMapping("/usuarios")
public class UsuariosController {

	@Autowired
	private IUsuarioRepository usuarioRepository;

	@PostMapping("/")
	public ResponseEntity<?> criar(@RequestBody UsuarioModel usuario) {
		if (this.usuarioRepository.existsByUsuario(usuario.getUsuario())) {
			return ResponseEntity.badRequest().body("Usuário já existe");
		}

		var senha = BCrypt.withDefaults().hashToString(12, usuario.getSenha().toCharArray());
		usuario.setSenha(senha);

		var usuarioCriado = this.usuarioRepository.save(usuario);
		return ResponseEntity.ok(usuarioCriado);
	}
}
