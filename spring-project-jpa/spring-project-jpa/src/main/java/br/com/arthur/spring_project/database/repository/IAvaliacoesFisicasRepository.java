package br.com.arthur.spring_project.database.repository;

import br.com.arthur.spring_project.database.model.AvaliacoesFisicasEntity;
import br.com.arthur.spring_project.database.model.TreinoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAvaliacoesFisicasRepository extends JpaRepository<AvaliacoesFisicasEntity, Integer> {



}
