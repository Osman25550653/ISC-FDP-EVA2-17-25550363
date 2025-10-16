/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva2_matriz_17;

/**
 *
 * @author osman
 */
public class EVA2_MATRIZ_17 {

    public static void main(String[] args) {
    int matriz[][] = new int [3][4];
    //int cubo[][][] = new int [2][2][2];
     matriz [0][0] = 100;
     matriz [0][1] = 200;
     matriz [0][2] = 300;
     matriz [0][3] = 400;
     System.out.println(matriz.length);
     System.out.println(matriz[0].length);
     System.out.println(matriz[1].length);
     System.out.println(matriz[2].length);
     
     
     for(int i = 0; i < matriz.length; i++){
     for(int j = 0; j < matriz[i].length; j++){
     System.out.print("[" + matriz [i][j] + "]");
     }
     System.out.println();
     }
        
    }
}
