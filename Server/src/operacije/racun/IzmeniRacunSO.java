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
import java.util.HashMap;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Katarina
 */
public class IzmeniRacunSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void validacija(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Racun)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Racun!");
        }
        Racun r = (Racun) ado;

        if (r.getStavke().isEmpty()) {
            throw new Exception("Racun mora imati barem jednu stavku!");
        }
    }

    @Override
    protected void izvrsi(ApstraktniDomenskiObjekat ado) throws Exception {
        Racun racun = (Racun) ado;

        for (StavkaRacuna sr : racun.getStavke()) {
            sr.setRacun(racun);
        }

        DBBroker.getInstance().update(racun);

        //uzimam stare stavke iz baze
        ArrayList<StavkaRacuna> stareStavke = (ArrayList<StavkaRacuna>) (ArrayList<?>) DBBroker.getInstance().select(new StavkaRacuna(racun, 0, 0, null));

        //proveravam koje stavke postoje u novom izmenjenom racunu samo na formi
        for (StavkaRacuna stara : stareStavke) {

            boolean postoji = false;

            for (StavkaRacuna nova : racun.getStavke()) {
                if (stara.getrBr() == nova.getrBr()) {
                    postoji = true;
                    break;
                }
            }
//ovo znaci da ne postoji i da ta neka stavka ne postoji tj da je izbrisana na formi a je brisem u bazi
            if (!postoji) {
                DBBroker.getInstance().delete(stara);
            }
        }
        
        //proveram da li je nova stavka vec na racunu
        for (StavkaRacuna nova : racun.getStavke()) {
            boolean postoji = false;
            for (StavkaRacuna stara : stareStavke) {
                if (nova.getrBr() == stara.getrBr()) {
                    postoji = true;
                    break;
                }
            }

            nova.setRacun(racun);

            if (nova.getrBr() <= 0) {
                throw new Exception("Stavka racuna nema redni broj!");
            }

            if (nova.getIznos() <= 0) {
                throw new Exception("Stavka racuna nema iznos!");
            }

            if (nova.getTretman() == null) {
                throw new Exception("Stavka racuna nema tretman!");
            }

            if (postoji) {
                DBBroker.getInstance().update(nova);
            } else {
                DBBroker.getInstance().insert(nova);
            }
        }

    }
}
