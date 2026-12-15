package in.strike.SpringBootCurdDemo.repository;


import in.strike.SpringBootCurdDemo.dto.StudentGetResponseDto;
import in.strike.SpringBootCurdDemo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByIdAndIsDeletedIsFalse(Long id);
    List<Student> findByIsDeletedIsFalse();
    Boolean existsByEmail(String email);
}