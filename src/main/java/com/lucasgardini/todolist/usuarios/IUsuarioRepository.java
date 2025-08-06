package com.lucasgardini.todolist.usuarios;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;


public interface IUsuarioRepository extends JpaRepository<UsuarioModel, UUID> {
	List<UsuarioModel> findByUsuario(String usuario);
	Optional<UsuarioModel> findOneByUsuario(String usuario);
	boolean existsByUsuario(String usuario);
}