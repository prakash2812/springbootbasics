package in.strike.SpringBootCurdDemo.repository;

import in.strike.SpringBootCurdDemo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StudentRepository extends JpaRepository<Student, Long> {
}