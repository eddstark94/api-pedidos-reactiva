package ec.edu.ejemplo.apipedidosreactiva;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webflux.test.autoconfigure.WebFluxTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.reactive.server.WebTestClient;

@WebFluxTest(PedidoController.class)
@Import(PedidoService.class)
class PedidoAceptacionTest {

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void debeCumplirLosRequisitosDeConsultaDePedidos() {

        webTestClient.get()
                .uri("/api/pedidos")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.length()").isEqualTo(6);

        webTestClient.get()
                .uri("/api/pedidos/aprobados")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.length()").isEqualTo(3);

        webTestClient.get()
                .uri("/api/pedidos/3")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.cliente").isEqualTo("Carlos")
                .jsonPath("$.estado").isEqualTo("PENDIENTE");
    }
}