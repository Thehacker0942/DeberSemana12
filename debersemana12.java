import java.util.Scanner;

public class debersemana12 {

    public static void main(String[] args) {

        // Crear matriz 3x4
        try (Scanner sc = new Scanner(System.in)) {
            // Crear matriz 3x4
            int[][] asientos = new int[3][4];
            
            // Inicializar todos los asientos en 0 (opcional porque Java lo hace por defecto)
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 4; j++) {
                    asientos[i][j] = 0;
                }
            }
            
            // Pedir datos al usuario
            System.out.println("Ingrese fila (0 a 2): ");
            int f = sc.nextInt();
            
            System.out.println("Ingrese columna (0 a 3): ");
            int c = sc.nextInt();
            
            // Validar rango
            if (f >= 0 && f < 3 && c >= 0 && c < 4) {
                
                // Verificar si ya está reservado
                if (asientos[f][c] == 0) {
                    asientos[f][c] = 1;
                    System.out.println("✅ Asiento reservado correctamente.");
                } else {
                    System.out.println("❌ El asiento ya está reservado.");
                }
                
            } else {
                System.out.println("⚠ Fila o columna fuera de rango.");
            }
            
            // Mostrar matriz
            System.out.println("\nEstado de la sala:");
            
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 4; j++) {
                    System.out.print(asientos[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
}
