package ra.edu.ptit_cntt2_it211_session3_ex4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.edu.ptit_cntt2_it211_session3_ex4.model.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, String> {
}
