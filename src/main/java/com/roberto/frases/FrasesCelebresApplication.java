package com.roberto.frases;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.roberto.frases.model.Usuario;
import com.roberto.frases.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class FrasesCelebresApplication {

	public static void main(String[] args) {
		SpringApplication.run(FrasesCelebresApplication.class, args);
	}

    //Verificación para que el usuario ADMIN exista por defecto, sino lo crea
	@Bean
	CommandLineRunner ensureAdminExists(UsuarioRepository repo, PasswordEncoder encoder) {
		return args -> {
			System.out.println("=== ADMIN USER CHECK ===");
			String username = "admin";
			// Hash de 'admin'

			if (repo.findByUsername(username).isEmpty()) {
				System.out.println("User 'admin' not found. Creating...");
				Usuario admin = new Usuario();
				admin.setUsername(username);
				admin.setPassword(encoder.encode("admin")); // Generate proper hash
				admin.setRole("ADMIN");
				repo.save(admin);
				System.out.println("User 'admin' created successfully.");
			} else {
				System.out.println("User 'admin' already exists.");
				Usuario u = repo.findByUsername(username).get();
				// Si el hash no coincide se cambia
				if (!encoder.matches("admin", u.getPassword())) {
					System.out.println("Existing admin password invalid. Updating...");
					u.setPassword(encoder.encode("admin"));
					repo.save(u);
					System.out.println("Admin password updated.");
				}
			}

			// Verify
			repo.findByUsername(username).ifPresent(u -> {
				System.out.println("VERIFICATION MATCH: " + encoder.matches("admin", u.getPassword()));
			});
			System.out.println("========================");
		};
	}
}
