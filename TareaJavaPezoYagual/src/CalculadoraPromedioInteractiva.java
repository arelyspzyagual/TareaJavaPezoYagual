import java.util.Scanner;

public class CalculadoraPromedioInteractiva {
    
    public static double calcularPromedio(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3;
    }
    
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Cálculo de promedio de 3 notas");
        System.out.print("Ingrese nota 1: ");
        double nota1 = teclado.nextDouble();
        
        System.out.print("Ingrese nota 2: ");
        double nota2 = teclado.nextDouble();
        
        System.out.print("Ingrese nota 3: ");
        double nota3 = teclado.nextDouble();
        
        double promedio = calcularPromedio(nota1, nota2, nota3);
        
        System.out.printf("\nEl promedio de las notas es: %.2f%n", promedio);
        
        teclado.close();
    }
}