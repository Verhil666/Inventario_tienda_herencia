import java.util.Scanner;

public class Principal {
     public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Inventario inventario = new Inventario();

        int opcion;

        do{
           
            System.out.println("=== Menu de Inventario ===");
            System.out.println("1. Agregar producto");
            System.out.println("2. Mostrar productos");
            System.out.println("3. Buscar producto");
            System.out.println("4. Editar producto");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = entrada.nextInt();

            entrada.nextLine(); // Limpiar el buffer
            switch(opcion){

                
                case 1:
                    System.out.print("Ingrese el código del producto: ");
                    String codigo = entrada.nextLine();
                    System.out.print("Ingrese el nombre del producto: ");
                    String nombre = entrada.nextLine();
                    System.out.print("Ingrese el precio del producto: ");
                    double precio = entrada.nextDouble();
                    System.out.print("Ingrese la cantidad del producto: ");
                    int cantidad = entrada.nextInt();
                    entrada.nextLine(); // Limpiar el buffer

                 System.out.println("¿Qué tipo de producto es?");
                    System.out.println("1. Genérico");
                    System.out.println("2. Alimenticio");
                    System.out.println("3. Electrónico");
                    System.out.print("Seleccione tipo: ");
                    int tipo = entrada.nextInt();
                    entrada.nextLine(); // Limpiar el buffer

                    if (tipo == 2) {
                        System.out.print("Ingrese la fecha de caducidad: ");
                        String fecha = entrada.nextLine();
                        ProductoAlimenticio nuevoAlimento = new ProductoAlimenticio(codigo, nombre, precio, cantidad, fecha);
                        inventario.agregarProducto(nuevoAlimento);
                    } else if (tipo == 3) {
                        System.out.print("Ingrese los meses de garantía: ");
                        int garantia = entrada.nextInt();
                        entrada.nextLine(); // Limpiar el buffer
                        ProductoElectronico nuevoElectro = new ProductoElectronico(codigo, nombre, precio, cantidad, garantia);
                        inventario.agregarProducto(nuevoElectro);
                    } else {
                        Producto nuevoProducto = new Producto(codigo, nombre, precio, cantidad);
                        inventario.agregarProducto(nuevoProducto);
                    }
                    break;

                   

                case 2:
                    inventario.mostrarProductos();
                    break;

                case 3:
                    System.out.print("Ingrese el código del producto a buscar: ");
                    String codigoBuscar = entrada.nextLine();
                    Producto productoEncontrado = inventario.buscarProducto(codigoBuscar);
                    if (productoEncontrado != null) {
                        productoEncontrado.mostrarDatos();
                    } else {
                        System.out.println("Producto no encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("Ingrese el código del producto a editar: ");
                    String codigoEditar = entrada.nextLine();
                    System.out.print("Ingrese el nuevo nombre del producto: ");
                    String nuevoNombre = entrada.nextLine();
                    System.out.print("Ingrese el nuevo precio del producto: ");
                    double nuevoPrecio = entrada.nextDouble();
                    entrada.nextLine(); // Limpiar el buffer

                
                    inventario.editarProducto(codigoEditar, nuevoNombre, nuevoPrecio);
                    break;

                case 5:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        }while(opcion != 5);

        entrada.close();

    }

                
        



}
