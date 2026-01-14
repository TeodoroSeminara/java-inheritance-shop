package org.lessons.java.shop;

import java.math.BigDecimal;
import java.util.Random;

public class Prodotto {
    private int codice;
    private String nome;
    private String marca;
    private BigDecimal prezzo;
    private BigDecimal iva;
    private boolean fidelizzato;

    public Prodotto() {
        this.codice = 0;
        this.nome = "Nessun prodotto";
        this.marca = "Sconosciuta";
        this.prezzo = new BigDecimal("0");
        this.iva = new BigDecimal("0");
        this.fidelizzato = false;
    }

    public Prodotto(String nome, String marca, BigDecimal prezzo, BigDecimal iva, boolean fidelizzato) {
        this.codice = generatoreCodice();
        this.nome = nome;
        this.marca = marca;
        this.prezzo = prezzo;
        this.iva = iva;
        this.fidelizzato = fidelizzato;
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

    public void setMarca(String marca) {

        this.marca = marca;
    }

    public BigDecimal getPrezzo() {
        return this.prezzo;
    }

    public void setPrezzo(BigDecimal prezzo) {
        this.prezzo = prezzo;
    }

    public BigDecimal getIva() {
        return this.iva;
    }

    public void setIva(BigDecimal iva) {
        this.iva = iva;
    }

    public BigDecimal prezzoIvato() {
        return prezzo.add(prezzo.multiply(iva).divide(new BigDecimal(100)));
    }

    public int generatoreCodice() {
        Random r = new Random();
        return r.nextInt(0, 99999);
    }


    public BigDecimal scontoCartaFedelta(boolean fidelizzato){
        BigDecimal prezzoScontato = prezzoIvato();
    if (fidelizzato){
        prezzoScontato = prezzoIvato().subtract(prezzoIvato().multiply(new BigDecimal("0.02")));
    }
        return prezzoScontato;
    }

    @Override
    public String toString() {
        return String.format("Il codice del prodotto è: %d , nome %s, marca %s , prezzo %s €, iva %s ", getCodice(), getNome(), getMarca(), getPrezzo(), getIva());
    }
}
