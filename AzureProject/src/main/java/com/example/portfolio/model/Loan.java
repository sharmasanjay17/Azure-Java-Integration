package com.example.portfolio.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity @Table(name="portfolio_loans")
public class Loan {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String borrower;
 @Column(nullable=false) private String product;
 @Column(nullable=false, precision=14, scale=2) private BigDecimal principal;
 @Column(nullable=false, precision=8, scale=4) private BigDecimal interestRate;
 @Column(nullable=false) private String status;
 @Column(nullable=false) private LocalDate maturityDate;
 protected Loan(){}
 public Loan(String borrower,String product,BigDecimal principal,BigDecimal interestRate,String status,LocalDate maturityDate){
  this.borrower=borrower;this.product=product;this.principal=principal;this.interestRate=interestRate;this.status=status;this.maturityDate=maturityDate;
 }
 public Long getId(){return id;} public String getBorrower(){return borrower;} public String getProduct(){return product;}
 public BigDecimal getPrincipal(){return principal;} public BigDecimal getInterestRate(){return interestRate;}
 public String getStatus(){return status;} public LocalDate getMaturityDate(){return maturityDate;}
}
