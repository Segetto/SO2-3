/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author dti
 */
public class ThreadVetor extends Thread{
    
    private int[] vetor;
    private int op;
    
    public ThreadVetor(int[] vetor, int op){
        this.vetor = vetor;
        this.op = op;
    }
    
    public void PercorreVetor(){
        long inicio = System.currentTimeMillis();
        if(op%2 == 0){
            for(int i = 0; i < vetor.length; i++){
                int temp = vetor[i];
            }
        }else{
            for(int n : vetor){
                int temp = n;
            }
        }
       long fim = System.currentTimeMillis() - inicio;
        System.out.println("Opção " + (op%2+1) + " --> " + fim + " millisegundos");
    }
    @Override
    public void run(){
        PercorreVetor();
    }
}
