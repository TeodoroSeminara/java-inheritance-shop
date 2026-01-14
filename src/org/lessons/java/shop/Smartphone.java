package org.lessons.java.shop;

import java.math.BigDecimal;
import java.util.Random;

public class Smartphone extends Prodotto{
    private int codiceImei;
    private int memoriaInterna;

    public Smartphone(String nome, String marca, BigDecimal prezzo, BigDecimal iva,boolean fidelizzato, int memoriaInterna){
        super(nome, marca, prezzo, iva, fidelizzato);

        this.codiceImei = generatoreCodiceImei();
        this.memoriaInterna = memoriaInterna;
    }

    public int getCodiceImei(){
        return this.codiceImei;
    }

    public void setCodiceImei(int codiceImei){
        this.codiceImei = codiceImei;
    }

    public int getMemoriaInterna(){
        return this.memoriaInterna;
    }

    public void setMemoriaInterna(int memoriaInterna){
        this.memoriaInterna = memoriaInterna;
    }

    private int generatoreCodiceImei(){
        Random r = new Random();
        return r.nextInt(100000,9999999);
    }

    @Override
    public BigDecimal scontoCartaFedelta(boolean fidelizzato){
        BigDecimal prezzoScontato = super.scontoCartaFedelta(fidelizzato);
        if (memoriaInterna <= 32){
            prezzoScontato = prezzoIvato().subtract(prezzoIvato().multiply(new BigDecimal("0.05")));
        }
        return  prezzoScontato;
    }


    @Override
    public String toString(){
        return String.format("Il codice del prodotto è: %d , nome %s, marca %s , prezzo %s €, iva %s, codice IMEI %d, memoria %dGB ", getCodice(), getNome(), getMarca(), getPrezzo(), getIva(), getCodiceImei(), getMemoriaInterna());
    }
}
