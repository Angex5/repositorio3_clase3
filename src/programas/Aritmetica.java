
package programas;

import java.util.Scanner;

public class Aritmetica {
    public static void main(String[] args)
    {
        double nume1, num2,suma,promedio;  
        Scanner lectura = new Scanner(System.in);
        
        System.out.println("ingresa numero 1: ");
        nume1=lectura.nextDouble();
        
        System.out.println("ingresa numero 2: ");
        num2=lectura.nextDouble();

suma =  nume1+num2;
promedio = suma/2;

   System.out.println("la suma es: "+suma);
      System.out.println("el promedio es: "+promedio);   
      
    }
    
}
