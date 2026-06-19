package com.javanauta.agendador_taredas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class AgendadorTaredasApplication {

	public static void main(String[] args) {
		SpringApplication.run(AgendadorTaredasApplication.class, args);
	}

}
