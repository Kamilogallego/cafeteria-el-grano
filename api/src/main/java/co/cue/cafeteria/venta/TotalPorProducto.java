package co.cue.cafeteria.venta;

/** Una fila de GET /api/ventas/totales. En JPQL la suma de enteros es Long: por eso long. */
public record TotalPorProducto(String producto, long unidades, long total) {
}
