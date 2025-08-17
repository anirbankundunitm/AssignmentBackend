package com.Backend.Backend.Controller;

import com.Backend.Backend.Dto.ResponseDto;
import com.Backend.Backend.Dto.ResponseStatus;
import com.Backend.Backend.Service.EmpService;
import com.Backend.Backend.Exception.CommonException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmpController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmpService empService;

    @Test
    void deleteEmployee_Success() throws Exception {
        Long id = 1L;

        // Use raw ResponseDto to match service method
        ResponseDto responseDto = new ResponseDto(ResponseStatus.OK, "Employee deleted successfully");
        ResponseEntity<ResponseDto> responseEntity = ResponseEntity.ok(responseDto);

        when(empService.deleteEmployee(id)).thenReturn(responseEntity);

        mockMvc.perform(delete("/api/employees/delete/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("OK"))
                .andExpect(jsonPath("$.message").value("Employee deleted successfully"));

        verify(empService, times(1)).deleteEmployee(id);
    }

}
