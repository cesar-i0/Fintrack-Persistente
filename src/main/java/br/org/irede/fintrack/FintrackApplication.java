package br.org.irede.fintrack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
public class FintrackApplication {

	public static void main(String[] args) {
		SpringApplication.run(FintrackApplication.class, args);
		System.out.println("Hello World! Spring Boot Application!");
	}
	@GetMapping("/")
	public String helloWorld() {
		return "Hello World Spring Boot Application!";
	}


}
