package org.palomafp.datosapi.dao;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.palomafp.datosapi.model.Dato;

public class DatosDAOTest {

    private DatosDAO datosDAO;

    @BeforeEach
    public void setUp() {
        datosDAO = new DatosDAO();
    }

    @Test
    public void testObtenerTodos() {
        List<Dato> todos = datosDAO.obtenerTodos();
        assertEquals(5, todos.size());
        assertEquals("Primer elemento de prueba", todos.get(0).getDescripcion());
        assertEquals("Quinto elemento de prueba", todos.get(4).getDescripcion());
    }

    @Test
    public void testObtenerPorCodigoExistente() {
        List<Dato> resultado = datosDAO.obtenerPorCodigo(1);
        assertEquals(1, resultado.size());
        assertEquals(1, resultado.get(0).getCodigo());
        assertEquals("Primer elemento de prueba", resultado.get(0).getDescripcion());
    }

    @Test
    public void testObtenerPorCodigoNoExistente() {
        List<Dato> resultado = datosDAO.obtenerPorCodigo(99);
        assertTrue(resultado.isEmpty());
    }

    @Test
    public void testObtenerPorDescripcionParcial() {
        List<Dato> resultado = datosDAO.obtenerPorDescripcion("elemento");
        assertEquals(5, resultado.size()); // All contain "elemento"
    }

    @Test
    public void testObtenerPorDescripcionCaseInsensitive() {
        List<Dato> resultado = datosDAO.obtenerPorDescripcion("PRIMER");
        assertEquals(1, resultado.size());
        assertEquals("Primer elemento de prueba", resultado.get(0).getDescripcion());
    }

    @Test
    public void testObtenerPorDescripcionNoCoincide() {
        List<Dato> resultado = datosDAO.obtenerPorDescripcion("noexiste");
        assertTrue(resultado.isEmpty());
    }

    @Test
    public void testAnyadirNuevoDato() {
        Dato nuevoDato = new Dato(6, "Sexto elemento de prueba");
        datosDAO.anyadir(nuevoDato);
        List<Dato> todos = datosDAO.obtenerTodos();
        assertEquals(6, todos.size());
        assertEquals(nuevoDato, todos.get(5));
    }

    @Test
    public void testAnyadirDatoExistente() {
        Dato datoExistente = new Dato(1, "Otro primer elemento");
        datosDAO.anyadir(datoExistente);
        List<Dato> todos = datosDAO.obtenerTodos();
        assertEquals(6, todos.size());
        // Check that the new one is added, even if codigo is same
        assertEquals("Otro primer elemento", todos.get(5).getDescripcion());
    }
}