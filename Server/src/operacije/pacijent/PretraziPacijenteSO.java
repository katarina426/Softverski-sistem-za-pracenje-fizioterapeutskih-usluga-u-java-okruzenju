/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.pacijent;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Pacijent;
import domen.TipPacijenta;
import java.util.ArrayList;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Katarina
 */
public class PretraziPacijenteSO extends ApstraktnaGenerickaOperacija {

    private TipPacijenta tip;
    private Pacijent pacijent;
    private ArrayList<Pacijent> lista;

    public PretraziPacijenteSO(TipPacijenta tip, Pacijent pacijent) {
        this.tip = tip;
        this.pacijent = pacijent;
    }

    @Override
    protected void validacija(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Pacijent)) {
            throw new Exception("Prosleđeni objekat nije instanca klase Pacijent!");
        }
    }

    @Override
    protected void izvrsi(ApstraktniDomenskiObjekat ado) throws Exception {
        Pacijent p = (Pacijent) ado;

        if (pacijent != null) {
            p.setIdPacijent(pacijent.getIdPacijent());
            p.setImeIPrezimePacijent(pacijent.getImeIPrezimePacijent());
        }

        if (tip != null) {
            p.setTip(tip);
        }

        lista = (ArrayList<Pacijent>) (ArrayList<?>) DBBroker.getInstance().selectCustom(p);
    }

    public ArrayList<Pacijent> getLista() {
        return lista;
    }

}
