package org.lessons.java.shop;

import java.math.BigDecimal;

public class Cuffie extends Prodotto {
    private String colore;
    private boolean isWireless;

    public Cuffie(String nome, String marca, BigDecimal prezzo, BigDecimal iva, boolean fidelizzato, String colore, boolean isWireless
    ) {
        super(nome, marca, prezzo, iva, fidelizzato);
        this.colore = colore;
        this.isWireless = isWireless;

    }

    public String getColore() {
        return this.colore;
    }

    public void setColore(String colore) {
        this.colore = colore;
    }

    public boolean getIsWireless() {
 return this.isWireless;
    }

    public void setIsWireless(boolean isWireless) {
        this.isWireless = isWireless;
    }

    public String infoWireless(){
        if (isWireless) {
            return "sono wireless";
        }else {
            return "sono cablate";
        }
    }

    @Override
    public BigDecimal scontoCartaFedelta(boolean fidelizzato){
        BigDecimal prezzoScontato = super.scontoCartaFedelta(fidelizzato);
        if (!isWireless){
            prezzoScontato = prezzoIvato().subtract(prezzoIvato().multiply(new BigDecimal("0.07")));
        }
        return  prezzoScontato;
    }


    @Override
    public String toString(){
        return String.format("Il codice del prodotto è: %d , nome %s, marca %s , prezzo %s €, iva %s,  colore %s e %s", getCodice(), getNome(), getMarca(), getPrezzo(), getIva(), getColore(), infoWireless());
    }

}
