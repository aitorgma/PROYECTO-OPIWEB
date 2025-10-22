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

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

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

                                                .requestMatchers("/public/**", "/signin", "/signout", "/user/new/**", "/question/**", "/error/**").permitAll()
                                                .requestMatchers("/question/new/**").hasAnyRole("USER", "ADMIN")

                                                .requestMatchers("/user/**").hasAnyRole("USER", "ADMIN")

                                                .requestMatchers("/user/delete").hasRole("ADMIN")
                                                .requestMatchers(PathRequest.toStaticResources().atCommonLocations())
                                                .permitAll()
                                                .anyRequest().authenticated())
                                .formLogin(httpSecurityFormLoginConfigurer -> httpSecurityFormLoginConfigurer
                                                .loginPage("/signin") // mapping par mostrar formulario de login
                                                .loginProcessingUrl("/login") // ruta post de /signin
                                                .failureUrl("/signin?error") // vuelve a signin con mensaje de error
                                                .defaultSuccessUrl("/public/home", true).permitAll())
                                .logout((logout) -> logout
                                                .logoutSuccessUrl("/signin?logout").permitAll()) 
                                .httpBasic(Customizer.withDefaults()); // import org.springframework.security.config
                http.exceptionHandling(exceptions -> exceptions.accessDeniedPage("/error/accessError"));
                return http.build();
        }

}