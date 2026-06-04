package modelo;

public class Productos {
    private int id;
    private String nombre;
    private double precio;
    private int existencias;
    private int categoriaId;

    public Productos(int id, String nombre, double precio, int existencias, int categoriaId) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.existencias = existencias;
        this.categoriaId = categoriaId;
    }

    public int getId()          { return id; }
    public String getNombre()   { return nombre; }
    public double getPrecio()   { return precio; }
    public int getExistencias() { return existencias; }
    public int getCategoriaId() { return categoriaId; }

    @Override
public String toString() {
    return nombre + " (Stock: " + existencias + ")";
}
}