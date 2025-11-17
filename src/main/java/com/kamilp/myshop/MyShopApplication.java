package com.kamilp.myshop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class MyShopApplication {

	public static void main(String[] args) {
		// generowanie haseł
		// generatePasswords();

		SpringApplication.run(MyShopApplication.class, args);
	}

	private static void generatePasswords() {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		System.out.println("=== GENEROWANE HASŁA ===");
		System.out.println("Kamil: " + encoder.encode("Kamil"));
		System.out.println("user: " + encoder.encode("user"));
		System.out.println("========================");
	}
}
