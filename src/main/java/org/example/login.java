package org.example;

import java.util.Scanner;

public class login {
    public boolean login(Hesap hesap){
        Scanner scanner = new Scanner(System.in);
        String kullanici_adi;
        String parola;

        System.out.println("Kullanıcı Adını Giriniz:");
        kullanici_adi = scanner.nextLine();
        System.out.println("Parolanızı Giriniz:");
        parola = scanner.nextLine();

        if (hesap.getKullanici_adi().equals(kullanici_adi) && hesap.getParola().equals(parola)){
            return true;
        }
        else {
            return false;

        }
    }
}
