/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abibtommasoformula1;

/**
 *
 * @author Principale
 */
public class Auto extends Thread {
    private String nomePilota;
    private int posizione;
    private boolean inGara;
    private Gara gara;
    private int lunghezza;

    public Auto(String nomePilota, Gara gara, int lunghezza) {
        this.nomePilota = nomePilota;
        this.posizione = 0;
        this.inGara = true;
        this.gara = gara;
        this.lunghezza = lunghezza;
    }

    @Override
    public void run() {
        while (inGara && posizione < lunghezza) {
            try {
                int avanzamento = (int) (Math.random() * 5) + 1;
                posizione += avanzamento;
                if (posizione > lunghezza) posizione = lunghezza;
                Thread.sleep((long) (Math.random() * 400) + 200);
                gara.aggiornaTabellaGUI();
                if (posizione >= lunghezza) {
                    inGara = false;
                    gara.setVincitore(nomePilota);
                }
            } catch (InterruptedException e) {
                inGara = false;
            }
        }
    }

    public void ferma() {
        inGara = false;
        this.interrupt();
    }

    public String getNomePilota() { return nomePilota; }
    public int getPosizione() { return posizione; }
    public void resetPosizione() { this.posizione = 0; }
}

