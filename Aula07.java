package com.mycompany.aula07;

public class Aula07 {

    public static void main(String[] args) {
        Lutador l[] = new Lutador[6];
       l[0] = new Lutador ("Lucas", "Portugal", 31, 1.76f, 81.8f, 12, 8, 3 );
       l[1] = new Lutador ("samuel", "Italia", 20, 1.79f, 69.7f, 10, 1, 1 );
       l[2] = new Lutador ("chagas", "Espanhol", 35, 1.80f, 75.9f, 7, 2, 5 );
       l[3] = new Lutador ("garces", "Argentina", 37, 1.70f, 77.9f, 3, 2, 3 );
       l[4] = new Lutador ("garel", "Franca", 28, 1.72f, 70.4f, 4, 4, 2 );
       l[5] = new Lutador ("joao", "Brasil", 30, 1.87f, 68.2f, 11, 4, 5 );
    
       
       Luta UEC01 = new Luta();
       UEC01.marcarLuta(l[3], l[4]);
       UEC01.lutar();
       
       
    }
    
}
