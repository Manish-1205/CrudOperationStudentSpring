package SpringDtoDemo.springdto.dto;

import org.springframework.stereotype.Component;

@Component
public class StudentResponseDto {

    private Long id;
    private String name ;
    private String rollNo ;
    private float score;

    public StudentResponseDto(){}

    public StudentResponseDto(Long id, String name, String rollNo, float score) {
        this.id = id;
        this.name = name;
        this.rollNo = rollNo;
        this.score = score;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
