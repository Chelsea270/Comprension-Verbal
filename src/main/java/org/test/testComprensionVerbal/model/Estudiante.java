package org.test.testComprensionVerbal.model;

import lombok.Getter;
import lombok.Setter;
import org.openxava.annotations.Required;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.validation.constraints.Min;

@Entity // esto indica que los objetos son persistentes
// los campos seran propiedades publicas
@Getter
@Setter //

//esta es la clase estudiante en donde se le pedira a la persona ingresar sus datos.
public class Estudiante {

    @Id // clave primaria
    private Long id;

    @Column(length = 30) // longitud tomada en la base de datos y el numero permitido de caracteres.
            @Required
    String nombre;

    @Column(length = 40)
            @Required

    String apellido;
    @Column(length = 20)
            @Min(value = 0, message = "La edad no puede ser menor que 0.") // especificamos el minimo de edad que puede ingresar el usuario.

    int edad;
    @Column(length = 10)
    String genero;

}
