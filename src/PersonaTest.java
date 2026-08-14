import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PersonaTest {

    @Test
    void getNombreDevuelveElNombreAsignado() {
        Persona persona = new Persona("Daniel", 18, "daniel@email.com");

        assertEquals("Daniel", persona.getNombre());
    }

    @Test
    void toStringContieneLosDatosDeLaPersona() {
        Persona persona = new Persona("Daniel", 18, "daniel@email.com");

        String resultado = persona.toString();

        assertTrue(resultado.contains("Daniel"));
        assertTrue(resultado.contains("18"));
        assertTrue(resultado.contains("daniel@email.com"));
    }
}
