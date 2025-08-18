/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.po;

import java.util.Scanner;

/**
 *
 * @author ricardo.marinho
 */
public class PO {
    
    //Atividade 1
    public static void main(String[] args) {
        
        int i = 0;
        
        Scanner scan = new Scanner (System.in);
        String[] nomes = new String[4];
 
        for (i = 0; i < 4; i++){
        
        System.out.println("Entre com seu nome");
        nomes[i] = scan.nextLine();
       
        }
        
        for (i = 0; i < 4; i++){
               
        System.out.println("Nome: " + nomes[i]);
        
        }
    }

    //Atividade 2
    public static void at2(String[] args) {
        
        int i = 0;
        
        Scanner scan = new Scanner (System.in);
        float[] nota = new float[3];

        for (i = 0; i < 3; i++){
            System.out.println("Nota: " + (i + 1));
            nota[i] = scan.nextFloat();
        }
        
        float median = (nota[0] + nota[1] + nota[2]) / 3;
        
        System.out.println("Média: " + median);
    }
}