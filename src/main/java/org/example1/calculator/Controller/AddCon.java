package org.example1.calculator.Controller;

import org.example1.calculator.Service.AddService;
import org.example1.calculator.entity.AddEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AddCon {

    @Autowired
    private AddService ser;

    @PostMapping("/add")
    public AddEntity add(@RequestBody AddEntity en) {
        return ser.add(en);
    }

    @GetMapping("/getAll")
    public List<AddEntity> getAll() {
        return ser.getAll();
    }
}