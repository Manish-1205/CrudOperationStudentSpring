package SpringDtoDemo.springdto.service;


import SpringDtoDemo.springdto.dto.StudentMapper;
import SpringDtoDemo.springdto.dto.StudentRequestDto;
import SpringDtoDemo.springdto.dto.StudentResponseDto;
import SpringDtoDemo.springdto.entity.Student;
import SpringDtoDemo.springdto.repository.StudentRepository;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    public StudentResponseDto createStudent(StudentRequestDto studentRequestDto) {
        Student studentDto = StudentMapper.toEntity(studentRequestDto);
        Student studentRes = (Student) studentRepository.save(studentDto);

        return StudentMapper.toResponseDto(studentDto);
    }

    public Optional<StudentResponseDto> getStudent(Long id) {
        return studentRepository.findById(id)
                .map(StudentMapper::toResponseDto);
    }

    public List<Student> getAllStudent() {
        List<Student> studentList = studentRepository.findAll();
        return studentList;
    }

    public String deleteStudent(Long id) {
        boolean exists = studentRepository.existsById(id);
        if(!exists)return "";
        studentRepository.delete(id);
        return "Deleted Successfully";
    }

    public Student updateStudent(Long id, Student studentReq) {
        boolean exists = studentRepository.existsById(id);
        if(!exists)return null;

        Student newStudent = new Student(studentReq.getId(),studentReq.getName(),
                studentReq.getRollNo(),studentReq.getScore());

        return (Student) studentRepository.save(newStudent);
    }
}
