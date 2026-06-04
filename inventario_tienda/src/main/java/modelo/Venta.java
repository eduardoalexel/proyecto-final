package modelo;

public class Venta {
    private int productoId;
    private int cantidad;
    private double total;

    public Venta(int productoId, int cantidad, double total) {
        this.productoId = productoId;
        this.cantidad = cantidad;
        this.total = total;
    }

    public int getProductoId() { return productoId; }
    public int getCantidad()   { return cantidad; }
    public double getTotal()   { return total; }
}