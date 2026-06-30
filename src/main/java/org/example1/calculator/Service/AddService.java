package org.example1.calculator.Service;

import org.example1.calculator.entity.AddEntity;
import org.example1.calculator.repo.CalcRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class AddService {

    @Autowired
    private CalcRepo repo;



    public AddEntity add(AddEntity en){
        en.setResult(en.getNum1()+en.getNum2());
        return repo.save(en);

    }

    public List<AddEntity> getAll(){
        return repo.findAll();
    }
}
