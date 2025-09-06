package resources;

import com.edusol.Student;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfigFile {


    @Bean
    public Student stdId(){
        Student  std= new Student();
        std.setName("Amit");
        std.setRollNo("102");
        std.setEmail("amit@gmail.com");
        return std;
    }
}
