/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.pacijent;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Pacijent;
import java.util.ArrayList;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Katarina
 */
public class VratiSvePacijenteSO extends ApstraktnaGenerickaOperacija {

    private ArrayList<Pacijent> lista;

    @Override
    protected void validacija(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Pacijent)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Pacijent!");
        }
    }

    @Override
    protected void izvrsi(ApstraktniDomenskiObjekat ado) throws Exception {
        ArrayList<ApstraktniDomenskiObjekat> pacijenti = (ArrayList<ApstraktniDomenskiObjekat>) DBBroker.getInstance().select(ado);
        lista = (ArrayList<Pacijent>) (ArrayList<?>) pacijenti;
    }

    public ArrayList<Pacijent> getLista() {
        return lista;
    }

}
