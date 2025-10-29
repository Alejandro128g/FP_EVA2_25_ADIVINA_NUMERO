/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva2_25_adivina_numero;

import java.util.Scanner;

/**
 *
 * @author chchc
 */
public class EVA2_25_ADIVINA_NUMERO {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        Scanner captu=new Scanner(System.in);
        int valor, adivinar;
        
        do{
        
        adivinar=(int)(Math.random()*5);
        System.out.println("Adivina el numero ");
        valor = captu.nextInt();
        if(valor == adivinar)
            System.out.println("Adivinate");
        }while(valor !=-8);
    }
}
