package in.strike.SpringBootCurdDemo.dto;

import jakarta.validation.constraints.*;

public class StudentCreateRequestDto {
    @NotBlank(message = "name cannot be null/empty or blank")
    @Size(min = 2, max = 50, message = "size must be between 2 and 50 characters")
    private String name;

    @NotNull(message= "Email cannot be null/empty")
    @Email(message = "Email must be a valid email address")
    private String email;

    @Positive
    @NotNull(message = "age is required")
    @Min(value = 18, message = "age must be >= 18")
    private Integer age;

    @NotBlank(message = "Roll number cannot be null/empty or blank")
    @Positive
    private Integer rollNo;

    @NotBlank(message = "Subject cannot be null/empty or blank")
    private String subject;

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
