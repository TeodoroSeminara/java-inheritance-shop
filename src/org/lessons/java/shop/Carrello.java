package org.lessons.java.shop;

import java.math.BigDecimal;
import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.Scanner;

public class Carrello {
    public static void main(String[] args) {

        Prodotto[] listaProdottiCarrello = new Prodotto[0];

        Scanner input = new Scanner(System.in);
        System.out.println("Hai la fidelity Card?");
        System.out.println("1: Si");
        System.out.println("2: No");
        int cartaFedelta = input.nextInt();
        boolean fidelizzato;
        if (cartaFedelta == 1){
            fidelizzato = true;
        }else {
            fidelizzato = false;
        }
        boolean isContinue = true;
        while (isContinue) {


            System.out.println("Seleziona cosa stai inserendo");
            System.out.println("1: Smartphone");
            System.out.println("2: Televisore");
            System.out.println("3: Cuffie");
            System.out.println("4: Fai il conto");

            int sceltaUtente = input.nextInt();
            input.nextLine();// scarico dell'input

            switch (sceltaUtente) {
                case 1:
                    System.out.println("Stai inserendo uno Smartphone");
                    System.out.println("Inserisci il nome del Smartphone: ");
                    String nomeSmartphone = input.nextLine();
                    System.out.println("Inserisci la marca del Smartphone: ");
                    String marcaSmartphone = input.nextLine();
                    System.out.println("Inserisci il prezzo del Smartphone: ");
                    String prezzoSmartphone = input.nextLine();
                    System.out.println("Inserisci l'iva  del Smartphone: ");
                    String ivaSmartphone = input.nextLine();
                    System.out.println("Inserisci la memoria in GB del Smartphone" +
                            "(32, 64, 128, 256): ");
                    int memoriaSmartphone = input.nextInt();
                    input.nextLine();// scarico dell'input
                    Smartphone smartphone = new Smartphone(nomeSmartphone, marcaSmartphone, new BigDecimal(prezzoSmartphone), new BigDecimal(ivaSmartphone),fidelizzato, memoriaSmartphone);
                    listaProdottiCarrello = aggiungiProdottoLista(listaProdottiCarrello, smartphone);
                    System.out.println(Arrays.toString(listaProdottiCarrello));
                    break;
                case 2:
                    System.out.println("Stai inserendo un Televisore");
                    System.out.println("Inserisci il nome del Televisore: ");
                    String nomeTelevisore = input.nextLine();
                    System.out.println("Inserisci la marca del Televisore: ");
                    String marcaTelevisore = input.nextLine();
                    System.out.println("Inserisci il prezzo del Televisore: ");
                    String prezzoTelevisore = input.nextLine();
                    System.out.println("Inserisci l'iva  del Televisore: ");
                    String ivaTelevisore = input.nextLine();
                    System.out.println("Inserisci i pollici del Televisore: ");
                    int polliciTelevisore = input.nextInt();
                    System.out.println("E' un Televisore Smart?: 1 Si, 2 No");
                    int selectSmart = input.nextInt();
                    input.nextLine();// scarico dell'input

                    boolean isSmart;
                    isSmart = selectSmart == 1;

                    Televisore televisore = new Televisore(nomeTelevisore, marcaTelevisore, new BigDecimal(prezzoTelevisore), new BigDecimal(ivaTelevisore),fidelizzato, polliciTelevisore, isSmart);
                    listaProdottiCarrello = aggiungiProdottoLista(listaProdottiCarrello, televisore);
                    System.out.println(Arrays.toString(listaProdottiCarrello));
                    break;
                case 3:
                    System.out.println("Stai inserendo delle Cuffie");
                    System.out.println("Inserisci il nome delle Cuffie: ");
                    String nomeCuffie = input.nextLine();
                    System.out.println("Inserisci la marca delle Cuffie: ");
                    String marcaCuffie = input.nextLine();
                    System.out.println("Inserisci il prezzo delle Cuffie: ");
                    String prezzoCuffie = input.nextLine();
                    System.out.println("Inserisci l'iva  delle Cuffie: ");
                    String ivaCuffie = input.nextLine();
                    System.out.println("Inserisci il colore delle Cuffie: ");
                    String coloreCuffie = input.nextLine();
                    System.out.println("Le cuffie sono Wireless?: 1 Si, 2 No");
                    int selectWireless = input.nextInt();
                    input.nextLine();// scarico dell'input

                    boolean isWireless;
                    isWireless = selectWireless == 1;

                    Cuffie cuffie = new Cuffie(nomeCuffie, marcaCuffie, new BigDecimal(prezzoCuffie), new BigDecimal(ivaCuffie),fidelizzato, coloreCuffie, isWireless);
                    listaProdottiCarrello = aggiungiProdottoLista(listaProdottiCarrello, cuffie);
                    System.out.println(Arrays.toString(listaProdottiCarrello));
                    break;
                case 4:
                    System.out.println("Ecco il totale");
                    System.out.println(scontrino(listaProdottiCarrello, fidelizzato));
                    stampaArray(listaProdottiCarrello);
                    isContinue = false;
                    break;
            }
        }
    }

    public static Prodotto[] aggiungiProdottoLista(Prodotto[] listaProdottiCarrello, Prodotto nuovoProdotto) {
        int numeroProdottiNellaLista = listaProdottiCarrello.length;
        Prodotto[] nuovaLista = new Prodotto[listaProdottiCarrello.length + 1];
            for (int i = 0; i < listaProdottiCarrello.length; i++) {
                nuovaLista[i] = listaProdottiCarrello[i];
            }
                nuovaLista[numeroProdottiNellaLista] = nuovoProdotto;
                listaProdottiCarrello = nuovaLista;
        return listaProdottiCarrello;
    }

    public  static void stampaArray(Prodotto[] listaProdottiCarrello){
        for (Prodotto prodotto : listaProdottiCarrello) {
            System.out.println(prodotto);
        }

    }

    public  static BigDecimal scontrino(Prodotto[] listaProdottiCarrello, boolean fidelizzato){
        BigDecimal totaleScontrino = new BigDecimal("0.0");
        for (int i = 0; i < listaProdottiCarrello.length; i++){
          totaleScontrino =  totaleScontrino.add(listaProdottiCarrello[i].scontoCartaFedelta(fidelizzato));
        }
        return totaleScontrino;
    }
}

