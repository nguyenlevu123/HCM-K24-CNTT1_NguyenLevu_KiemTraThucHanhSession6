package com.re.practiceexam.service;

import com.re.practiceexam.dto.request.StudentPatchRequest;
import com.re.practiceexam.dto.request.StudentRequest;
import com.re.practiceexam.dto.response.StudentDto;

import java.util.List;
import java.util.Optional;

public interface StudentService {

    List<StudentDto> findAll();

    Optional<StudentDto> findById(Long id);

    StudentDto create(StudentRequest request);

    Optional<StudentDto> update(Long id, StudentRequest request);

    Optional<StudentDto> patch(Long id, StudentPatchRequest request);

    boolean delete(Long id);
}
