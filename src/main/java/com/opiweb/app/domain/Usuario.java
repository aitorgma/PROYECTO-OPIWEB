package com.opiweb.app.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@NoArgsConstructor
@Entity
public class Usuario {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank(message = "El alias no puede estar vacío")
  @Size(max = 20, message = "El nombre no puede superar los 100 caracteres")
  @Column(nullable = false, length = 100)
  private String username;

  @NotBlank(message = "El nombre no puede estar vacío")
  @Size(max = 20, message = "El nombre no puede superar los 100 caracteres")
  @Column(nullable = false, length = 100)
  private String nombre;

  @NotBlank(message = "El apellido no puede estar vacío")
  @Size(max = 20, message = "El nombre no puede superar los 100 caracteres")
  @Column(nullable = false, length = 100)
  private String primerApellido;

  @NotBlank(message = "El apellido no puede estar vacío")
  @Size(max = 20, message = "El nombre no puede superar los 100 caracteres")
  @Column(nullable = false, length = 100)
  private String segundoApellido;

  @NotBlank(message = "El DNI no puede estar vacío")
  @Size(min = 9, max = 9, message = "El DNI debe tener 9 caracteres")
  @Column(nullable = false, unique = true, length = 9)
  private String dni;

  @NotNull(message = "La fecha de nacimiento no puede estar vacía")
  @Column(nullable = false)
  private LocalDate fecha_nacimiento;

  @NotBlank(message = "El email no puede estar vacío")
  @Email(message = "El email debe tener un formato válido")
  @Column(nullable = false, unique = true, length = 150)
  private String email;

  @NotBlank(message = "La contraseña no puede estar vacía")
  @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
  @Column(nullable = false)
  private String password;

  // Relación con Provincia
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "provincia_id", nullable = false)
  private Provincia provincia;

  private String imagenPerfil;

  private Rol rol;

  @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Voto> votos = new ArrayList<>();
}
