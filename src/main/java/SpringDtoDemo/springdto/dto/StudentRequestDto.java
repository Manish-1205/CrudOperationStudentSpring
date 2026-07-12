package SpringDtoDemo.springdto.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Component;

@Component
public class StudentRequestDto {
    @NotNull
    private String name ;
    @NotNull
    private String rollNo ;
    private float score;
    @Email(message = "Email should be valid")
    private String email;

    public StudentRequestDto(){}

    public StudentRequestDto(String name, String rollNo, float score,String email) {
        this.name = name;
        this.rollNo = rollNo;
        this.score = score;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public float getScore() {
        return score;
    }

    public void setScore(float score) {
        this.score = score;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
