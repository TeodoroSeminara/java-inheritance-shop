//package org.lessons.java.shop;
//
//import java.math.BigDecimal;
//
//public class Main {
//    public static void main(String[] args) {
//        Prodotto prodottoNonPresente = new Prodotto();
//        Prodotto computer = new Prodotto("Computer", "ASUS", new BigDecimal("699.90"), new BigDecimal("22"), true);
//        Smartphone nokia = new Smartphone("L'indistruttibile 3310", "Nokia", new BigDecimal("199.00"), new BigDecimal("22"), 64);
//        Televisore smartTv = new Televisore("X310", "Samsung", new BigDecimal("500"), new BigDecimal("22"), 65, true);
//        System.out.println(prodottoNonPresente.getNome());
//        prodottoNonPresente.setNome("Da inserire");
//        System.out.println(prodottoNonPresente.getNome());
//        System.out.println(prodottoNonPresente.getCodice());
//        System.out.println(prodottoNonPresente.getMarca());
//        System.out.println(prodottoNonPresente.getPrezzo());
//        System.out.println(prodottoNonPresente.getIva());
//
//        System.out.println(computer.getCodice());
//        System.out.println(computer.getNome());
//        System.out.println(computer.getMarca());
//        System.out.println(computer.getPrezzo());
//        System.out.println(computer.getIva());
//        System.out.println(computer.prezzoIvato());
//
//        System.out.println(nokia.getCodiceImei());
//        System.out.println(nokia.getNome());
//        System.out.println(nokia.getPrezzo());
//        System.out.println(nokia.prezzoIvato());
//
//        System.out.println(smartTv.getPollici());
//        smartTv.getIsSmart();
//
//
//    }
//}
