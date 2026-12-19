
package ec.edu.ejemplo.apipedidosreactiva;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // Consultar todos los pedidos
    @GetMapping
    public Flux<Pedido> obtenerTodos() {
        return pedidoService.obtenerTodosReactivo();
    }

    // Consultar pedidos aprobados con total >= 100
    @GetMapping("/aprobados")
    public Flux<Pedido> obtenerAprobados() {
        return pedidoService.obtenerAprobadosReactivo();
    }

    // Consultar un pedido por ID
    @GetMapping("/{id}")
    public Mono<ResponseEntity<Pedido>> buscarPorId(@PathVariable Long id) {
        return pedidoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    // Enviar cinco eventos SSE, uno cada segundo
    @GetMapping(value = "/eventos", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> eventos() {
        return Flux.interval(Duration.ofSeconds(1))
                .take(5)
                .map(n -> "Evento #" + (n + 1));
    }
}
