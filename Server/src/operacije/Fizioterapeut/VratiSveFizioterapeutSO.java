/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.Fizioterapeut;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Fizioterapeut;
import java.util.ArrayList;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Katarina
 */
public class VratiSveFizioterapeutSO extends ApstraktnaGenerickaOperacija {

    private ArrayList<Fizioterapeut> lista;

    @Override
    protected void validacija(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Fizioterapeut)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Fizioterapeut!");
        }
    }

    @Override
    protected void izvrsi(ApstraktniDomenskiObjekat ado) throws Exception {
        ArrayList<ApstraktniDomenskiObjekat> fizio = (ArrayList<ApstraktniDomenskiObjekat>) DBBroker.getInstance().select(ado);
        lista = (ArrayList<Fizioterapeut>) (ArrayList<?>) fizio;
    }

    public Object getLista() {
        return lista;
    }

}
