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
public class AzurirajPacijentSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void validacija(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Pacijent)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Pacijent!");
        }
        Pacijent p = (Pacijent) ado;
        String emailRegex = "^[a-zA-Z0-9._%+-]+@(gmail|yahoo|hotmail|klinika)\\.(rs|com)$";
        if (!p.getGmailPacijent().matches(emailRegex)) {
            throw new Exception("Email adresa nije u ispravnom formatu!");
        }
        String telefonRegex = "^06\\d{7,8}$";
        if (!p.getTelefonPacijent().matches(telefonRegex)) {
            throw new Exception("Telefon mora biti u ispravnom formatu");
        }

        ArrayList<Pacijent> pacijenti = (ArrayList<Pacijent>) (ArrayList<?>) DBBroker.getInstance().select(ado);

        for (Pacijent pacijent : pacijenti) {
            if (pacijent.getIdPacijent() != p.getIdPacijent()) {
                if (pacijent.getGmailPacijent().equals(p.getGmailPacijent())) {
                    throw new Exception("Vec postoji pacijent sa tim emailom!");
                }
                if (pacijent.getTelefonPacijent().equals(p.getTelefonPacijent())) {
                    throw new Exception("Vec postoji pacijent sa tim telefonom!");
                }
            }
        }
        
    }

    @Override
    protected void izvrsi(ApstraktniDomenskiObjekat ado) throws Exception {
        DBBroker.getInstance().update(ado);
    }

}
