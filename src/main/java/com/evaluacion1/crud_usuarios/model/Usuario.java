package com.evaluacion1.crud_usuarios.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity //Anotacion que indica que esta clase es una entidad de JPA
@Table(name = "usuarios") //Anotacion que indica el nombre de la tabla en la base de datos
public class Usuario {
    @Id//Anotacion que indica que este atributo es la clave primaria de la tabla
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Esto hace que el id (PK) se genere automaticamente y sea autoincremental
    private long id;

    @NotBlank //Anotacion que indica que este atributo no puede estar en blanco, es de la dependencia jakarta.validation
    private String nombre;

    @NotBlank //Anotacion que indica que este atributo no puede estar en blanco, es de la dependencia jakarta.validation
    private String apellido;

    private String numeroTelefono;
    @Email //Esta anotacion valida que el formato del email sea correcto
    //En el caso de jakarta.validation, si el formato no es correcto, lanzará una excepcion automaticamente
    private String email;
    private String direccion;

    public Usuario(long id, String nombre, String apellido, String numeroTelefono, String email, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.numeroTelefono = numeroTelefono;
        this.email = email;
        this.direccion = direccion;
    }

    public Usuario() {
        //Este controlador vacío es necesario para JPA.
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNumeroTelefono() {
        return numeroTelefono;
    }

    public void setNumeroTelefono(String numeroTelefono) {
        this.numeroTelefono = numeroTelefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}
