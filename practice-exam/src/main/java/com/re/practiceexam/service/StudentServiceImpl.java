package com.re.practiceexam.service;

import com.re.practiceexam.dto.request.StudentPatchRequest;
import com.re.practiceexam.dto.request.StudentRequest;
import com.re.practiceexam.dto.response.StudentDto;
import com.re.practiceexam.entity.Student;
import com.re.practiceexam.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<StudentDto> findAll() {
        return studentRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public Optional<StudentDto> findById(Long id) {
        return studentRepository.findById(id).map(this::toDto);
    }

    @Override
    public StudentDto create(StudentRequest request) {
        Student student = new Student();
        student.setFullName(request.getFullName());
        student.setEmail(request.getEmail());
        student.setGpa(request.getGpa());
        return toDto(studentRepository.save(student));
    }

    @Override
    public Optional<StudentDto> update(Long id, StudentRequest request) {
        return studentRepository.findById(id)
                .map(student -> {
                    student.setFullName(request.getFullName());
                    student.setEmail(request.getEmail());
                    student.setGpa(request.getGpa());
                    return toDto(studentRepository.save(student));
                });
    }

    @Override
    public Optional<StudentDto> patch(Long id, StudentPatchRequest request) {
        return studentRepository.findById(id)
                .map(student -> {
                    if (request.getFullName() != null) {
                        student.setFullName(request.getFullName());
                    }
                    if (request.getEmail() != null) {
                        student.setEmail(request.getEmail());
                    }
                    if (request.getGpa() != null) {
                        student.setGpa(request.getGpa());
                    }
                    return toDto(studentRepository.save(student));
                });
    }

    @Override
    public boolean delete(Long id) {
        if (!studentRepository.existsById(id)) {
            return false;
        }

        studentRepository.deleteById(id);
        return true;
    }

    private StudentDto toDto(Student student) {
        return new StudentDto(
                student.getId(),
                student.getFullName(),
                student.getEmail(),
                student.getGpa()
        );
    }
}
