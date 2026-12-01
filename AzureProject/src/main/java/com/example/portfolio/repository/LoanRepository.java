package com.example.portfolio.repository;
import com.example.portfolio.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
public interface LoanRepository extends JpaRepository<Loan,Long>{}
