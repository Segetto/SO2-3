/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package view;
import controller.ThreadVetor;
/**
 *
 * @author dti
 */
public class Threads3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] vetor = new int[1000];
        ThreadVetor Op1 = new ThreadVetor(vetor, 0);
        ThreadVetor Op2 = new ThreadVetor(vetor, 1);
        for(int i = 0; i < 1000; i++){
            vetor[i] = (int) (Math.random() * 100) + 1;
        }
        
        Op1.start();
        Op2.start();
        
        
    }
    
}
