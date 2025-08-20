/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.at;

import java.util.Scanner;

/**
 *
 * @author ricardo.marinho
 */
public class at {
    
    //Atividade 1
    public static void main(String[] args) {
        
        int i = 0;

        //--------        Atividade 1        --------------------
        System.out.println("-------------------- Atividade 1 -------------------- \n\n");
        
        Scanner scan = new Scanner (System.in);
        String[] nomes = new String[4];
 
        for (i = 0; i < 4; i++){
        
        System.out.println("Entre com  o nome " + (i + 1) + ": ");
        nomes[i] = scan.nextLine();
        }
        
        System.out.println("\n");
        for (i = 0; i < 4; i++){
               
        System.out.println("Nome: " + nomes[i]);
        }

        //--------        Atividade 2        -------------------- 
        i = 0;

        System.out.println("-------------------- Atividade 2 -------------------- \n\n");
        float[] nota = new float[3];

        for (i = 0; i < 3; i++){
            System.out.println("Nota: " + (i + 1));
            nota[i] = scan.nextFloat();
        }
        
        float median = (nota[0] + nota[1] + nota[2]) / 3;
        
        System.out.println("Média: " + median);


        //--------        Atividade 3        -------------------- 

        System.out.println("-------------------- Atividade 3 -------------------- \n\n");
        float[] notas = new float[3];
        float peso_n1 = 1, peso_n2 = 2, peso_n3 = 3;

        for (i = 0; i < 3; i++){
            System.out.println("notas: " + (i + 1));
            notas[i] = scan.nextFloat();
        }

        float peso = (peso_n1 + peso_n2 + peso_n3);
        
        float media_p = ((notas[0]*peso_n1) +( notas[1] * peso_n2)+ (notas[2] * peso_n3)) / peso;
        
        System.out.println("Média: " + media_p);
        

        //--------        Atividade 4        -------------------- 

        System.out.println("-------------------- Atividade 4 -------------------- \n\n");
        float salario;
        float per_aumento = 0.25f;
        float aumento;

        System.out.println("Salário: ");
        salario = scan.nextFloat();

        aumento = (salario * per_aumento) + salario;

        System.out.println("Seu salário é: " +aumento);


        //--------        Atividade 5        -------------------- 
        System.out.println("-------------------- Atividade 5 -------------------- \n\n");

        float aumentoDS = 0;
        float salario_do_func;
        float ajuste;

        System.out.println("Salário: ");
        salario_do_func = scan.nextFloat();

        System.out.println("Digite o percentual de aumento (em %)");
        aumentoDS = scan.nextFloat();

        ajuste = salario_do_func + (salario_do_func * (aumentoDS /100));

        System.out.println("Seu salário é: " +ajuste);



        //--------        Atividade 6        -------------------- 
        System.out.println("-------------------- Atividade 6 -------------------- \n\n");

        float gratificacao = 0.05f;
        float imposto = 0.07f;
        float n_salario;

        System.out.println("Salário base: ");
        n_salario = scan.nextFloat();

        n_salario = (n_salario + (n_salario * gratificacao) - (n_salario * imposto));

        System.out.println("Seu salário é: " +n_salario);
    }
}