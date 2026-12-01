package com.example.portfolio.api;
import com.example.portfolio.model.Loan;
import com.example.portfolio.repository.LoanRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@RestController @RequestMapping("/api")
public class LoanController {
 private final LoanRepository loans;
 public LoanController(LoanRepository loans){this.loans=loans;}

 @GetMapping("/loans") public List<Loan> list(){return loans.findAll();}
 @GetMapping("/dashboard/summary") public Map<String,Object> summary(){
  List<Loan> all=loans.findAll();
  BigDecimal total=all.stream().map(Loan::getPrincipal).reduce(BigDecimal.ZERO,BigDecimal::add);
  long active=all.stream().filter(l->"ACTIVE".equals(l.getStatus())).count();
  long delinquent=all.stream().filter(l->"DELINQUENT".equals(l.getStatus())).count();
  return Map.of("loanCount",all.size(),"totalPrincipal",total,"activeLoans",active,"delinquentLoans",delinquent);
 }
 @PostMapping("/loans") @ResponseStatus(HttpStatus.CREATED)
 public Loan create(@Valid @RequestBody CreateLoanRequest r){
  return loans.save(new Loan(r.borrower(),r.product(),r.principal(),r.interestRate(),r.status(),r.maturityDate()));
 }
 public record CreateLoanRequest(
  @NotBlank @Size(max=120) String borrower,
  @NotBlank @Size(max=60) String product,
  @NotNull @DecimalMin("1000.00") @DecimalMax("100000000.00") BigDecimal principal,
  @NotNull @DecimalMin("0.0001") @DecimalMax("50.0000") BigDecimal interestRate,
  @NotBlank @Pattern(regexp="ACTIVE|DELINQUENT|PAID_OFF") String status,
  @NotNull java.time.LocalDate maturityDate
 ){}
}
