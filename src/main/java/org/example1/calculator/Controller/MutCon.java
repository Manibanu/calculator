package org.example1.calculator.Controller;

//import org.springframework.web.bind.annotation.RequestBody;
import org.example1.calculator.entity.AddEntity;
import org.example1.calculator.repo.CalcRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MutCon {
    @Autowired
    private CalcRepo repo;

    @PostMapping("mut")
    public AddEntity mut(@RequestBody AddEntity en) {
        en.setOp("MUT");
        en.setResult(en.getNum1()*en.getNum2());
        return repo.save(en);
    }

}
