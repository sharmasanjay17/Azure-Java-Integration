package com.example.portfolio;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class LoanPortfolioApplicationTest {
  @Autowired
  MockMvc mvc;

  @Test
  void dashboardReturnsSeededPortfolio() throws Exception {
    mvc.perform(get("/api/dashboard/summary"))
        .andExpect(status().isOk()).andExpect(jsonPath("$.loanCount").value(12))
        .andExpect(jsonPath("$.activeLoans").value(8));
  }

  @Test
  void uiIsServedBySpringBoot() throws Exception {
    mvc.perform(get("/")).andExpect(status().isOk());
  }
}
