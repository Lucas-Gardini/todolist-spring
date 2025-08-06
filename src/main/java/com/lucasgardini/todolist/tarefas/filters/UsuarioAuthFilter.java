package com.lucasgardini.todolist.tarefas.filters;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.lucasgardini.todolist.usuarios.IUsuarioRepository;

import at.favre.lib.crypto.bcrypt.BCrypt;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class UsuarioAuthFilter extends OncePerRequestFilter {

	@Autowired
	private IUsuarioRepository usuarioRepository;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		var path = request.getServletPath();
		if (!path.startsWith("/tarefas/")) {
			filterChain.doFilter(request, response);
			return;
		}

		String authorizationHeader = request.getHeader("Authorization");
		if (authorizationHeader == null) {
			response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Usuário não autenticado");
			return;
		}

		var authBase64 = authorizationHeader.split(" ")[1];
		var decodedAuth = new String(java.util.Base64.getDecoder().decode(authBase64));
		var credenciais = decodedAuth.split(":");

		var usuario = usuarioRepository.findOneByUsuario(credenciais[0]);
		if (usuario.isEmpty()) {
			response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Usuário não encontrado");
			return;
		}

		var verificacaoSenha = BCrypt.verifyer().verify(credenciais[1].toCharArray(), usuario.get().getSenha());
		if (verificacaoSenha.verified) {
			request.setAttribute("usuarioId", usuario.get().getId());
			filterChain.doFilter(request, response);
		} else {
			response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Senha incorreta");
		}
	}
}
