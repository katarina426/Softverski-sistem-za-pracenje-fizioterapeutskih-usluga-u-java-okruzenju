/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroler;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Fizioterapeut;
import domen.Pacijent;
import domen.Racun;
import domen.TipPacijenta;
import domen.Tretman;
import java.util.ArrayList;
import operacije.Fizioterapeut.LoginSO;
import operacije.Fizioterapeut.VratiSveFizioterapeutSO;
import operacije.pacijent.AzurirajPacijentSO;
import operacije.pacijent.DodajPacijentaSO;
import operacije.pacijent.ObrisiPacijentaSO;
import operacije.pacijent.PretraziPacijenteSO;
import operacije.pacijent.VratiSvePacijenteSO;
import operacije.racun.DodajRacunSO;
import operacije.racun.IzmeniRacunSO;
import operacije.racun.PretraziRacunSO;
import operacije.racun.VratiSveRacunSO;
import operacije.tipPacijenta.VratiSveTipPacijentaSO;
import operacije.tretman.DodajTretmanSO;
import operacije.tretman.VratiSveTretmanSO;

/**
 *
 * @author Katarina
 */
public class ServerKontroler {

    private DBBroker dbb;
    private static ServerKontroler instance;
    private ArrayList<Fizioterapeut> ulogovaniFizioterapeuts = new ArrayList<>();

    public static ServerKontroler getInstance() {
        if (instance == null) {
            instance = new ServerKontroler();
        }
        return instance;
    }

    public ServerKontroler() {
        dbb = DBBroker.getInstance();
    }

    public ArrayList<Fizioterapeut> getUlogovaniFizioterapeuts() {
        return ulogovaniFizioterapeuts;
    }

    public void setUlogovaniFizioterapeuts(ArrayList<Fizioterapeut> ulogovaniFizioterapeuts) {
        this.ulogovaniFizioterapeuts = ulogovaniFizioterapeuts;
    }

    public Fizioterapeut login(Fizioterapeut fiz) throws Exception {
        LoginSO so = new LoginSO();
        so.templateExecute(fiz);

        return so.getUlogovani();
    }

    public void dodajPacijent(Pacijent pacijent) throws Exception {
        (new DodajPacijentaSO()).templateExecute(pacijent);
    }

    public void obrisiPacijent(Pacijent pacijent) throws Exception {
        (new ObrisiPacijentaSO()).templateExecute(pacijent);
    }

    public void azurirajPacijent(Pacijent pacijent) throws Exception {
        (new AzurirajPacijentSO()).templateExecute(pacijent);
    }

    public ArrayList<Pacijent> vrariSvePacijent() throws Exception {
        VratiSvePacijenteSO so = new VratiSvePacijenteSO();
        so.templateExecute(new Pacijent());
        return so.getLista();
    }

    public void dodajRacun(Racun racun) throws Exception {
        (new DodajRacunSO()).templateExecute(racun);
    }

    public ArrayList<Racun> vratiSveRacun(Pacijent p) throws Exception {
        VratiSveRacunSO so = new VratiSveRacunSO();
        
        Racun r = new Racun();
        r.setPacijent(p);
        
        so.templateExecute(r);
        return so.getLista();
    }

    public Object vratiSveFizioterapeut() throws Exception {
        VratiSveFizioterapeutSO so = new VratiSveFizioterapeutSO();
        so.templateExecute(new Fizioterapeut());
        return so.getLista();
    }

    public ArrayList<TipPacijenta> vratiSveTipPacijenta() throws Exception {
        VratiSveTipPacijentaSO so = new VratiSveTipPacijentaSO();
        so.templateExecute(new TipPacijenta());
        return so.getLista();
    }

    public void logout(Fizioterapeut ulogovani) {
        ulogovaniFizioterapeuts.remove(ulogovani);
    }

    public ArrayList<Pacijent> pretraziPacijenti(Pacijent pacijent, TipPacijenta tipPacijenta) throws Exception {
        PretraziPacijenteSO so = new PretraziPacijenteSO(tipPacijenta, pacijent);
        so.templateExecute(new Pacijent());
        return so.getLista();
    }

    public void dodajTretman(Tretman tretman) throws Exception {
        (new DodajTretmanSO()).templateExecute(tretman);
    }

    public ArrayList<Tretman> vratiSveTretman() throws Exception {
        VratiSveTretmanSO so = new VratiSveTretmanSO();
        so.templateExecute(new Tretman());
        return so.getLista();
    }

    public ArrayList<Racun> pretraziRacuni(Long racunID, Fizioterapeut fizioterapeut, Pacijent pacijent, Tretman tretman) throws Exception {
        PretraziRacunSO so = new PretraziRacunSO(racunID, fizioterapeut, pacijent, tretman);
        so.templateExecute(new Racun());
        return so.getLista();
    }

    public void azurirajRacun(Racun racun) throws Exception {
        (new IzmeniRacunSO()).templateExecute(racun);
    }

}
