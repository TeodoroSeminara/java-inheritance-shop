package org.lessons.java.shop;

import java.math.BigDecimal;

public class Cuffie extends Prodotto {
    private String colore;
    private boolean isWireless;

    public Cuffie(String nome, String marca, BigDecimal prezzo, BigDecimal iva, String colore, boolean isWireless
    ) {
        super(nome, marca, prezzo, iva);
        this.colore = colore;
        this.isWireless = isWireless;

    }

    public String getColore() {
        return this.colore;
    }

    public void setColore(int codiceImei) {
        this.colore = colore;
    }

    public void getWireless() {
        if (isWireless) {
            System.out.println("Le cuffie sono wirelless");
        } else {
            System.out.println("Le cuffie non sono wirelless");
        }
    }

    public void setWireless(boolean wireless) {
        this.isWireless = isWireless;
    }

}
