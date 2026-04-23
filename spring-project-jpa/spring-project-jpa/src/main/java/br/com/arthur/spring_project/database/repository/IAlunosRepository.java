package br.com.arthur.spring_project.database.repository;

import br.com.arthur.spring_project.database.model.AlunosEntity;
import br.com.arthur.spring_project.database.model.TreinoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAlunosRepository extends JpaRepository<AlunosEntity, Integer> {



}
