package in.strike.SpringBootCurdDemo.service;

import in.strike.SpringBootCurdDemo.dto.*;
import in.strike.SpringBootCurdDemo.entity.Student;
import in.strike.SpringBootCurdDemo.exception.DuplicateResourceException;
import in.strike.SpringBootCurdDemo.exception.ResourceNotFoundException;
import in.strike.SpringBootCurdDemo.repository.StudentRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService (StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }
    private Student convertToCreateEntity(StudentCreateRequestDto studentCreateRequestDto) {
        Student student = new Student();
        student.setName(studentCreateRequestDto.getName());
        student.setAge(studentCreateRequestDto.getAge());
        student.setEmail(studentCreateRequestDto.getEmail());
        student.setRollNo(studentCreateRequestDto.getRollNo());
        student.setSubject(studentCreateRequestDto.getSubject());
        student.setIsDeleted(false);
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        return student;
    }

    private Student convertToUpdateEntity(Student existingStudent , StudentUpdateRequestDto studentUpdateRequestDto) {
        existingStudent.setAge(studentUpdateRequestDto.getAge());
        existingStudent.setName(studentUpdateRequestDto.getName());
        existingStudent.setRollNo(studentUpdateRequestDto.getRollNo());
        existingStudent.setSubject(studentUpdateRequestDto.getSubject());
        existingStudent.setUpdatedAt(LocalDateTime.now());
        existingStudent.setIsDeleted(false);
        return existingStudent;
    }

    private StudentCreateResponseDto convertToCreateDto(Student student, @Nullable String message) {
        StudentCreateResponseDto studentResponseDto = new StudentCreateResponseDto();
        studentResponseDto.setName(student.getName());
        studentResponseDto.setAge(student.getAge());
        studentResponseDto.setEmail(student.getEmail());
        studentResponseDto.setRollNo(student.getRollNo());
        studentResponseDto.setSubject(student.getSubject());
        studentResponseDto.setMessage(message);
        studentResponseDto.setCreatedAt(student.getCreatedAt());
        studentResponseDto.setUpdatedAt(student.getUpdatedAt());
        return studentResponseDto;
    }

    private StudentGetResponseDto convertToGetDto(Student student, String message){
        StudentGetResponseDto studentGetResponseDto = new StudentGetResponseDto();

        studentGetResponseDto.setName(student.getName());
        studentGetResponseDto.setAge(student.getAge());
        studentGetResponseDto.setEmail(student.getEmail());
        studentGetResponseDto.setRollNo(student.getRollNo());
        studentGetResponseDto.setSubject(student.getSubject());
        studentGetResponseDto.setMessage(message);
        studentGetResponseDto.setCreatedAt(student.getCreatedAt());
        studentGetResponseDto.setUpdatedAt(student.getUpdatedAt());

        return studentGetResponseDto;
    }

    private StudentUpdateResponseDto convertToUpdateDto(Student student, String message){
        StudentUpdateResponseDto studentUpdateResponseDto = new StudentUpdateResponseDto();

        studentUpdateResponseDto.setName(student.getName());
        studentUpdateResponseDto.setAge(student.getAge());
        studentUpdateResponseDto.setEmail(student.getEmail());
        studentUpdateResponseDto.setRollNo(student.getRollNo());
        studentUpdateResponseDto.setSubject(student.getSubject());
        studentUpdateResponseDto.setMessage(message);
        studentUpdateResponseDto.setUpdatedAt(student.getUpdatedAt());

        return studentUpdateResponseDto;
    }

    private boolean emailExists(String email) {
        return studentRepository.existsByEmail(email);
    }

    public StudentCreateResponseDto createStudent(StudentCreateRequestDto createStudentReqDto){
        Student createStudentReq = convertToCreateEntity(createStudentReqDto);
        if(emailExists(createStudentReq.getEmail())){
            throw new DuplicateResourceException("Email already exists: " + createStudentReq.getEmail());
        }
        Student savedStudent = studentRepository.save(createStudentReq);
        return convertToCreateDto(savedStudent, "Student created successfully");
    }
    public List<StudentGetResponseDto> readStudents(){
        List<Student> studentList = studentRepository.findByIsDeletedIsFalse();
        return studentList.stream().map(student -> convertToGetDto(student, null)).collect(Collectors.toList());
    }
    public StudentGetResponseDto readStudent(Long id) {
        Student student = studentRepository.findByIdAndIsDeletedIsFalse(id).orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        return convertToGetDto(student, null);
    }

    public StudentUpdateResponseDto updateStudent(Long id, StudentUpdateRequestDto updateStudentReqDto){
//        inline get and else case record as Student in that we need to set as per request params and then save it back to DB
        Student existingStudent = studentRepository.findByIdAndIsDeletedIsFalse(id).orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        Student existingUpdatedStudent =convertToUpdateEntity(existingStudent, updateStudentReqDto);

        Student updatedStudent = studentRepository.save(existingUpdatedStudent);
        return convertToUpdateDto(updatedStudent, "Student updated successfully");
    }

    public void deleteStudent(Long id){
        Student studentExists = studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        studentRepository.delete(studentExists);
    }

    public void softDeleteStudent(Long id){
        Student existingStudent = studentRepository.findByIdAndIsDeletedIsFalse(id).orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        existingStudent.setIsDeleted(true);
        studentRepository.save(existingStudent);
    }
}
