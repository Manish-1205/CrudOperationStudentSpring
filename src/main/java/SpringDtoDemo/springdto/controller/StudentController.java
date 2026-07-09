package SpringDtoDemo.springdto.controller;


import SpringDtoDemo.springdto.entity.Student;
import SpringDtoDemo.springdto.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student studentReq){
        Student studentRes = studentService.createStudent(studentReq);
        return ResponseEntity.ok(studentRes);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Optional<Student>> getStudent(@PathVariable Long id){
        Optional<Student> studentRes = studentService.getStudent(id);
        if(studentRes==null)return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(studentRes);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudents(){
        List<Student> studentList = studentService.getAllStudent();
        return ResponseEntity.ok(studentList);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        String res = studentService.deleteStudent(id);
        if(res.isEmpty())return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(res);
    }

    @PutMapping("/updateStudent/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id,Student studentReq){
        Student studentRes = studentService.updateStudent(id,studentReq);
        return ResponseEntity.ok(studentRes);
    }

}
