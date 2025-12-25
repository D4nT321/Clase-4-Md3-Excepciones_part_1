package demo_clase_4;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main (String[] args) throws DivisionInvalidaException {

        ejemplo2();
    }

        public static void ejemplo1() {

            Scanner scanner = new Scanner(System.in);
            boolean lecturaexitosa = false;
        
            do {


                 try {  // Try catch para manejar excepciones estandar en una primera opcion

        System.out.println("Ingrese un numerador entero: ");
        int numerador = scanner.nextInt(); // Excepcion si no es un entero

        System.out.println("Ingrese un denominador entero: ");
        int denominador = scanner.nextInt(); // Excepcion si no es un entero
            int resultado = numerador / denominador; // Excepcion si el denominador es cero
            System.out.println("El resultado de la división es: " + resultado);
            lecturaexitosa = true; // Si llegamos aquí, la lectura fue exitosa5


        } catch (ArithmeticException e) {
            System.out.println("Error: No se puede dividir por cero.");
            scanner.nextLine(); // Limpiar el buffer de entrada
        } catch (InputMismatchException e) {
            System.out.println("Error: Entrada no válida. Por favor, ingrese números enteros.");
            scanner.nextLine(); // Limpiar el buffer de entrada
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
            scanner.nextLine(); // Limpiar el buffer de entrada
        }
                  
      } while (lecturaexitosa == false);

      scanner.close();
       
}


        public static void ejemplo2() { // Metodo que lanza una excepcion
        //  personalizada segundo metodo de mandar una excepcion 

            Scanner scanner = new Scanner(System.in);
          
        System.out.println("Ingrese un numerador entero: ");
        int numerador = scanner.nextInt(); // Excepcion si no es un entero

        System.out.println("Ingrese un denominador entero: ");
        int denominador = scanner.nextInt(); // Excepcion si no es un entero

        if(denominador == 0) {
            throw new DivisionInvalidaException("Denominador no puede ser cero.");
        }

        int resultado = numerador / denominador; // Excepcion si el denominador es cero
        System.out.println("El resultado de la división es: " + resultado);

    
            
           }

        }
    