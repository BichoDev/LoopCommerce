import java.util.Scanner;

public class LoopCommerce {

    // =========================
    // Datos del "e-commerce"
    // =========================
    static final String[] PRODUCTOS = {
            "Audífonos",
            "Teclado Mecánico",
            "Mouse Gamer",
            "Monitor 24\"",
            "Micrófono USB"
    };

    static final int[] PRECIOS = {14990, 39990, 19990, 129990, 34990};

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int subtotal = 0;
        int itemsEnCarrito = 0;

        int opcionMenu;

        // =========================
        // Menú principal (do-while)
        // =========================
        do {
            mostrarMenu();
            opcionMenu = leerEntero(scanner, "Elige una opción: ");

            // Switch nuevo (Java 21)
            switch (opcionMenu) {
                case 1 -> listarProductos(); // foreach
                case 2 -> {
                    int[] resultado = agregarAlCarrito(scanner, subtotal, itemsEnCarrito); // while
                    subtotal = resultado[0];
                    itemsEnCarrito = resultado[1];
                }
                case 3 -> verSubtotal(subtotal, itemsEnCarrito);
                case 4 -> {
                    boolean compraRealizada = checkout(scanner, subtotal, itemsEnCarrito); // for
                    if (compraRealizada) {
                        subtotal = 0;
                        itemsEnCarrito = 0;
                    }
                }
                case 5 -> System.out.println("\n👋 Saliendo de LoopCommerce. ¡Hasta luego!");
                default -> System.out.println("❌ Opción inválida. Intenta nuevamente.");
            }

        } while (opcionMenu != 5);

        scanner.close();
    }

    // =========================
    // Métodos de UI / Flujo
    // =========================

    static void mostrarMenu() {
        System.out.println("\n==============================");
        System.out.println("      LOOPCOMMERCE - MENU      ");
        System.out.println("==============================");
        System.out.println("1) Ver productos disponibles");
        System.out.println("2) Agregar productos al carrito");
        System.out.println("3) Ver subtotal actual");
        System.out.println("4) Realizar checkout");
        System.out.println("5) Salir");
    }

    // foreach obligatorio
    static void listarProductos() {
        System.out.println("\n📦 Productos disponibles:");
        int numero = 1;
        for (String producto : PRODUCTOS) {
            int precio = PRECIOS[numero - 1];
            System.out.println(numero + ") " + producto + " - $" + precio);
            numero++;
        }
    }

    // while obligatorio
    // Retorna int[]: [0] subtotal actualizado, [1] items actualizados
    static int[] agregarAlCarrito(Scanner scanner, int subtotal, int itemsEnCarrito) {
        System.out.println("\n🛒 Agregar productos al carrito");
        System.out.println("Escribe el número del producto para agregarlo.");
        System.out.println("Escribe 0 para volver al menú.");

        int seleccion = -1;

        while (seleccion != 0) {
            seleccion = leerEntero(scanner, "Producto (1-" + PRODUCTOS.length + ") o 0 para salir: ");

            // if/else obligatorio + operadores lógicos
            if (seleccion == 0) {
                System.out.println("✅ Volviendo al menú...");
            } else if (seleccion >= 1 && seleccion <= PRODUCTOS.length) {
                int index = seleccion - 1;
                subtotal = subtotal + PRECIOS[index]; // acumulador
                itemsEnCarrito++;

                System.out.println("➕ Agregado: " + PRODUCTOS[index] + " ($" + PRECIOS[index] + ")");
                System.out.println("🧾 Subtotal actual: $" + subtotal + " | Ítems: " + itemsEnCarrito);
            } else {
                System.out.println("❌ Opción fuera de rango. Intenta nuevamente.");
            }
        }

        return new int[]{subtotal, itemsEnCarrito};
    }

    static void verSubtotal(int subtotal, int itemsEnCarrito) {
        System.out.println("\n🧾 Subtotal actual del carrito:");
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Ítems en carrito: " + itemsEnCarrito);

        if (subtotal > 0) {
            System.out.println("✅ Tienes productos listos para comprar.");
        } else {
            System.out.println("⚠️ Tu carrito está vacío.");
        }
    }

    // for obligatorio (4 pasos)
    // Devuelve true si la compra se realiza (para resetear carrito)
    static boolean checkout(Scanner scanner, int subtotal, int itemsEnCarrito) {
        System.out.println("\n💳 CHECKOUT");

        if (subtotal <= 0 || itemsEnCarrito == 0) {
            System.out.println("❌ No puedes hacer checkout: el carrito está vacío.");
            return false;
        }

        System.out.println("Total a pagar: $" + subtotal);
        System.out.print("¿Confirmas la compra? (s/n): ");
        String confirmacion = scanner.nextLine().trim().toLowerCase();

        if (!confirmacion.equals("s")) {
            System.out.println("🚫 Compra cancelada. Volviendo al menú...");
            return false;
        }

        for (int paso = 1; paso <= 4; paso++) {
            String mensaje = switch (paso) {
                case 1 -> "1/4 ✅ Validación de stock...";
                case 2 -> "2/4 ✅ Confirmación de datos...";
                case 3 -> "3/4 ✅ Procesamiento de pago...";
                case 4 -> "4/4 ✅ Generación de envío...";
                default -> "Paso desconocido"; // no debería ocurrir
            };
            System.out.println(mensaje);
        }

        System.out.println("\n🎉 ¡Compra realizada con éxito!");
        System.out.println("📦 Tu pedido será despachado pronto.");
        System.out.println("🧹 Carrito reiniciado.");

        return true;
    }

    // =========================
    // Utilidad de lectura segura
    // =========================
    static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);

            if (scanner.hasNextInt()) {
                int valor = scanner.nextInt();
                scanner.nextLine(); // limpiar salto de línea
                return valor;
            } else {
                System.out.println("❌ Entrada inválida. Debes ingresar un número.");
                scanner.nextLine(); // limpiar lo que escribió
            }
        }
    }
}
