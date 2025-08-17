package com.Backend.Backend.Service;

import com.Backend.Backend.Dto.*;
import com.Backend.Backend.Exception.CommonException;
import com.Backend.Backend.Model.EmpModel;
import com.Backend.Backend.Repo.EmpRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.*;

@Service
@Slf4j
public class EmpService {

    @Autowired
    private EmpRepo empRepo;

    private final String uploadDir = "uploads/images/";

    public ResponseEntity<ResponseDto> createEmployee(EmpDto empDto, MultipartFile profileImage) throws CommonException {
        try {
            String imagePath = null;
            if (profileImage != null && !profileImage.isEmpty()) {
                imagePath = saveFile(profileImage);
            }

            EmpModel emp = EmpModel.builder()
                    .employeeId(empDto.getEmployeeId())
                    .name(empDto.getName())
                    .mobile(empDto.getMobile())
                    .email(empDto.getEmail())
                    .nid(empDto.getNid())
                    .dateOfBirth(empDto.getDateOfBirth())
                    .presentAddress(empDto.getPresentAddress())
                    .permanentAddress(empDto.getPermanentAddress())
                    .gender(empDto.getGender())
                    .skills(empDto.getSkills())
                    .highestEducation(empDto.getHighestEducation())
                    .profileImagePath(imagePath)
                    .build();

            EmpModel saved = empRepo.save(emp);

            return new ResponseEntity<>(
                    new ResponseDto<>(ResponseStatus.OK, ResponseMessage.SUCCESSFULLY_SUBMITTED, saved),
                    HttpStatus.CREATED
            );
        } catch (Exception ex) {
            log.error("Error creating employee", ex);
            throw new CommonException(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage());
        }
    }

    public ResponseEntity<ResponseDto> getList(ListDto params, Long userId) throws CommonException {
        try {
            Pageable pageRequest = PageRequest.of(params.getPageNumber(), params.getPageSize());
            Page<FilterDto> list = empRepo.findEmployeesByFilter(
                    params.getName(),
                    params.getMobile(),
                    params.getEmail(),
                    pageRequest
            );

            return new ResponseEntity<>(
                    new ResponseDto<>(
                            ResponseStatus.OK,
                            ResponseMessage.DATA_AVAILABLE,
                            new PagedResDto<>(list.getContent(), params.getPageNumber(), params.getPageSize(), list.getTotalElements())
                    ),
                    HttpStatus.OK
            );
        } catch (Exception ex) {
            log.error("Error fetching employee list", ex);
            throw new CommonException(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage());
        }
    }

    public ResponseEntity<ResponseDto> updateEmployee(Long id, EmpUpdateDto empUpdateDto, MultipartFile profileImage) throws CommonException {
        try {
            EmpModel existing = empRepo.findById(id)
                    .orElseThrow(() -> new CommonException(HttpStatus.NOT_FOUND, "Employee not found with ID: " + id));

            existing.setEmployeeId(empUpdateDto.getEmployeeId());
            existing.setName(empUpdateDto.getName());
            existing.setMobile(empUpdateDto.getMobile());
            existing.setEmail(empUpdateDto.getEmail());
            existing.setNid(empUpdateDto.getNid());
            existing.setDateOfBirth(empUpdateDto.getDateOfBirth());
            existing.setPresentAddress(empUpdateDto.getPresentAddress());
            existing.setPermanentAddress(empUpdateDto.getPermanentAddress());
            existing.setGender(empUpdateDto.getGender());
            existing.setSkills(empUpdateDto.getSkills());
            existing.setHighestEducation(empUpdateDto.getHighestEducation());

            if (profileImage != null && !profileImage.isEmpty()) {
                String imagePath = saveFile(profileImage);
                existing.setProfileImagePath(imagePath);
            }

            EmpModel updated = empRepo.save(existing);

            return new ResponseEntity<>(
                    new ResponseDto<>(ResponseStatus.OK, ResponseMessage.SUCCESSFULLY_UPDATED, updated),
                    HttpStatus.OK
            );
        } catch (Exception ex) {
            log.error("Error updating employee", ex);
            throw new CommonException(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage());
        }
    }

    private String saveFile(MultipartFile file) throws IOException {
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String fileName = StringUtils.cleanPath(file.getOriginalFilename());
        try (InputStream inputStream = file.getInputStream()) {
            Path filePath = uploadPath.resolve(fileName);
            Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
            return fileName;
        } catch (IOException e) {
            throw new IOException("Could not save image file: " + fileName, e);
        }
    }

    public ResponseEntity<ResponseDto> getEmployeeById(Long id) throws CommonException {
        try {
            EmpModel emp = empRepo.findById(id)
                    .orElseThrow(() -> new CommonException(HttpStatus.NOT_FOUND, "Employee not found with ID: " + id));

            return new ResponseEntity<>(
                    new ResponseDto<>(ResponseStatus.OK, ResponseMessage.DATA_AVAILABLE, emp),
                    HttpStatus.OK
            );
        } catch (Exception ex) {
            log.error("Error fetching employee by ID", ex);
            throw new CommonException(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage());
        }
    }

    public ResponseEntity<ResponseDto> deleteEmployee(Long id) throws CommonException {
        try {
            EmpModel emp = empRepo.findById(id)
                    .orElseThrow(() -> new CommonException(HttpStatus.NOT_FOUND, "Employee not found with ID: " + id));

            empRepo.delete(emp);

            return new ResponseEntity<>(
                    new ResponseDto<>(ResponseStatus.OK, ResponseMessage.SUCCESSFULLY_DELETED,
                            "Employee with ID " + id + " deleted successfully."),
                    HttpStatus.OK
            );
        } catch (Exception ex) {
            log.error("Error deleting employee", ex);
            throw new CommonException(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage());
        }
    }

}
