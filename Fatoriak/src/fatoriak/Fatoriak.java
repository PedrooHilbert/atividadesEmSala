/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fatoriak;

import java.util.Scanner;

/**
 *
 * @author Pedro
 */
public class Fatoriak {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
                Scanner entrada = new Scanner(System.in);
        
        int n, y = 1;
        
        System.out.println(" Escolha um numero: ");
        n = entrada.nextInt();
        do{
            y*= n;
            n--;
 
        }while(n>0);
        System.out.println("valor:"+ y);
}
}