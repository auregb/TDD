package aplicacion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;

public class HoraTest {
    // FASE ROJA de TDD (1º paso)

    @Test
    public void siguienteMinutoTest0_0_min() {
        Hora h = new Hora (0,0);
        Hora siguiente = h.siguienteMinuto();
        assertEquals(siguiente.getMinuto(), 1);
    }

    @Test
    public void siguienteMinutoTest0_1(){
        Hora h2 = new Hora (0,1);
        Hora siguiente2 = h2.siguienteMinuto();
        assertTrue(siguiente2.getHora()==0 & siguiente2.getMinuto()==2);
    }

    @Test
    public void siguienteMinutoTest0_59(){
        Hora h3 = new Hora (0,59);
        Hora siguiente3 = h3.siguienteMinuto();
        assertTrue(siguiente3.getHora()==1 & siguiente3.getMinuto()==0);
    }

    @Test
    public void siguienteMinutoTest23_59(){
        Hora h4 = new Hora (23,59);
        Hora siguiente4 = h4.siguienteMinuto();
        assertTrue(siguiente4.getHora()==0 & siguiente4.getMinuto()==0);
    }

}
