package com.example.problemsolutionapp.service;

import com.example.problemsolutionapp.model.Problem;
import com.example.problemsolutionapp.model.Solution;
import com.example.problemsolutionapp.repository.SolutionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SolutionService {
    
    @Autowired
    private SolutionRepository solutionRepository;
    
    @Autowired
    private ProblemService problemService;
    
    public List<Solution> getAllSolutions() {
        return solutionRepository.findAll();
    }
    
    public Optional<Solution> getSolutionById(Long id) {
        return solutionRepository.findById(id);
    }
    
    public List<Solution> getSolutionsByProblemId(Long problemId) {
        return solutionRepository.findByProblemId(problemId);
    }
    
    public Solution saveSolution(Solution solution) {
        return solutionRepository.save(solution);
    }
    
    public void deleteSolution(Long id) {
        solutionRepository.deleteById(id);
    }
    
    public Solution addSolution(Long problemId, Solution solution) {
        Optional<Problem> problemOptional = problemService.getProblemById(problemId);
        if (problemOptional.isPresent()) {
            Problem problem = problemOptional.get();
            solution.setProblem(problem);
            return solutionRepository.save(solution);
        }
        return null;
    }
}