package org.example;

public class Main {
    public static void main(String[] args) {

        ATM atm = new ATM();
        Hesap hesap = new Hesap("egemen","6161",1000);

        atm.calis(hesap);
        System.out.println("Programdan Çıkılıyor...");


    }
}