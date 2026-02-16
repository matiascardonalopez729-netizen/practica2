import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int dimension = 0;
        System.out.println("Ingrese la dimensión cuadrada de la matriz");
        dimension = sc.nextInt();
        Objvehiculo[][] M = new Objvehiculo[dimension][dimension];
        Metodos c = new Metodos();
        M = c.LlenarMatriz(M);
        M = c.Calcularincremento23(M);
        M = c.MostrarMatriz(M);
        sc.close();
    }
    
}
