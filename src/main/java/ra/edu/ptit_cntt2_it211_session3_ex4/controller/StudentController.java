package ra.edu.ptit_cntt2_it211_session3_ex4.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ra.edu.ptit_cntt2_it211_session3_ex4.model.dto.response.ApiDataResponse;
import ra.edu.ptit_cntt2_it211_session3_ex4.model.entity.Student;
import ra.edu.ptit_cntt2_it211_session3_ex4.service.StudentService;

import java.util.List;

@Controller
@AllArgsConstructor
@RequestMapping("/api/v1/students")
public class StudentController {
    private final StudentService studentService;

    @GetMapping(produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<ApiDataResponse<List<Student>>> getAllStudent(){
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy danh sách sinh viên thành công",
                studentService.getAllStudent(),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}
