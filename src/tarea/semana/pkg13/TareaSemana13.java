
package tarea.semana.pkg13;


public class TareaSemana13 {

    
    public static void main(String[] args) {
        
        double nota1 = 7;
        double nota2 = 10;

        double resultado = calcularPromedio(nota1, nota2);
        
        System.out.println("El promedio de las notas es: " + resultado);
        
       }
        
    public static double calcularPromedio(double nota1, double nota2) {
        double promedio = (nota1 + nota2) / 2;
        return promedio;
   
    }
}

        
    
    

