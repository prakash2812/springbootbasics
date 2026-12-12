package in.strike.SpringBootCurdDemo.service;

import in.strike.SpringBootCurdDemo.entity.Student;
import in.strike.SpringBootCurdDemo.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService (StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }
    public Student createStudent(Student createStudentReq){
        createStudentReq.setIsDeleted(false);
        return studentRepository.save(createStudentReq);
    }
    public List<Student> readStudents(){
        List<Student> studentList = studentRepository.findByIsDeletedIsFalse();
        return studentList;
    }
    public Student readStudent(Long id) {
        Optional<Student> getStudentById = studentRepository.findByIdAndIsDeletedIsFalse(id);
        return getStudentById.orElse(null);

//        if(getStudentById.isPresent()){
//            return getStudentById.get();
//        }
//        return null;

//        return getStudentById.orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
    }

    public Student updateStudent(Long id, Student updateStudentReq){
//        Optional<Student> existingStudent = studentRepository.findById(id);
//        if(existingStudent.isEmpty()) return null;
////        first get DB record as Student in that we need to set as per request params and then save it back to DB
//        Student studentToUpdate = existingStudent.get();
//
//        studentToUpdate.setAge(updateStudentReq.getAge());
//        studentToUpdate.setEmail(updateStudentReq.getEmail());
//        studentToUpdate.setName(updateStudentReq.getName());
//        studentToUpdate.setRollNo(updateStudentReq.getRollNo());
//        studentToUpdate.setSubject(updateStudentReq.getSubject());
//
//        return studentRepository.save(studentToUpdate);

//        inline get and else case record as Student in that we need to set as per request params and then save it back to DB
        Student existingStudent = studentRepository.findByIdAndIsDeletedIsFalse(id).orElse(null);
        if(existingStudent == null) return null;
        existingStudent.setAge(updateStudentReq.getAge());
        existingStudent.setEmail(updateStudentReq.getEmail());
        existingStudent.setName(updateStudentReq.getName());
        existingStudent.setRollNo(updateStudentReq.getRollNo());
        existingStudent.setSubject(updateStudentReq.getSubject());
        existingStudent.setIsDeleted(false);
        return studentRepository.save(existingStudent);
    }

    public Boolean deleteStudent(Long id){
//        Optional<Student> existingStudent = studentRepository.findById(id);
//        if(existingStudent.isEmpty()) return null;
//        studentRepository.deleteById(id);
//        return existingStudent.get();
        boolean studentExists = studentRepository.existsById(id);
        if(!studentExists) return false;
        studentRepository.deleteById(id);
        return true;
    }

    public Boolean softDeleteStudent(Long id){
        Optional<Student> existingStudent = studentRepository.findByIdAndIsDeletedIsFalse(id);
        if(existingStudent.isEmpty()) return false;
        Student studentToSoftDelete = existingStudent.get();
        studentToSoftDelete.setIsDeleted(true);
        studentRepository.save(studentToSoftDelete);
        return true;
    }
}
