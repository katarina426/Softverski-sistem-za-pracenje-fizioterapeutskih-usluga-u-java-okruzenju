/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sesija;

import domen.Fizioterapeut;
import forme.GlavnaForma;
import java.io.IOException;
import java.net.Socket;

/**
 *
 * @author Katarina
 */
public class Sesija {
    private static Sesija instance;
    private Socket soket;
    private Fizioterapeut ulogovani;
    private GlavnaForma gf;
    
    private Sesija() {
        try {
            soket = new Socket("localhost", 9000);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    
    public static Sesija getInstance() {
        if (instance == null) {
            instance = new Sesija();
        }
        return instance;
    }

    public Socket getSoket() {
        return soket;
    }

    public void setSoket(Socket soket) {
        this.soket = soket;
    }

    public Fizioterapeut getUlogovani() {
        return ulogovani;
    }

    public void setUlogovani(Fizioterapeut ulogovani) {
        this.ulogovani = ulogovani;
    }

    public GlavnaForma getGf() {
        return gf;
    }

    public void setGf(GlavnaForma gf) {
        this.gf = gf;
    }
    
    
    
    
}
