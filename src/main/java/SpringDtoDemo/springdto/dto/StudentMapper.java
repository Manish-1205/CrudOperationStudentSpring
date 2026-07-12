package SpringDtoDemo.springdto.dto;

import SpringDtoDemo.springdto.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public static Student toEntity(StudentRequestDto studentRequestDto){
        Student studentRes = new Student();
        studentRes.setName(studentRequestDto.getName());
        studentRes.setScore(studentRequestDto.getScore());
        studentRes.setRollNo(studentRequestDto.getRollNo());
        studentRes.setEmail(studentRes.getEmail());
        return studentRes;
    }

    public static StudentResponseDto toResponseDto(Student studentReq){
        StudentResponseDto studentResponseDto = new StudentResponseDto();

        studentResponseDto.setId(studentReq.getId());
        studentResponseDto.setName(studentReq.getName());
        studentResponseDto.setRollNo(studentReq.getRollNo());
        studentResponseDto.setScore(studentReq.getScore());
        studentResponseDto.setEmail(studentResponseDto.getEmail());

        return studentResponseDto;
    }


}
