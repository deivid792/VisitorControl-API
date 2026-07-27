package com.visitorcontrol;

import com.visitorcontrol.domain.entity.users.User;
import com.visitorcontrol.domain.entity.users.valueobject.Email;
import com.visitorcontrol.domain.entity.users.valueobject.Name;
import com.visitorcontrol.domain.entity.users.valueobject.Password;
import com.visitorcontrol.domain.entity.users.valueobject.Phone;
import com.visitorcontrol.domain.repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class VisitorControlApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(VisitorControlApiApplication.class, args);
	}

	@Bean
	public CommandLineRunner testMapping(UserRepository userRepository) {
		return args -> {
			System.out.println(" Iniciando o Teste");

			User user = new User(
					Name.Create("João Silva"),
					Email.Create("joao@email.com"),
					Password.Create("SenhaForte123!"),
					Phone.Create("81999999999")
			);

			userRepository.save(user);
			System.out.println("-> Usuário salvo ID: " + user.getId());

			User loadedUser = userRepository.findById(user.getId()).orElseThrow();

			System.out.println(" Nome: " + loadedUser.getName().getValue());
			System.out.println(" Email" + loadedUser.getEmail().getValue());
			System.out.println(" Fim do teste ");
		};
	}
}