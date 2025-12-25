package com.training;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ComputerEngineerService {

    private final ComputerEngineerRepository computerEngineerRepository;

    public ComputerEngineerService(ComputerEngineerRepository computerEngineerRepository) {
        this.computerEngineerRepository = computerEngineerRepository;
    }

    public List<ComputerEngineer> getAllComputerEngineers(){
        return computerEngineerRepository.findAll();
    }

    public void insertComputerEngineer(ComputerEngineer computerEngineer) {
        computerEngineerRepository.save(computerEngineer);
    }

    public ComputerEngineer getComputerEngineerById(Integer id) {
        return computerEngineerRepository.findById(id).orElseThrow(() -> new IllegalStateException(id + " not found"));
    }
}