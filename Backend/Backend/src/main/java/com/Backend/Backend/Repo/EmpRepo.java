package com.Backend.Backend.Repo;


import com.Backend.Backend.Dto.FilterDto;
import com.Backend.Backend.Model.EmpModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;


@Repository
public interface EmpRepo extends JpaRepository<EmpModel, Long> {

    @Query("SELECT new com.Backend.Backend.Dto.FilterDto(e.id, e.name, e.mobile, e.email) " +
            "FROM EmpModel e " +
            "WHERE (:name IS NULL OR LOWER(e.name) LIKE LOWER(CONCAT('%', :name, '%'))) " +
            "AND (:mobile IS NULL OR e.mobile = :mobile) " +
            "AND (:email IS NULL OR LOWER(e.email) LIKE LOWER(CONCAT('%', :email, '%')))" +
            "order by e.id desc")
    Page<FilterDto> findEmployeesByFilter(
            @Param("name") String name,
            @Param("mobile") String mobile,
            @Param("email") String email,
            Pageable pageable);
}

