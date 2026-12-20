package ec.edu.ejemplo.apipedidosreactiva;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PedidoServiceTest {
    private PedidoService pedidoService;

    @BeforeEach
    void configurar() {
        pedidoService = new PedidoService();
    }

    @Test
    void debeFiltrarPedidosAprobados() {
        List<Pedido> pedidos = pedidoService.obtenerAprobados();

        assertEquals(3, pedidos.size());
    }

    @Test
    void debeBuscarPedidoPorId() {
        Pedido pedido = pedidoService.buscarPorId(1L).block();

        assertNotNull(pedido);
        assertEquals("Carlos", pedido.getCliente());
    }

    @Test
    void debeOrdenarYEliminarClientesDuplicados() {
        List<String> clientes = pedidoService.obtenerClientesAprobados();

        assertEquals(List.of("ANA", "CARLOS", "LUIS"), clientes);
    }

    @Test
    void debeRetornarVacioSiNoExisteElPedido() {
        Pedido pedido = pedidoService.buscarPorId(99L).block();

        assertNull(pedido);
    }

    @Test
    void debeMostrarResumenDePedidos() {
        assertDoesNotThrow(() -> pedidoService.mostrarPedidos());
    }

    @Test
    void debeObtenerMensajeDeEstado() {
        String mensaje = pedidoService.obtenerMensajeEstado();

        assertEquals("Servicio de pedidos activo", mensaje);
    }
}