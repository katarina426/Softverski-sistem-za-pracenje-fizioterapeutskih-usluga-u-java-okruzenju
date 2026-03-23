/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.racun;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Racun;
import domen.StavkaRacuna;
import java.util.ArrayList;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Katarina
 */
public class VratiSveRacunSO extends ApstraktnaGenerickaOperacija {

    private ArrayList<Racun> lista;

    @Override
    protected void validacija(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Racun)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Racun!");
        }
    }

    @Override
    protected void izvrsi(ApstraktniDomenskiObjekat ado) throws Exception {
        ArrayList<ApstraktniDomenskiObjekat> racuni = (ArrayList<ApstraktniDomenskiObjekat>) DBBroker.getInstance().select(ado);
        lista = (ArrayList<Racun>) (ArrayList<?>) racuni;

        for (Racun racun : lista) {

            StavkaRacuna stavkaRacuna = new StavkaRacuna();
            stavkaRacuna.setRacun(racun);

            ArrayList<StavkaRacuna> stavkeTrenutnogRacuna= (ArrayList<StavkaRacuna>) (ArrayList<?>) DBBroker.getInstance().select(stavkaRacuna);

            racun.setStavke(stavkeTrenutnogRacuna);
        }
    }
    public ArrayList<Racun> getLista() {
        return lista;
    }

}
