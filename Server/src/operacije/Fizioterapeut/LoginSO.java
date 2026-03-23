/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.Fizioterapeut;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Fizioterapeut;
import java.util.ArrayList;
import java.util.List;
import kontroler.ServerKontroler;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Katarina
 */
public class LoginSO extends ApstraktnaGenerickaOperacija {

    Fizioterapeut ulogovani;

    public Fizioterapeut getUlogovani() {
        return ulogovani;
    }

    public void setUlogovani(Fizioterapeut ulogovani) {
        this.ulogovani = ulogovani;
    }

    @Override
    protected void validacija(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Fizioterapeut)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Fizioterapeut!");
        }

        Fizioterapeut f = (Fizioterapeut) ado;

        String emailRegex = "^[a-zA-Z0-9._%+-]+@(gmail|yahoo|hotmail|klinika)\\.(rs|com)$";
        if (!f.getEmailFizioterapeut().matches(emailRegex)) {
            throw new Exception("Korisnicko ime i šifra nisu ispravni!");
        }

        for (Fizioterapeut fizio : ServerKontroler.getInstance().getUlogovaniFizioterapeuts()) {
            if (fizio.getEmailFizioterapeut().equals(f.getEmailFizioterapeut())) {
                throw new Exception("Ovaj fizioterapeut je vec ulogovan na sistem!");
            }
        }
    }

    @Override
    protected void izvrsi(ApstraktniDomenskiObjekat ado) throws Exception {
        Fizioterapeut f = (Fizioterapeut) ado;

        ArrayList<Fizioterapeut> listaFiz= (ArrayList<Fizioterapeut>) (ArrayList<?>) DBBroker.getInstance().select(ado);

        for (Fizioterapeut fizio : listaFiz) {
            if (fizio.getEmailFizioterapeut().equals(f.getEmailFizioterapeut()) && fizio.getSifra().equals(f.getSifra())) {
                ulogovani = fizio;
                ServerKontroler.getInstance().getUlogovaniFizioterapeuts().add(fizio);
                return;
            }
        }

        throw new Exception("Ne postoji fizioterapeut sa tim kredencijalima.");

    }

}
