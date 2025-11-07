/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab4p1_emilianobonilla;

import java.util.Scanner;

/**
 *
 * @author eboni
 */
public class Lab4P1_EmilianoBonilla {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int respuesta = 0;

        while (respuesta != 2) {
            System.out.println("Bienvenido, ingrese un numero:");
            System.out.println("1)Sumador Binario");
            System.out.println("2)Salir");
            respuesta = entrada.nextInt();

            System.out.println("");
            System.out.println("");

            if (respuesta == 1) {
            int total =0;   
                
                System.out.println("");
                System.out.println("Comenzaremos el sumador binario");

                System.out.println("Ingrese su primera cadena: ");
                int cadena1 = entrada.nextInt();
                
                if (cadena1 ==0 || cadena1 == 1){
                    System.out.println("Numero binario valido.");
                    System.out.println("");
                    System.out.println("Ingrese su segunda cadena: ");
                    int cadena2 = entrada.nextInt();
                    
                    
                   total = cadena2+ cadena1;
                   
                   
                    System.out.println("El total es: "+total);
                    System.out.println("");
                    System.out.println("Disculpa tatian, creo que me voy a cambiar de carrera");
                    
                    
                    
                    
                     
                    
                    
               
                    
                    
                }else {
                    System.out.println("El numero que ingreso no es binario.");
                }

                

            }

        }

    }

}
