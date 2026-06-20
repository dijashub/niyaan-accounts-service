package com.niyaan.accounts;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class AccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getAllAccounts_returnsOkWithAccounts() throws Exception {
        mockMvc.perform(get("/api/v1/accounts").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data.length()").value(5))
                .andExpect(jsonPath("$.data[0].name").value("Alice Johnson"))
                .andExpect(jsonPath("$.data[0].company").value("Acme Ltd"))
                .andExpect(jsonPath("$.data[0].address.city").value("London"))
                .andExpect(jsonPath("$.data[0].address.postcode").value("EC1A 1BB"))
                .andExpect(jsonPath("$.data[0].address.country").value("United Kingdom"));
    }

    @Test
    void getAccountById_returnsCorrectAccount() throws Exception {
        mockMvc.perform(get("/api/v1/accounts/2").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200))
                .andExpect(jsonPath("$.data.name").value("Bob Smith"))
                .andExpect(jsonPath("$.data.company").value("TechCorp Inc"))
                .andExpect(jsonPath("$.data.address.city").value("Manchester"));
    }

    @Test
    void getAccountById_returnsNotFoundForUnknownId() throws Exception {
        mockMvc.perform(get("/api/v1/accounts/999").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value("Account not found with id: 999"));
    }
}
