package SpringDtoDemo.springdto.service;


import SpringDtoDemo.springdto.dto.StudentMapper;
import SpringDtoDemo.springdto.dto.StudentRequestDto;
import SpringDtoDemo.springdto.dto.StudentResponseDto;
import SpringDtoDemo.springdto.entity.Student;
import SpringDtoDemo.springdto.repository.StudentRepository;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;
import SpringDtoDemo.springdto.exception.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    public StudentResponseDto createStudent(StudentRequestDto studentRequestDto) {
        Student studentDto = StudentMapper.toEntity(studentRequestDto);
        Student studentRes = (Student) studentRepository.save(studentDto);

        return StudentMapper.toResponseDto(studentDto);
    }

    public Optional<StudentResponseDto> getStudent(Long id) throws ResourceNotFoundException {
        Student studentRes = studentRepository.findById(id).orElseThrow(()
                -> new ResourceNotFoundException("Student with id "+ id + " not exists"));

        return Optional.of(StudentMapper.toResponseDto(studentRes));

    }

    public List<StudentResponseDto> getAllStudent() {
        List<Student> studentList = studentRepository.findAll();
        List<StudentResponseDto> studentResList = new ArrayList<>();
        for(Student s:studentList){
            studentResList.add(StudentMapper.toResponseDto(s));
        }
        return studentResList;
    }

    public String deleteStudent(Long id) {
        boolean exists = studentRepository.existsById(id);
        if(!exists)return "";
        studentRepository.deleteById(id);
        return "Deleted Successfully";
    }

    public StudentResponseDto updateStudent(Long id, Student studentReq) {
        boolean exists = studentRepository.existsById(id);
        if(!exists)return null;

        Student newStudent = new Student(id ,studentReq.getName(),
                studentReq.getRollNo(),studentReq.getScore(),studentReq.getEmail());

        studentRepository.save(newStudent);

        return StudentMapper.toResponseDto(newStudent);
    }
}
