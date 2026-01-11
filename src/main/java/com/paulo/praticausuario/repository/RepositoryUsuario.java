package com.paulo.praticausuario.repository;

import com.paulo.praticausuario.model.EntityUsuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoryUsuario extends JpaRepository<EntityUsuario, Long> {
}
