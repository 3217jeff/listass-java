import java.util.ArrayList;

public class listass {
    public static void main(String[] args) {

        // Lista de valores enteros
        ArrayList<Integer> valores = new ArrayList<>();

        valores.add(7);
        valores.add(12);
        valores.add(25);
        valores.add(30);
        valores.add(9);

        int total = 0;
        for (int v : valores) {
            total += v;
        }
        System.out.println("El total de los valores es: " + total);

        // Lista de apellidos
        ArrayList<String> apellidos = new ArrayList<>();

        apellidos.add("Ramirez");
        apellidos.add("Gonzalez");
        apellidos.add("Martinez");
        apellidos.add("Torres");

        System.out.println("\nRecorriendo con for clásico:");
        for (int j = 0; j < apellidos.size(); j++) {
            System.out.println(apellidos.get(j));
        }

        System.out.println("\nRecorriendo con foreach:");
        for (String ape : apellidos) {
            System.out.println(ape);
        }

        System.out.println("\nRecorriendo con while:");
        int k = 0;
        while (k < apellidos.size()) {
            System.out.println(apellidos.get(k));
            k++;
        }
    }
}
