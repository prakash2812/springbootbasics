package in.strike.SpringBootCurdDemo.controller;

import in.strike.SpringBootCurdDemo.dto.*;
import in.strike.SpringBootCurdDemo.entity.Student;
import in.strike.SpringBootCurdDemo.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/app/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<StudentCreateResponseDto> createStudent(@Valid @RequestBody StudentCreateRequestDto studentCreateRequestDto){
        StudentCreateResponseDto createStudent = studentService.createStudent(studentCreateRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createStudent);
    }

    @GetMapping
    public ResponseEntity<List<StudentGetResponseDto>> readStudents(){
        List<StudentGetResponseDto> readStudents = studentService.readStudents();
        return ResponseEntity.ok(readStudents);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentGetResponseDto> readStudentById(@PathVariable Long id){
        StudentGetResponseDto readStudent = studentService.readStudent(id);
        return ResponseEntity.status(HttpStatus.OK).body(readStudent);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentUpdateResponseDto> updateStudent(@PathVariable Long id, @Valid @RequestBody StudentUpdateRequestDto studentUpdateRequestDto){
        StudentUpdateResponseDto updateResp = studentService.updateStudent(id, studentUpdateRequestDto);
        return ResponseEntity.status(HttpStatus.OK).body(updateResp);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PatchMapping("/soft-delete")
    public ResponseEntity<String> softDeleteStudent(@RequestParam Long id){
        studentService.softDeleteStudent(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
