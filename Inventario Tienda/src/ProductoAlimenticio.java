public class ProductoAlimenticio extends Producto {

    private String fechaCaducidad;

    public ProductoAlimenticio(String codigo,
                               String nombre,
                               double precio,
                               int cantidad,
                               String fechaCaducidad) {

        super(codigo, nombre, precio, cantidad);
        this.fechaCaducidad = fechaCaducidad;
    }

    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(String fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public void mostrarDatos() {

        super.mostrarDatos();

        System.out.println("Caducidad: " + fechaCaducidad);
    }
}