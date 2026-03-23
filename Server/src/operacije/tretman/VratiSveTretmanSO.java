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
public class VratiSveTretmanSO extends ApstraktnaGenerickaOperacija {

    private ArrayList<Tretman> lista;

    @Override
    protected void validacija(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Tretman)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Tretman!");
        }
    }

    @Override
    protected void izvrsi(ApstraktniDomenskiObjekat ado) throws Exception {
        ArrayList<ApstraktniDomenskiObjekat> terapije = (ArrayList<ApstraktniDomenskiObjekat>) DBBroker.getInstance().select(ado);
        lista = (ArrayList<Tretman>) (ArrayList<?>) terapije;
    }

    public ArrayList<Tretman> getLista() {
        return lista;
    }
    
}
