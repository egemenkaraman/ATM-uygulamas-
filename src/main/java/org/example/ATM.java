package org.example;

import java.util.Scanner;

public class ATM {
    public void calis(Hesap hesap) {
        login login1 = new login();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Bankamıza Hoşgeldiniz");
        System.out.println("*********************");
        System.out.println("Kullanıcı Girişi");
        System.out.println("*********************");
         int giris_hakki = 3;

         while (true){
             if(login1.login(hesap)){
                 System.out.println("Giriş Başarılı");
                 break;
             }
             else {
                 System.out.println("Giriş Başarısız");
                 giris_hakki -=1;
                 System.out.println("Kalan Giriş Hakkı: "+giris_hakki);
                 if (giris_hakki==0){
                     System.out.println("Giriş Hakkınız Bitmiştir");
                     return;

                 }


             }

         }
        System.out.println("*********************");
         String islemler = "1.Bakiye Görüntüle\n"+
                 "2.Para Yatırma\n"+
                 "3.Para Çekme\n"+
                 "Çıkış İçin q ya Basın.";
         System.out.println(islemler);
         String islem = scanner.nextLine();

        System.out.println("*********************");

        while (true){
            System.out.println("İşlem Seçiniz :");
            if (islem.equals("q")){
                break;
            } else if (islem.equals("1")) {
                System.out.println("Bakiyeniz:" + hesap.getBakiye());

            } else if (islem.equals(2)) {
                System.out.println("Yatırılıcak Tutar:");
                int tutar = scanner.nextInt();
                scanner.nextLine();
                hesap.parayatir(tutar);

            } else if (islem.equals("3")) {
                System.out.println("Çekeceğiniz Tutar");
                int tutar = scanner.nextInt();
                scanner.nextLine();
                hesap.parayatir(tutar);

            }
            else {
                System.out.println("Geçersiz İşlem Girdiniz!!!");
            }

        }






    }
}
