package co.edu.udec.eventoscongresos.domain;

import org.junit.jupiter.api.Test;

import co.edu.udec.eventoscongresos.model.domain.valueobjects.Nombre;

import static org.junit.jupiter.api.Assertions.*;

public class NombreTest {

    @Test
    void crearNombreValido() {
        Nombre nombre = new Nombre("Juan Perez");
        assertEquals("Juan Perez", nombre.getValor());
    }

    @Test
    void nombreNoPuedeSerVacio() {
        assertThrows(IllegalArgumentException.class, () -> new Nombre(""));
    }

    @Test
    void nombreNoPuedeSerNull() {
        assertThrows(IllegalArgumentException.class, () -> new Nombre(null));
    }
}
