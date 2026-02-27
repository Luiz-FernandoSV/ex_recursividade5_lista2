package controller;

public class Controller{
    public Controller(){
        super();
    }

    // Fazer uma função recursiva que receba 2 números inteiros positivos e apresente o MDC desses números.

    public int mdcRecursivo(int a, int b){
        if(a == b){
            return a;
        }else{
            if(a > b){
                return mdcRecursivo(a - b, b);
            }else{
                return mdcRecursivo(b, a);
            }
        }
    }
}