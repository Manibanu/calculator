package org.example1.calculator.repo;


import org.example1.calculator.entity.AddEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CalcRepo extends JpaRepository<AddEntity, Integer> {


}
