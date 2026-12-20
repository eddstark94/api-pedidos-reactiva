package ec.edu.ejemplo.apipedidosreactiva;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webflux.test.autoconfigure.WebFluxTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.reactive.server.WebTestClient;

@WebFluxTest(PedidoController.class)
@Import(PedidoService.class)
class PedidoControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void debeConsultarTodosLosPedidos() {
        webTestClient.get()
                .uri("/api/pedidos")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.length()").isEqualTo(6);
    }

    @Test
    void debeConsultarPedidosAprobados() {
        webTestClient.get()
                .uri("/api/pedidos/aprobados")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.length()").isEqualTo(3);
    }
}