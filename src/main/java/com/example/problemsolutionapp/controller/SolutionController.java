package com.example.problemsolutionapp.controller;

import com.example.problemsolutionapp.model.Solution;
import com.example.problemsolutionapp.service.SolutionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/solutions")
@CrossOrigin(origins = "http://localhost:3000")
public class SolutionController {

    @Autowired
    private SolutionService solutionService;
    
    @PostMapping("/problem/{problemId}")
    public ResponseEntity<Solution> addSolution(@PathVariable Long problemId, @RequestBody Solution solution) {
        Solution newSolution = solutionService.addSolution(problemId, solution);
        if (newSolution != null) {
            return ResponseEntity.ok(newSolution);
        }
        return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSolution(@PathVariable Long id) {
        solutionService.deleteSolution(id);
        return ResponseEntity.ok().build();
    }
}