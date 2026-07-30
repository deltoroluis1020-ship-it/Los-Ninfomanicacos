import java.util.Scanner;

public class menubebidas {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("+--------------------------------------+");
        System.out.println("|          MENÚ DE BEBIDAS             |");
        System.out.println("+--------------------------------------+");
        System.out.println("| 1. Agua.......................$15.00 |");
        System.out.println("| 2. Refresco...................$25.00 |");
        System.out.println("| 3. Jugo Natural...............$30.00 |");
        System.out.println("| 4. Café.......................$35.00 |");
        System.out.println("| 5. Té.........................$20.00 |");
        System.out.println("| 6. Chocolate..................$40.00 |");
        System.out.println("| 7. Salir............................ |");
        System.out.println("+--------------------------------------+");

        System.out.print("Seleccione una opción: ");
        int opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("Seleccionaste Agua.");
                break;
            case 2:
                System.out.println("Seleccionaste Refresco.");
                break;
            case 3:
                System.out.println("Seleccionaste Jugo Natural.");
                break;
            case 4:
                System.out.println("Seleccionaste Café.");
                break;
            case 5:
                System.out.println("Seleccionaste Té.");
                break;
            case 6:
                System.out.println("Seleccionaste Chocolate.");
                break;
            case 7:
                System.out.println("Gracias por su visita.");
                break;
            default:
                System.out.println("Opción no válida.");
        }

        sc.close();
    }
}