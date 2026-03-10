import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Definir dos arreglos unidimensionales de 7 elementos
        int[] arreglo1 = new int[7];
        int[] arreglo2 = new int[7];
        int[] diferencia = new int[7];

        // Llenar el primer arreglo con números ingresados por el usuario
        System.out.println("=== INGRESE LOS DATOS PARA EL PRIMER ARREGLO ===");
        System.out.println("Ingrese 7 números para el primer arreglo:");
        for (int i = 0; i < 7; i++) {
            System.out.print("Ingrese el número " + (i + 1) + ": ");
            arreglo1[i] = scanner.nextInt();
        }

        // Llenar el segundo arreglo con números ingresados por el usuario
        System.out.println("\n=== INGRESE LOS DATOS PARA EL SEGUNDO ARREGLO ===");
        System.out.println("Ingrese 7 números para el segundo arreglo:");
        for (int i = 0; i < 7; i++) {
            System.out.print("Ingrese el número " + (i + 1) + ": ");
            arreglo2[i] = scanner.nextInt();
        }

        // Calcular la diferencia entre los dos arreglos
        int suma = 0;
        System.out.println("\n=== CÁLCULO DE DIFERENCIAS ===");
        for (int i = 0; i < 7; i++) {
            diferencia[i] = arreglo1[i] - arreglo2[i];
            suma += diferencia[i];
        }

        // Calcular y mostrar el promedio de todos los datos del tercer arreglo
        double promedio = (double) suma / 7;
        System.out.println("Promedio de las diferencias: " + promedio);

        // Mostrar todos los datos del tercer arreglo
        System.out.println("\n=== DATOS DEL TERCER ARREGLO (DIFERENCIAS) ===");
        System.out.println("Posición | Arreglo 1 | Arreglo 2 | Diferencia");
        System.out.println("---------|-----------|-----------|----------");
        for (int i = 0; i < 7; i++) {
            System.out.printf("   %d    |     %d     |     %d     |    %d\n",
                            (i + 1), arreglo1[i], arreglo2[i], diferencia[i]);
        }

        // Cerrar el scanner
        scanner.close();
    }
}

