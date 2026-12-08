package rangoja.config;

import java.util.concurrent.atomic.AtomicLong;

public final class GeradorIdPedido {

    private static final GeradorIdPedido INSTANCIA = new GeradorIdPedido();

    //contador seguro p threads
    private final AtomicLong proximo = new AtomicLong(1);

    private GeradorIdPedido() {}

    public static GeradorIdPedido getInstance() {
        return INSTANCIA;
    }

    public String proximoId() {
        return String.format("PED-%06d", proximo.getAndIncrement());
    }
}