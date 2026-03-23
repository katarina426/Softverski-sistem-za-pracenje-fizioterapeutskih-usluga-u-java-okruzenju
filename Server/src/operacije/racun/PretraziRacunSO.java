/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.racun;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Fizioterapeut;
import domen.Pacijent;
import domen.Racun;
import domen.StavkaRacuna;
import domen.Tretman;
import java.util.ArrayList;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Katarina
 */
public class PretraziRacunSO extends ApstraktnaGenerickaOperacija {

    private Long racunID;
    private Fizioterapeut fizioterapeut;
    private Pacijent pacijent;
    private Tretman tretman;
    private ArrayList<Racun> lista;

    public PretraziRacunSO(Long racunID, Fizioterapeut fizioterapeut, Pacijent pacijent, Tretman tretman) {
        this.racunID = racunID;
        this.fizioterapeut = fizioterapeut;
        this.pacijent = pacijent;
        this.tretman = tretman;
        this.lista = new ArrayList<>();
    }

    @Override
    protected void validacija(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Racun)) {
            throw new Exception("Prosleđeni objekat nije instanca klase Racun!");
        }
    }

    @Override
    protected void izvrsi(ApstraktniDomenskiObjekat ado) throws Exception {
        Racun r = (Racun) ado;

        if (racunID != null) {
            r.setIdRacun(racunID.intValue());
        }

        r.setFizio(fizioterapeut);
        r.setPacijent(pacijent);


        lista = (ArrayList<Racun>) (ArrayList<?>) DBBroker.getInstance().selectCustom(r);


        for (Racun racun : lista) {
            StavkaRacuna stavka = new StavkaRacuna();
            stavka.setRacun(racun);

            ArrayList<StavkaRacuna> stavke = (ArrayList<StavkaRacuna>) (ArrayList<?>) DBBroker.getInstance().select(stavka);

            racun.setStavke(stavke);
        }


        if (tretman != null) {
            ArrayList<Racun> filtrirano = new ArrayList<>();
            for (Racun racun : lista) {
                boolean imaTretman = false;
                for (StavkaRacuna sr : racun.getStavke()) {
                    if (sr.getTretman().getIdTretman() == tretman.getIdTretman()) {
                        imaTretman = true;
                        break;
                    }
                }
                if (imaTretman) {
                    filtrirano.add(racun);
                }
            }
            lista = filtrirano; 
        }
    }

    public ArrayList<Racun> getLista() {
        return lista;
    }

}
