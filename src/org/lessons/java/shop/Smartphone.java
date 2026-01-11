package org.lessons.java.shop;

import java.math.BigDecimal;
import java.util.Random;

public class Smartphone extends Prodotto{
    protected int codiceImei;
    protected int memoriaInterna;

    public Smartphone(String nome, String marca, BigDecimal prezzo, BigDecimal iva, int memoriaInterna){
        super(nome, marca, prezzo, iva);
        Random r = new Random();
        this.codiceImei = r.nextInt(1000000, 9999999);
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
}
