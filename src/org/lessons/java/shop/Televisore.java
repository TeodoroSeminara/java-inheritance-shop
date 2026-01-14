package org.lessons.java.shop;

import java.math.BigDecimal;

public class Televisore extends Prodotto {
    private int pollici;
    private boolean isSmart;

    public Televisore(String nome, String marca, BigDecimal prezzo, BigDecimal iva, boolean fidelizzato, int pollici, boolean isSmart) {
        super(nome, marca, prezzo, iva, fidelizzato);
        this.pollici = pollici;
        this.isSmart = isSmart;
    }

    public int getPollici() {
        return this.pollici;
    }

    public void setPollici(int pollici) {
        this.pollici = pollici;
    }

    public boolean getIsSmart() {
        return this.isSmart;
    }

    public void setIsSmart(boolean isSmart) {
        this.isSmart = isSmart;
    }

    public String infoSmart(){
        if (isSmart) {
            return "Smart Tv";
        }else {
            return "Tv classica";
        }
    }

    @Override
    public BigDecimal scontoCartaFedelta(boolean fidelizzato){
        BigDecimal prezzoScontato =  super.scontoCartaFedelta(fidelizzato);
        if (!isSmart){
            prezzoScontato = prezzoIvato().subtract(prezzoIvato().multiply(new BigDecimal("0.10")));
        }
        return  prezzoScontato;
    }

    @Override
    public String toString(){
        return String.format("Il codice del prodotto è: %d , nome %s, marca %s , prezzo %s €, iva %s, pollici %d, %s ", getCodice(), getNome(), getMarca(), getPrezzo(), getIva(), getPollici(), infoSmart());
    }
}
