package br.com.fiap.personajaos.repository;

import br.com.fiap.personajaos.model.Personagem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonagemRepository extends JpaRepository<Personagem, Long> {
}
