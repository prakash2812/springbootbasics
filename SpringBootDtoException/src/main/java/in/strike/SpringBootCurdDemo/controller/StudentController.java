package in.strike.SpringBootCurdDemo.controller;

import in.strike.SpringBootCurdDemo.dto.*;
import in.strike.SpringBootCurdDemo.entity.Student;
import in.strike.SpringBootCurdDemo.service.StudentService;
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

    @PostMapping("/create")
    public ResponseEntity<StudentCreateResponseDto> createStudent(@RequestBody StudentCreateRequestDto studentCreateRequestDto){
        StudentCreateResponseDto createStudent = studentService.createStudent(studentCreateRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createStudent);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<StudentGetResponseDto>> readStudents(){
        List<StudentGetResponseDto> readStudents = studentService.readStudents();
        if(readStudents.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(readStudents);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<StudentGetResponseDto> readStudentById(@PathVariable Long id){
        StudentGetResponseDto readStudent = studentService.readStudent(id);
        if(readStudent == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(readStudent);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<StudentUpdateResponseDto> updateStudent(@PathVariable Long id, @RequestBody StudentUpdateRequestDto studentUpdateRequestDto){
        StudentUpdateResponseDto updateResp = studentService.updateStudent(id, studentUpdateRequestDto);
        if(updateResp == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(updateResp);
    }

    public void patchStudent(){

    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        // Implementation for deleting student
//        Student deleteStudent = studentService.deteleStudent(id);
//        if(deleteStudent == null){
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//        }
//        return ResponseEntity.status(HttpStatus.OK).body(deleteStudent);

        boolean isDeleted = studentService.deleteStudent(id);
        if (!isDeleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found with id: " + id);
        }
        return ResponseEntity.status(HttpStatus.OK).body("Student " + id + " deleted successfully");
    }

    @PatchMapping("/soft-delete")
    public ResponseEntity<String> softDeleteStudent(@RequestParam Long id){
        boolean isSoftDeleted = studentService.softDeleteStudent(id);
        if (!isSoftDeleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found with id: " + id);
        }
        return ResponseEntity.status(HttpStatus.OK).body("Student " + id + " soft deleted successfully");
    }
}
