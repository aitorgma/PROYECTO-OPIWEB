package com.opiweb.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
/* 
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
import com.opiweb.app.domain.Provincia;
import com.opiweb.app.domain.Rol;
import com.opiweb.app.domain.Usuario;
import com.opiweb.app.services.ProvinciaService;
import com.opiweb.app.services.UserService;
*/

@SpringBootApplication
public class AppApplication {

	public static void main(String[] args) {
		SpringApplication.run(AppApplication.class, args);
	}

/*
@Bean
	CommandLineRunner initData(UserService usuarioService, ProvinciaService provinciaService) {
		return args -> {
			Provincia provincia = provinciaService.obtenerPorNombre("Madrid");
			usuarioService.añadir(new Usuario(null, "admin","Administrador", "adm", "adm", "12345678T", LocalDate.parse("2025-04-13"), "adm@adm.com", "123456", provincia,"", Rol.ADMIN, null));
			
				};
	

	}
*/	

}
