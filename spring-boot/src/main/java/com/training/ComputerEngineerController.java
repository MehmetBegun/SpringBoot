package com.training;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("api/v1/computer-engineers")
public class ComputerEngineerController {

    private final ComputerEngineerService computerEngineerService;

    public ComputerEngineerController(ComputerEngineerService computerEngineerService) {
        this.computerEngineerService = computerEngineerService;
    }

    @GetMapping
    public List<ComputerEngineer> getEngineers(){
        return computerEngineerService.getAllComputerEngineers();
    }

    @GetMapping("{id}")
    public ComputerEngineer getEngineersById(@PathVariable Integer id){
        return computerEngineerService.getComputerEngineerById(id);
    }

    @PostMapping
    public void addNewComputerEngineer(@RequestBody ComputerEngineer computerEngineer){
        computerEngineerService.insertComputerEngineer(computerEngineer);
    }
}
