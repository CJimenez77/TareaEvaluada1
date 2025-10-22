package com.evaluacion1.crud_usuarios.repository;

import com.evaluacion1.crud_usuarios.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    /*
     Al hacer el extends JpaRepository<Usuario, Long>, Le estamos diciendo a Spring que esta interfaz es un repositorio de la entidad Usuario
     Y que la clave primaria (PK) de la entidad Usuario es de tipo Long
     Y JpaRepository ya trae todos los métodos para el CRUD definidos, como: save(), findById(), findAll(), deleteById(), existsById(), count()
    */

    /*
     Por lo tanto, no es necesario definirlos nuevamente, y por eso es una interfaceY en el caso de necesitar metodos mas personalizados,
     se pueden definir aqui mismo, y Spring Data JPA se encargará de implementarlos automaticamente, por ejemplo definire findByEmail y findByNombre
    */
}
