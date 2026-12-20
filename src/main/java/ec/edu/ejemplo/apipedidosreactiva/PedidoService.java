
package ec.edu.ejemplo.apipedidosreactiva;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

@Service
public class PedidoService {

    private final List<Pedido> pedidos = new ArrayList<>();

    public PedidoService() {
        pedidos.add(new Pedido(1L, "Carlos", 150, "APROBADO"));
        pedidos.add(new Pedido(2L, "Ana", 100, "APROBADO"));
        pedidos.add(new Pedido(3L, "Carlos", 80, "PENDIENTE"));
        pedidos.add(new Pedido(4L, "Luis", 200, "APROBADO"));
        pedidos.add(new Pedido(5L, "Maria", 50, "PENDIENTE"));
        pedidos.add(new Pedido(6L, "Pedro", 120, "PENDIENTE"));
    }

    // Predicate: pedidos aprobados con total >= 100
    private final Predicate<Pedido> pedidoAprobado =
            p -> p.getEstado().equals("APROBADO") && p.getTotal() >= 100;

    // Function: convierte el nombre del cliente a mayúsculas
    private final Function<Pedido, String> nombreMayusculas =
            p -> p.getCliente().toUpperCase();

    // Consumer: muestra un resumen en consola
    private final Consumer<Pedido> mostrarResumen =
            p -> System.out.println("Pedido: " + p.getId()
                    + " - Cliente: " + p.getCliente()
                    + " - Total: " + p.getTotal());

    public List<Pedido> obtenerTodos() {
        return pedidos;
    }

    public List<Pedido> obtenerAprobados() {
        return pedidos.stream()
                .filter(pedidoAprobado)
                .toList();
    }

    public Mono<Pedido> buscarPorId(Long id) {
        return Mono.justOrEmpty(
                pedidos.stream()
                        .filter(p -> p.getId().equals(id))
                        .findFirst()
        );
    }

    public List<String> obtenerClientesAprobados() {
        return pedidos.stream()
                .filter(pedidoAprobado)
                .map(nombreMayusculas)
                .distinct()
                .sorted()
                .toList();
    }

    public void mostrarPedidos() {
        pedidos.forEach(mostrarResumen);
    }

    public Flux<Pedido> obtenerTodosReactivo() {
        return Flux.fromIterable(pedidos);
    }

    public Flux<Pedido> obtenerAprobadosReactivo() {
        return obtenerTodosReactivo()
                .filter(pedidoAprobado);
    }

    private final Supplier<String> mensajeEstado =
            () -> "Servicio de pedidos activo";

    public String obtenerMensajeEstado() {
        return mensajeEstado.get();
    }
}
