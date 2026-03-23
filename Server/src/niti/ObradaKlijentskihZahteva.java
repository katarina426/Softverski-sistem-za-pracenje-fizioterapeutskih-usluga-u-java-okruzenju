/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package niti;

import domen.Fizioterapeut;
import domen.Pacijent;
import domen.Racun;
import domen.TipPacijenta;
import domen.Tretman;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import komunikacija.Odgovor;
import komunikacija.Operacija;
import komunikacija.Posiljalac;
import komunikacija.Primalac;
import komunikacija.Zahtev;
import kontroler.ServerKontroler;

/**
 *
 * @author Katarina
 */
public class ObradaKlijentskihZahteva extends Thread {

    Socket soket;
    Primalac primalac;
    Posiljalac posiljalac;
    boolean kraj = false;

    public ObradaKlijentskihZahteva(Socket soket) {
        this.soket = soket;
        posiljalac = new Posiljalac(soket);
        primalac = new Primalac(soket);
    }

    @Override
    public void run() {
        while (!kraj) {
            try {
                Zahtev zahtev = (Zahtev) primalac.primi();
                Odgovor odgovor = new Odgovor();
                switch (zahtev.getOpeacija()) {

                    case LOGIN:
                        Fizioterapeut zap = (Fizioterapeut) zahtev.getParam();
                        Fizioterapeut ulogovani = ServerKontroler.getInstance().login(zap);
                        odgovor.setParam(ulogovani);
                        break;
                    case LOGOUT:
                        Fizioterapeut ulogovan = (Fizioterapeut) zahtev.getParam();
                        ServerKontroler.getInstance().logout(ulogovan);
                        kraj = true;
                        System.out.println("Klijent se izlogovao");
                        break;
                    case DODAJ_PACIJENT:
                        ServerKontroler.getInstance().dodajPacijent((Pacijent) zahtev.getParam());
                        break;
                    case DODAJ_TRETMAN:
                        ServerKontroler.getInstance().dodajTretman((Tretman) zahtev.getParam());
                        break;
                    case OBRISI_PACIJENT:
                        ServerKontroler.getInstance().obrisiPacijent((Pacijent) zahtev.getParam());
                        break;

                    case AZURIRAJ_PACIJENT:
                        ServerKontroler.getInstance().azurirajPacijent((Pacijent) zahtev.getParam());
                        break;
                    case AZURIRAJ_RACUN:
                        ServerKontroler.getInstance().azurirajRacun((Racun) zahtev.getParam());
                        break;
                    case VRATI_SVE_PACIJENT:
                        ServerKontroler.getInstance().vrariSvePacijent();
                        odgovor.setParam(ServerKontroler.getInstance().vrariSvePacijent());
                        break;
                    case DODAJ_RACUN:
                        ServerKontroler.getInstance().dodajRacun((Racun) zahtev.getParam());
                        break;

                    case VRATI_SVE_RACUN:
                        Pacijent p = (Pacijent) zahtev.getParam();
                        odgovor.setParam(ServerKontroler.getInstance().vratiSveRacun(p));
                        break;

                    case VRATI_SVE_FIZIOTERAPEUT:
                        odgovor.setParam(ServerKontroler.getInstance().vratiSveFizioterapeut());
                        break;
                    case VRATI_SVE_TIP_OSOBE:
                        odgovor.setParam(ServerKontroler.getInstance().vratiSveTipPacijenta());
                        break;
                    case VRATI_SVE_TRETMAN:
                        odgovor.setParam(ServerKontroler.getInstance().vratiSveTretman());
                        break;
                    case PRETRAZI_PACIJENT:
                        Object[] paramsPacijenti = (Object[]) zahtev.getParam();
                        Pacijent pacijent2 = (Pacijent) paramsPacijenti[0];
                        TipPacijenta kategorijaOsobe = (TipPacijenta) paramsPacijenti[1];
                        ArrayList<Pacijent> filtriraniPacijenti = ServerKontroler.getInstance().pretraziPacijenti(pacijent2, kategorijaOsobe);
                        odgovor.setParam(filtriraniPacijenti);
                        break;
                    case PRETRAZI_RACUNI:
                        Object[] params = (Object[]) zahtev.getParam();

                        Long racunID = (Long) params[0];
                        Fizioterapeut fizioterapeut = (Fizioterapeut) params[1];
                        Pacijent pacijent = (Pacijent) params[2];
                        Tretman tretman = (Tretman) params[3];
                        ArrayList<Racun> listaRacuna = ServerKontroler.getInstance().pretraziRacuni(racunID, fizioterapeut, pacijent, tretman);

                        odgovor.setParam(listaRacuna);
                        break;
                    default:
                        System.out.println("OPERACIJA NE POSTOJI");
                }
                posiljalac.posalji(odgovor);
            } catch (Exception ex) {
                try {
                    Odgovor odgovor = new Odgovor();
                    odgovor.setException(ex);
                    posiljalac.posalji(odgovor);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void prekini() {
        kraj = true;
        try {
            soket.close();
        } catch (IOException ex) {
            System.getLogger(ObradaKlijentskihZahteva.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        interrupt();
    }

}
