package ec.edu.ejemplo.apipedidosreactiva;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PedidoSistemaTest {

    @LocalServerPort
    private int puerto;

    @Test
    void debeVerificarElFuncionamientoCompletoDelSistema() {

        WebTestClient cliente = WebTestClient.bindToServer()
                .baseUrl("http://localhost:" + puerto)
                .build();

        cliente.get()
                .uri("/api/pedidos")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.length()").isEqualTo(6);

        cliente.get()
                .uri("/api/pedidos/aprobados")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.length()").isEqualTo(3);
    }
}