/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tabuada;

import java.util.Scanner;

/**
 *
 * @author Pedro
 */
public class Tabuada {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
                Scanner entrada = new Scanner(System.in);
        
        int n, x;
        
        System.out.println(" Digite n: ");
        n = entrada.nextInt();
        for( x = 0; x <10; x ++) {
            System.out.println(x*n);
        }
    }
    
}
