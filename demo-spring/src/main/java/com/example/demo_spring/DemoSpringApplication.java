package com.example.demo_spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class DemoSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoSpringApplication.class, args);
	}

	@RestController
	class SaludoController {
		@GetMapping("/api/saludo")
		public java.util.Map<String, String> saludo() {
			return java.util.Collections.singletonMap("mensaje", "Hola "
					+ "comunidad y asistentes JCONFGT2025 desde Spring!");
		}
	}
}
