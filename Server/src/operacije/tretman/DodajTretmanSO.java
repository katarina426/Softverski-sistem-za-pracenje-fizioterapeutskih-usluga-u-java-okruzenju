/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.tretman;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Tretman;
import java.util.ArrayList;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Katarina
 */
public class DodajTretmanSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void validacija(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Tretman)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Tretman!");
        }

        Tretman t = (Tretman) ado;

        if (t.getCena() < 0) {
            throw new Exception("Cena tretmana mora da bude veca od 0!");
        }
        ArrayList<Tretman> tretmani = (ArrayList<Tretman>) (ArrayList<?>) DBBroker.getInstance().select(ado);
        
        for (Tretman tret : tretmani) {

            if (tret.getNazivTretman().equals(t.getNazivTretman())) {
                throw new Exception("Vec postoji tretman sa tim nazivom!");
            }
        }
        
    }

    @Override
    protected void izvrsi(ApstraktniDomenskiObjekat ado) throws Exception {
        DBBroker.getInstance().insert(ado);
    }

}
