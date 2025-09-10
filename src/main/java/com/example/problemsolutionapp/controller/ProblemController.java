package com.example.problemsolutionapp.controller;

import com.example.problemsolutionapp.model.Problem;
import com.example.problemsolutionapp.service.ProblemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/problems")
@CrossOrigin(origins = "http://localhost:3000")
public class ProblemController {
    
    @Autowired
    private ProblemService problemService;
    
    @GetMapping
    public ResponseEntity<List<Problem>> getAllProblems() {
        return new ResponseEntity<>(problemService.getAllProblems(), HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Problem> getProblemById(@PathVariable Long id) {
        return problemService.getProblemById(id)
                .map(problem -> new ResponseEntity<>(problem, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @PostMapping
    public ResponseEntity<Problem> createProblem(@RequestBody Problem problem) {
        return new ResponseEntity<>(problemService.saveProblem(problem), HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Problem> updateProblem(@PathVariable Long id, @RequestBody Problem problem) {
        return problemService.getProblemById(id)
                .map(existingProblem -> {
                    problem.setId(id);
                    return new ResponseEntity<>(problemService.saveProblem(problem), HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteProblem(@PathVariable Long id) {
        problemService.deleteProblem(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Problem>> searchProblems(@RequestParam String keyword) {
        return new ResponseEntity<>(problemService.searchProblems(keyword), HttpStatus.OK);
    }
    
    // Add endpoint to get problems by company
    @GetMapping("/company/{company}")
    public ResponseEntity<List<Problem>> getProblemsByCompany(@PathVariable String company) {
        return new ResponseEntity<>(problemService.getProblemsByCompany(company), HttpStatus.OK);
    }
    
    // Add endpoint to search problems by keyword and company
    @GetMapping("/search/company")
    public ResponseEntity<List<Problem>> searchProblemsByKeywordAndCompany(
            @RequestParam String keyword, 
            @RequestParam String company) {
        return new ResponseEntity<>(problemService.searchProblemsByKeywordAndCompany(keyword, company), HttpStatus.OK);
    }
}