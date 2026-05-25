package br.com.faculdade.sistemafilas;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
@SpringBootApplication
@EnableScheduling
public class SistemaFilasApplication {
	public static void main(String[] args) {
		SpringApplication.run(SistemaFilasApplication.class, args);
	}
}
