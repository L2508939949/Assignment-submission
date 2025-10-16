package Assignment.Assignment_submission;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
public class AssignmentSubmissionApplication {

	public static void main(String[] args) {
		SpringApplication.run(AssignmentSubmissionApplication.class, args);
	}

  @GetMapping("/hello")
  public String hello(){
    return "Hello, World!";
  }



}
