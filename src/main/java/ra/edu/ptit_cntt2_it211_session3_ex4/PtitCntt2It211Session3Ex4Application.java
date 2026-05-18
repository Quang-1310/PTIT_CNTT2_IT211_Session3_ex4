package ra.edu.ptit_cntt2_it211_session3_ex4;

import org.hibernate.cache.spi.support.AbstractReadWriteAccess;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import ra.edu.ptit_cntt2_it211_session3_ex4.model.entity.Student;
import ra.edu.ptit_cntt2_it211_session3_ex4.repository.StudentRepository;

@SpringBootApplication
public class PtitCntt2It211Session3Ex4Application {

    public static void main(String[] args) {
        SpringApplication.run(PtitCntt2It211Session3Ex4Application.class, args);
    }

    @Bean
    public CommandLineRunner dataInitializer(StudentRepository studentRepository) {
        return args -> {
            if (studentRepository.count() == 0) {
                studentRepository.save(new Student("B24DCCN001", "Nguyễn Văn A", 8.5));
                studentRepository.save(new Student("B24DCCN002", "Trần Thị B", 7.9));
                studentRepository.save(new Student("B24DCCN003", "Lê Hoàng C", 9.2));
                System.out.println("Đã khởi tạo thành công 3 sinh viên mẫu");
            }
        };
    }

}
