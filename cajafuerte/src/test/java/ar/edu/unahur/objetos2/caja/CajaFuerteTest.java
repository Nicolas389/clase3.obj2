package ar.edu.unahur.objetos2.caja;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class CajaFuerteTest {
     CajaFuerte unaCaja  = new CajaFuerte(true);
     
     @Test
     void probarQueEstaAbierta(){
        assertTrue(unaCaja.estaAbierta());
     }
}
