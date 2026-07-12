package SpringDtoDemo.springdto.controller;


import SpringDtoDemo.springdto.dto.StudentRequestDto;
import SpringDtoDemo.springdto.dto.StudentResponseDto;
import SpringDtoDemo.springdto.entity.Student;
import SpringDtoDemo.springdto.exception.ResourceNotFoundException;
import SpringDtoDemo.springdto.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<StudentResponseDto> createStudent(@RequestBody StudentRequestDto studentReq){
        StudentResponseDto studentRes = studentService.createStudent(studentReq);
        return ResponseEntity.ok(studentRes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<StudentResponseDto>> getStudent(@PathVariable Long id) throws ResourceNotFoundException {
        Optional<StudentResponseDto> studentRes = studentService.getStudent(id);
        if(studentRes==null)return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(studentRes);
    }

    @GetMapping
    public ResponseEntity<List<StudentResponseDto>> getAllStudents(){
        List<StudentResponseDto> studentList = studentService.getAllStudent();
        return ResponseEntity.ok(studentList);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        String res = studentService.deleteStudent(id);
        if(res.isEmpty())return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(res);
    }

    @PutMapping("/updateStudent/{id}")
    public ResponseEntity<StudentResponseDto> updateStudent(@PathVariable Long id,@RequestBody Student studentReq){
        StudentResponseDto studentRes = studentService.updateStudent(id,studentReq);
        return ResponseEntity.ok(studentRes);
    }

}
