package com.example.problemsolutionapp.service;

import com.example.problemsolutionapp.model.Problem;
import com.example.problemsolutionapp.repository.ProblemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProblemService {
    
    @Autowired
    private ProblemRepository problemRepository;
    
    public List<Problem> getAllProblems() {
        return problemRepository.findAll();
    }
    
    public Optional<Problem> getProblemById(Long id) {
        return problemRepository.findById(id);
    }
    
    public Problem saveProblem(Problem problem) {
        return problemRepository.save(problem);
    }
    
    public void deleteProblem(Long id) {
        problemRepository.deleteById(id);
    }
    
    public List<Problem> searchProblems(String keyword) {
        return problemRepository.findByKeyword(keyword);
    }
    
    // Add method to get problems by company
    public List<Problem> getProblemsByCompany(String company) {
        return problemRepository.findByCompany(company);
    }
    
    // Add method to search problems by keyword and company
    public List<Problem> searchProblemsByKeywordAndCompany(String keyword, String company) {
        return problemRepository.findByKeywordAndCompany(keyword, company);
    }
}