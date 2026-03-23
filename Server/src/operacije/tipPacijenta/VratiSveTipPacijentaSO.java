/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.tipPacijenta;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Pacijent;
import domen.TipPacijenta;
import java.util.ArrayList;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Katarina
 */
public class VratiSveTipPacijentaSO extends ApstraktnaGenerickaOperacija {
    private ArrayList<TipPacijenta> lista;

    @Override
    protected void validacija(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof TipPacijenta)) {
            throw new Exception("Prosledjeni objekat nije instanca klase TipPacijenta!");
        }
    }

    @Override
    protected void izvrsi(ApstraktniDomenskiObjekat ado) throws Exception {
        List<ApstraktniDomenskiObjekat> pacijenti=  DBBroker.getInstance().select(ado);
        lista=(ArrayList<TipPacijenta>) (ArrayList<?>) pacijenti;
    }

    public ArrayList<TipPacijenta> getLista() {
        return lista;
    }

    public void setLista(ArrayList<TipPacijenta> lista) {
        this.lista = lista;
    }
    
    
    
}
