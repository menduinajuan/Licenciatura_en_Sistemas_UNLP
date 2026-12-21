package oo1_e19;

import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import org.junit.jupiter.api.*;

public class UsuarioTest {

    private Usuario usuario;
    private Propiedad propiedad;
    private DateLapse datelapse;
    private Reserva reserva;

    @BeforeEach
    public void setUp() throws Exception {
        this.usuario=new Usuario("Juan Menduiña", "13 22", 37102205);
        this.propiedad=new Propiedad("Casa 1", "13 22", 100);
        this.datelapse=new DateLapse(LocalDate.now().plusDays(1), LocalDate.now().plusDays(11));
        this.reserva=new Reserva(datelapse, propiedad);
    }

    @Test
    public void testConstructor() {
        assertEquals("Juan Menduiña", this.usuario.getNombre());
        assertEquals("13 22", this.usuario.getDireccion());
        assertEquals(37102205, this.usuario.getDni());
    }

    @Test
    public void testAgregarPropiedad() {
        this.usuario.agregarPropiedad(this.propiedad);
        assertTrue(this.usuario.getPropiedades().contains(this.propiedad));
    }

    @Test
    public void testEliminarPropiedad() {
        this.usuario.agregarPropiedad(this.propiedad);
        this.usuario.eliminarPropiedad(this.propiedad);
        assertFalse(this.usuario.getPropiedades().contains(propiedad));
    }

    @Test
    public void testAgregarReserva() {
        this.usuario.agregarReserva(this.reserva);
        assertTrue(this.usuario.getReservas().contains(reserva));
    }

    @Test
    public void testCancelarReserva() {
        this.usuario.agregarReserva(this.reserva);
        this.usuario.cancelarReserva(this.reserva);
        assertFalse(this.usuario.getReservas().contains(reserva));
    }

    @Test
    public void testRetribucionPropietario() {
        this.usuario.agregarPropiedad(this.propiedad);
        this.propiedad.crearReserva(this.datelapse, this.usuario);
        assertEquals(100*10*0.75, this.usuario.retribucionPropietario(this.datelapse));
    }

}