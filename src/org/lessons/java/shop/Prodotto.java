package org.lessons.java.shop;

import java.math.BigDecimal;
import java.util.Random;

public class Prodotto {
    protected int codice;
    protected String nome;
    protected String marca;
    protected BigDecimal prezzo;
    protected BigDecimal iva;

    public Prodotto() {
        this.codice = 0;
        this.nome = "Nessun prodotto";
        this.marca = "Sconosciuta";
        this.prezzo = new BigDecimal("0");
        this.iva = new BigDecimal("0");
    }

    public Prodotto(String nome, String marca, BigDecimal prezzo, BigDecimal iva) {
        Random r = new Random();
        this.codice = r.nextInt(0, 99999);
        this.nome = nome;
        this.marca = marca;
        this.prezzo = prezzo;
        this.iva = iva;
    }

    public int getCodice() {
        return this.codice;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMarca() {
        return this.marca;
    }

    public void setMarca(){
        this.marca = marca;
    }

    public BigDecimal getPrezzo(){
        return this.prezzo;
    }

    public void setPrezzo(BigDecimal prezzo){
        this.prezzo = prezzo;
    }

    public BigDecimal getIva(){
        return this.iva;
    }

    public void setIva(){
        this.iva = iva;
    }

    public BigDecimal prezzoIvato(){
        return prezzo.add(prezzo.multiply(iva).divide(new BigDecimal(100)));
    }
}
