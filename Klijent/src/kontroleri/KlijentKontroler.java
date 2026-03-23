/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroleri;

import domen.Fizioterapeut;
import domen.Pacijent;
import domen.Racun;
import domen.TipPacijenta;
import domen.Tretman;
import java.util.ArrayList;
import komunikacija.Odgovor;
import komunikacija.Operacija;
import komunikacija.Posiljalac;
import komunikacija.Primalac;
import komunikacija.Zahtev;
import sesija.Sesija;

/**
 *
 * @author Katarina
 */
public class KlijentKontroler {

    private static KlijentKontroler instance;

    private KlijentKontroler() {
    }

    public static KlijentKontroler getInstance() {
        if (instance == null) {
            instance = new KlijentKontroler();
        }
        return instance;
    }

    private Object posaljiZahtev(Operacija operacija, Object param) throws Exception {
        Zahtev zahtev = new Zahtev(operacija, param);

        Posiljalac posiljalac = new Posiljalac(Sesija.getInstance().getSoket());
        posiljalac.posalji(zahtev);

        Primalac primalac = new Primalac(Sesija.getInstance().getSoket());
        Odgovor odgovor = (Odgovor) primalac.primi();

        if (odgovor.getException() != null) {
            throw odgovor.getException();
        }

        return odgovor.getParam();
    }

    public Fizioterapeut login(Fizioterapeut ulogovani) throws Exception {
        return (Fizioterapeut) posaljiZahtev(Operacija.LOGIN, ulogovani);
    }

    public void logout(Fizioterapeut ulogovani) throws Exception {
        posaljiZahtev(Operacija.LOGOUT, ulogovani);
    }

    public void dodajPacijent(Pacijent pacijent) throws Exception {
        posaljiZahtev(Operacija.DODAJ_PACIJENT, pacijent);
    }

    public void dodajRacun(Racun racun) throws Exception {
        posaljiZahtev(Operacija.DODAJ_RACUN, racun);
    }

    public void dodajTretman(Tretman tretman) throws Exception {
        posaljiZahtev(Operacija.DODAJ_TRETMAN, tretman);
    }

    public void obrisiPacijent(Pacijent pacijent) throws Exception {
        posaljiZahtev(Operacija.OBRISI_PACIJENT, pacijent);
    }


    public void azurirajPacijent(Pacijent pacijent) throws Exception {
        posaljiZahtev(Operacija.AZURIRAJ_PACIJENT, pacijent);
    }


    public ArrayList<Pacijent> vratiSvePacijent() throws Exception {
        return (ArrayList<Pacijent>) posaljiZahtev(Operacija.VRATI_SVE_PACIJENT, null);
    }

    public ArrayList<Racun> vratiSveRacun(Pacijent pacijent) throws Exception {
        return (ArrayList<Racun>) posaljiZahtev(Operacija.VRATI_SVE_RACUN, pacijent);
    }

    public ArrayList<TipPacijenta> vratiSveTipPacijenta() throws Exception {
        return (ArrayList<TipPacijenta>) posaljiZahtev(Operacija.VRATI_SVE_TIP_OSOBE, null);
    }

    public ArrayList<Tretman> vratiSveTretman() throws Exception {
        return (ArrayList<Tretman>) posaljiZahtev(Operacija.VRATI_SVE_TRETMAN, null);
    }

    public void azurirajRacun(Racun r) throws Exception {
        posaljiZahtev(Operacija.AZURIRAJ_RACUN, r);
    }

    public ArrayList<Fizioterapeut> vratiSveFizioterapeut() throws Exception {
        return (ArrayList<Fizioterapeut>) posaljiZahtev(Operacija.VRATI_SVE_FIZIOTERAPEUT, null);
    }

    public ArrayList<Racun> pretraziRacuni(Long racunID, Fizioterapeut fizioterapeut,Pacijent pacijent, Tretman tretman) throws Exception {
        Object[] params = {racunID, fizioterapeut, pacijent, tretman};
        return (ArrayList<Racun>) posaljiZahtev(Operacija.PRETRAZI_RACUNI, params);
    }

    public ArrayList<Pacijent> pretraziPacijenti(Pacijent pacijent, TipPacijenta TipPacijenta) throws Exception {
        Object[] params1 = {pacijent, TipPacijenta};
        return (ArrayList<Pacijent>) posaljiZahtev(Operacija.PRETRAZI_PACIJENT, params1);

    }

}
