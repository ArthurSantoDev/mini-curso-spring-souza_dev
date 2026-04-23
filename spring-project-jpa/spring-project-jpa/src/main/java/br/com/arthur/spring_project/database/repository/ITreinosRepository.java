package br.com.arthur.spring_project.database.repository;

import br.com.arthur.spring_project.database.model.ExerciciosEntity;
import br.com.arthur.spring_project.database.model.TreinoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ITreinosRepository extends JpaRepository<TreinoEntity, Integer> {



}
