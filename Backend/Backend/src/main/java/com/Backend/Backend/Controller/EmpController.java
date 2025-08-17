package com.Backend.Backend.Controller;

import com.Backend.Backend.Dto.*;
import com.Backend.Backend.Exception.CommonException;
import com.Backend.Backend.Model.EmpModel;
import com.Backend.Backend.Service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/employees")
@Slf4j
public class EmpController {

    @Autowired
    private EmpService empService;


    @PostMapping("/save")
    public ResponseEntity<ResponseDto> createEmployee(
            @RequestPart("employee") EmpDto empDto,
            @RequestPart("profileImage") MultipartFile profileImage
    ) throws CommonException {
        log.info("Creating employee: {}", empDto.getName());
        return empService.createEmployee(empDto, profileImage);
    }

    @PostMapping("/info/list")
    public ResponseEntity<ResponseDto> getEmployeeList(@RequestBody ListDto params,
                                                       @RequestParam(required = false) Long userId) throws CommonException {
        log.info("Fetching employee list with filters: name={}, mobile={}, email={}, page={}, size={}",
                params.getName(), params.getMobile(), params.getEmail(),
                params.getPageNumber(), params.getPageSize());

        return empService.getList(params, userId);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseDto> updateEmployee(
            @PathVariable Long id,
            @RequestPart("employee") EmpUpdateDto empUpdateDto,
            @RequestPart(value = "profileImage", required = false) MultipartFile profileImage
    ) throws CommonException {
        log.info("Updating employee with ID: {}", id);
        return empService.updateEmployee(id, empUpdateDto, profileImage);
    }


    @GetMapping("/get/edit/{id}")
    public ResponseEntity<ResponseDto> getEmployeeById(@PathVariable Long id) throws CommonException {
        log.info("Fetching employee with ID: {}", id);
        return empService.getEmployeeById(id);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseDto> deleteEmployee(@PathVariable Long id) throws CommonException {
        log.info("Deleting employee with ID: {}", id);
        return empService.deleteEmployee(id);
    }

}
