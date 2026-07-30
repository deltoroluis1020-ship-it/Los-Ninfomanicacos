import java.util.Scanner;

public class MenuPlatillosfuetes {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int opcion = 0;
        double total = 0.0;
    

        final double PRECIO_CORTE = 380.00;
        final double PRECIO_SALMON = 260.00;
        final double PRECIO_PASTA = 220.00;
        final double PRECIO_HAMBURGUESA = 160.00;
        final double PRECIO_ENCHILADAS = 130.00;

        do {
            System.out.println("\n=== MENU DE PLATILLOS FUERTES ===");
            System.out.println("1. Rib Eye a la Parrilla (350g) $" + PRECIO_CORTE);
            System.out.println("2. Salmon al Eneldo con Esparragos $" + PRECIO_SALMON);
            System.out.println("3. Pasta Fettuccine Alfredo $" + PRECIO_PASTA);
            System.out.println("4. Hamburguesa Gourmet con Papas $" + PRECIO_HAMBURGUESA);
            System.out.println("5. Enchiladas Suizas (3 pzas) $" + PRECIO_ENCHILADAS);
            System.out.println("6. Finalizar pedido y pagar");
            System.out.print("Selecciona una opción: ");


            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
            } else {
                System.out.println("Opcion no valida. Por favor, ingresa un numero.");
                scanner.next();
                continue;
            }


            switch (opcion) {
                case 1:
                    total += PRECIO_CORTE;
                    System.out.println("Agregado: Rib Eye a la Parrilla");
                    break;
                case 2:
                    total += PRECIO_SALMON;
                    System.out.println("Agregado: Salmon al Eneldo");
                    break;
                case 3:
                    total += PRECIO_PASTA;
                    System.out.println("Agregado: Pasta Fettuccine Alfredo");
                    break;
                case 4:
                    total += PRECIO_HAMBURGUESA;
                    System.out.println("Agregado: Hamburguesa Gourmet");
                    break;
                case 5:
                    total += PRECIO_ENCHILADAS;
                    System.out.println("Agregado: Enchiladas Suizas");
                    break;
                case 6:
                    System.out.println("\nSacando la cuenta");
                    break;
                default:
                    System.out.println("Opción inexistente. Selecciona entre 1 y 6.");
            }

        } while (opcion != 6);

        if (total > 0) {
            double iva = total * 0.16;
            double totalConIva = total + iva;

            System.out.println("\ntotal de compra");
            System.out.printf("Subtotal: $%.2f MXN\n", total);
            System.out.printf("IVA (16%%): $%.2f MXN\n", iva);
            System.out.printf("Total a pagar: $%.2f MXN\n", totalConIva);
            System.out.println("¡Gracias por tu compra!");
        } else {
            System.out.println("No se selecciono ningun platillo.");
        }

        scanner.close();
    }
}