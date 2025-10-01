
package co.edu.udec.eventoscongresos.domain;

import org.junit.jupiter.api.Test;

import co.edu.udec.eventoscongresos.model.domain.model.Congresista;
import co.edu.udec.eventoscongresos.model.domain.valueobjects.Correo;
import co.edu.udec.eventoscongresos.model.domain.valueobjects.Nombre;

import static org.junit.jupiter.api.Assertions.*;

public class CongresistaTest {

    @Test
    void crearCongresistaValido() {
        Nombre nombre = new Nombre("Carlos Lopez");
        Correo correo = new Correo("carlos@udec.edu.co");

        Congresista congresista = new Congresista(nombre, correo);

        assertEquals("Carlos Lopez", congresista.getNombre().getValor());
        assertEquals("carlos@udec.edu.co", congresista.getCorreo().getValor());
    }

    @Test
    void congresistaNoPuedeTenerCorreoInvalido() {
        Nombre nombre = new Nombre("Maria Lopez");
        assertThrows(IllegalArgumentException.class, () -> new Congresista(nombre, new Correo("correo_invalido")));
    }

    @Test
    void congresistaNoPuedeTenerNombreNull() {
        assertThrows(IllegalArgumentException.class, () -> new Congresista(null, new Correo("maria@udec.edu.co")));
    }
}
