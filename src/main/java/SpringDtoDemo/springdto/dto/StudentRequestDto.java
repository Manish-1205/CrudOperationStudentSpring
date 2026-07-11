package SpringDtoDemo.springdto.dto;

import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Component;

@Component
public class StudentRequestDto {
    @NotNull
    private String name ;
    @NotNull
    private String rollNo ;
    private float score;

    public StudentRequestDto(){}

    public StudentRequestDto(String name, String rollNo, float score) {
        this.name = name;
        this.rollNo = rollNo;
        this.score = score;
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
}
