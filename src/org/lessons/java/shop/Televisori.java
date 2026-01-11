package org.lessons.java.shop;

import java.math.BigDecimal;
import java.util.Random;

public class Televisori extends Prodotto {
    protected int pollici;
    protected boolean smart;

    public Televisori(String nome, String marca, BigDecimal prezzo, BigDecimal iva, int pollici, boolean smart) {
        super(nome, marca, prezzo, iva);
        this.pollici = pollici;
        this.smart = smart;
    }

    public int getpollici() {
        return this.pollici;
    }

    public void setpollici(int codiceImei) {
        this.pollici = pollici;
    }

    public void getSmart() {
        if (smart) {
            System.out.println("Il televisore è smartTV");
        } else {
            System.out.println("Il televisore non è smartTV");
        }
    }

    public void setSmart(boolean smart) {

        this.smart = smart;
    }
}
