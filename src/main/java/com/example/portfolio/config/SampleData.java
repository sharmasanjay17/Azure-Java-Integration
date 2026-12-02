package com.example.portfolio.config;
import com.example.portfolio.model.Loan;
import com.example.portfolio.repository.LoanRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;
import java.time.LocalDate;
@Configuration
public class SampleData {
 @Bean CommandLineRunner seedLoans(LoanRepository repo){return args->{
  if(repo.count()==0){
   repo.save(new Loan("Northwind Manufacturing","Term Loan",new BigDecimal("2500000"),new BigDecimal("7.2500"),"ACTIVE",LocalDate.now().plusYears(3)));
   repo.save(new Loan("Blue Yonder Logistics","Revolver",new BigDecimal("1250000"),new BigDecimal("8.1000"),"ACTIVE",LocalDate.now().plusYears(2)));
   repo.save(new Loan("Contoso Retail Group","Term Loan",new BigDecimal("3750000"),new BigDecimal("6.9500"),"DELINQUENT",LocalDate.now().plusYears(4)));
   repo.save(new Loan("Fabrikam Energy","Equipment Finance",new BigDecimal("850000"),new BigDecimal("7.8000"),"PAID_OFF",LocalDate.now().minusMonths(2)));
   repo.save(new Loan("Adventure Works","Term Loan",new BigDecimal("1650000"),new BigDecimal("7.4500"),"ACTIVE",LocalDate.now().plusYears(5)));
  }
 };}
}
