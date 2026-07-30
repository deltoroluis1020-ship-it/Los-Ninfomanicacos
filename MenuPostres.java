import java.util.ArrayList;
import java.util.List;

public class MenuPostres {

    static class Postre {
        private String nombre;
        private String descripcion;
        private double precio;

        public Postre(String nombre, String descripcion, double precio) {
            this.nombre = nombre;
            this.descripcion = descripcion;
            this.precio = precio;
        }

        public String getNombre() {
            return nombre;
        }

        public String getDescripcion() {
            return descripcion;
        }

        public double getPrecio() {
            return precio;
        }

        @Override
        public String toString() {
            return "----------------------------------------\n" +
                    "** " + nombre + " - $" + String.format("%.2f", precio) + " **\n" +
                    "   " + descripcion + "\n";
        }
    }

    public static void main(String[] args) {
        List<Postre> menu = new ArrayList<>();

        menu.add(new Postre(
                "Flan Napolitano",
                "Un clásico cremoso y suave, bañado en un caramelo dorado. Elaborado a base de huevo, leche y queso crema que le da una textura única e irresistible.",
                75.00));

        menu.add(new Postre(
                "Pastel de Tres Leches",
                "Bizcocho esponjoso bañado generosamente en una mezcla de tres tipos de leche (evaporada, condensada y media crema), cubierto con merengue o crema batida y un toque de canela.",
                85.00));

        menu.add(new Postre(
                "Churros con Chocolate",
                "Crujientes por fuera y suaves por dentro. Frituras de masa dulce espolvoreadas con azúcar y canela, servidas con una taza de chocolate caliente espeso para sopear.",
                90.00));

        menu.add(new Postre(
                "Arroz con Leche",
                "Un postre casero que evoca recuerdos. Arroz cocido lentamente en leche con canela y un toque de vainilla, servido frío o caliente y decorado con pasas y canela en polvo.",
                65.00));

        menu.add(new Postre(
                "Cocada Horneada",
                "Dulce tradicional a base de coco rallado y leche condensada, horneado hasta obtener una superficie dorada y un interior tierno y jugoso. ¡El sabor del trópico en un bocado!",
                70.00));

        System.out.println("****************************************");
        System.out.println("*          MENÚ DE POSTRES           *");
        System.out.println("****************************************\n");

        for (Postre postre : menu) {
            System.out.println(postre);
        }
    }
}
