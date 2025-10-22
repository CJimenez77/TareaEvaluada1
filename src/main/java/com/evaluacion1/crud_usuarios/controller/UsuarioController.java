package com.evaluacion1.crud_usuarios.controller;

import com.evaluacion1.crud_usuarios.model.Usuario;
import com.evaluacion1.crud_usuarios.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //Anotacion que indica que esta clase es un controlador de Spring
@RequestMapping("/usuarios") //Anotacion que indica la ruta base para todas las rutas de este controlador, en este caso sería http://localhost:8080/usuarios
@Validated //Anotacion que indica que esta clase va a usar validaciones, como @NotBlank presente en el modelo Usuario
public class UsuarioController {

    private final UsuarioRepository userRepository; // Esto es para inyectar el repositorio de usuarios, y poder usar sus métodos CRUD

    public UsuarioController(UsuarioRepository userRepository) {
        this.userRepository = userRepository;
    }

    // METODOS GET
    // Metodos get quiere decir que van a obtener datos de la base de datos
    // En este caso, el metodo listarUsuarios() va a obtener todos los usuarios de la base de datos
    // Y el metodo obtenerPorId() va a obtener un usuario por su id (PK), y tambien el metodo obtenerPorEmail() y obtenerPorNombre(), haran lo correspondiente

    @GetMapping()
    public List<Usuario> listarUsuarios() {
        return userRepository.findAll();
    }

    @GetMapping("/obtener_id/{id}")
    public Usuario obtenerPorId(@PathVariable long id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
    }

    // METODOS POST
    // Metodos post quiere decir que van a enviar datos a la base de datos
    // En este caso, el metodo crearUsuario() va a crear un nuevo usuario en la base de datos

    @PostMapping("/crear")
    public Usuario crearUsuario(@Valid @RequestBody Usuario usuario) {
        return userRepository.save(usuario);
    }

    // METODOS PUT
    // Metodos put quiere decir que van a actualizar datos en la base de datos
    // En este caso, el metodo actualizarUsuario() va a actualizar un usuario existente en la base de datos

    @PutMapping("/actualizar/{id}")
    public Usuario actualizarUsuario(@PathVariable long id, @Valid @RequestBody Usuario usuarioActualizado) {
        Usuario usuarioExistente = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));

        usuarioExistente.setNombre(usuarioActualizado.getNombre());
        usuarioExistente.setApellido(usuarioActualizado.getApellido());
        usuarioExistente.setNumeroTelefono(usuarioActualizado.getNumeroTelefono());
        usuarioExistente.setEmail(usuarioActualizado.getEmail());
        usuarioExistente.setDireccion(usuarioActualizado.getDireccion());

        return userRepository.save(usuarioExistente);
    }


    // METODOS DELETE
    // Metodos delete quiere decir que van a eliminar datos de la base de datos
    // En este caso, el metodo deleteUsuario() va a eliminar un usuario por su id (PK)

    @DeleteMapping("/eliminar/{id}")
    public void eliminaUsuario(@PathVariable long id) {
        userRepository.deleteById(id);
    }
}
