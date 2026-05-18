package ra.edu.ptit_cntt2_it211_session3_ex4.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it211_session3_ex4.model.entity.Student;
import ra.edu.ptit_cntt2_it211_session3_ex4.repository.StudentRepository;
import ra.edu.ptit_cntt2_it211_session3_ex4.service.StudentService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;

    @Override
    public List<Student> getAllStudent() {
        return studentRepository.findAll();
    }
}
