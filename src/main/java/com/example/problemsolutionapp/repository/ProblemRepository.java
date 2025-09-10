package com.example.problemsolutionapp.repository;

import com.example.problemsolutionapp.model.Problem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProblemRepository extends JpaRepository<Problem, Long> {
    
    @Query("SELECT p FROM Problem p WHERE p.title LIKE %:keyword% OR p.description LIKE %:keyword% OR p.tags LIKE %:keyword%")
    List<Problem> findByKeyword(@Param("keyword") String keyword);
    
    // Add method to find problems by company
    List<Problem> findByCompany(String company);
    
    // Add method to find problems by company and keyword
    @Query("SELECT p FROM Problem p WHERE (p.title LIKE %:keyword% OR p.description LIKE %:keyword% OR p.tags LIKE %:keyword%) AND p.company = :company")
    List<Problem> findByKeywordAndCompany(@Param("keyword") String keyword, @Param("company") String company);
}