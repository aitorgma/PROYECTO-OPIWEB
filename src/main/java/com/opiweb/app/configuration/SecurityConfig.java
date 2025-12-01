package com.opiweb.app.configuration;

import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig implements WebMvcConfigurer {

        @Bean
        public AuthenticationManager authenticationManager(
                        AuthenticationConfiguration authenticationConfiguration)
                        throws Exception {
                return authenticationConfiguration.getAuthenticationManager();
        }

        @Bean
        public PasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder();
        }

        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
                http.headers(headersConfigurer -> headersConfigurer
                                .frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin));
                http.authorizeHttpRequests(
                                auth -> auth
                                                // Solo para usuarios registrados y administrador
                                                .requestMatchers("/question/new/**").hasAnyRole("USER", "ADMIN")
                                                .requestMatchers("/user/edit/**", "/user/editPWD/**", "/user/detalle")
                                                .hasAnyRole("USER", "ADMIN")
                                                // Solo administrador
                                                .requestMatchers("/user/list", "/user/delete/**").hasRole("ADMIN")
                                                .requestMatchers(PathRequest.toStaticResources().atCommonLocations())
                                                .permitAll()
                                                // Para todos los usuarios, autenticados o no
                                                .requestMatchers("/public/**", "/signin", "/signout", "/user/new/**",
                                                                "/question/**")
                                                .permitAll()
                                                // El resto de rutas requiere autenticación
                                                .anyRequest().authenticated())
                                .formLogin(httpSecurityFormLoginConfigurer -> httpSecurityFormLoginConfigurer
                                                .loginPage("/signin") // mostrar formulario de login
                                                .loginProcessingUrl("/login") // ruta post de /signin
                                                .failureUrl("/signin?error") // vuelve a signin con mensaje de error
                                                .defaultSuccessUrl("/public/home", true).permitAll())
                                .logout((logout) -> logout
                                                .logoutSuccessUrl("/signin?logout").permitAll())
                                .rememberMe(Customizer.withDefaults());
                http.exceptionHandling(exceptions -> exceptions.accessDeniedPage("/error/403"));
                return http.build();
        }

        @Override
        public void addViewControllers(ViewControllerRegistry registry) {
                // Mapea la URL /error/403 a la plantilla templates/error/403.html
                registry.addViewController("/error/403").setViewName("error/403");
        }

}