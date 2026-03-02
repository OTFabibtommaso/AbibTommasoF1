/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abibtommasoformula1;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Principale
 */
public class Gara {
    private List<Auto> auto;
    private GaraForm form;
    private String vincitore;
    private boolean giaVinto;
    private int lunghezza; 
    
    public Gara(GaraForm form,int lunghezza) {
        this.form = form;
        this.vincitore = null;
        this.giaVinto = false;
        this.lunghezza = lunghezza; 
        this.auto = new ArrayList<>();
        String[] piloti = {"Verstappen", "Hamilton", "Leclerc", "Norris", "Sainz"};
        for (String pilota : piloti) {
            auto.add(new Auto(pilota, this, lunghezza));
        }
    }

    public void avvia() {
        vincitore = null;
        giaVinto = false;
        List<Auto> nuovaLista = new ArrayList<>();
        for (Auto a : auto) {
            nuovaLista.add(new Auto(a.getNomePilota(), this, lunghezza));
        }
        auto = nuovaLista;
        for (Auto a : auto) {
            a.start();
        }
    }

    public void ferma() {
        for (Auto a : auto) {
            a.ferma();
        }
    }

    public synchronized void setVincitore(String nomePilota) {
        if (!giaVinto) {
            giaVinto = true;
            vincitore = nomePilota;
            form.mostraVincitore(vincitore);
        }
    }

    public void aggiornaTabellaGUI() {
        form.aggiornaTabella(auto);
    }

    public List<Auto> getAuto() { return auto; }
}

