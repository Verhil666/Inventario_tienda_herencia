public class ProductoElectronico extends Producto {

    private int garantia;

    public ProductoElectronico(String codigo,
                               String nombre,
                               double precio,
                               int cantidad,
                               int garantia) {

        super(codigo, nombre, precio, cantidad);
        this.garantia = garantia;
    }

    public int getGarantia() {
        return garantia;
    }

    public void setGarantia(int garantia) {
        this.garantia = garantia;
    }

    @Override
    public void mostrarDatos() {

        super.mostrarDatos();

        System.out.println("Garantía: " + garantia + " meses");
    }
}