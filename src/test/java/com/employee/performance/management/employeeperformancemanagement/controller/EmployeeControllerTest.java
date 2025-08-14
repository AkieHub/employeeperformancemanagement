package com.employee.performance.management.employeeperformancemanagement.controller;


import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.employee.performance.management.employeeperformancemanagement.dto.EmployeeDetailsDto;
import com.employee.performance.management.employeeperformancemanagement.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;


@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetEmployees() throws Exception {
        // Given
        EmployeeDetailsDto dto = new EmployeeDetailsDto();
        dto.setId(1L);
        dto.setName("John Doe");
        dto.setEmail("john@example.com");

        Mockito.when(employeeService.getEmployeesBasedOnFilterData(
                        any(), any(), anyList(), anyList()))
                .thenReturn(List.of(dto));

        // When / Then
        mockMvc.perform(get("/employees")
                        .param("score", "5")
                        .param("reviewDate", LocalDate.of(2025, 1, 1).toString())
                        .param("departments", "IT", "HR")
                        .param("projects", "Project A", "Project B")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(List.of(dto))));
    }

    @Test
    void testGetEmployeeDetails() throws Exception {
        // Given
        EmployeeDetailsDto dto = new EmployeeDetailsDto();
        dto.setId(1L);
        dto.setName("John Doe");
        dto.setEmail("john@example.com");

        Mockito.when(employeeService.getEmployeeDetailsById(1L))
                .thenReturn(dto);

        // When / Then
        mockMvc.perform(get("/employees/1")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(dto)));
    }
}