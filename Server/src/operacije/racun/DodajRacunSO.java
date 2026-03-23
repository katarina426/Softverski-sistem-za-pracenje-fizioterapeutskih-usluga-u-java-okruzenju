/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.racun;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import domen.Racun;
import domen.StavkaRacuna;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Katarina
 */
public class DodajRacunSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void validacija(ApstraktniDomenskiObjekat ado) throws Exception {
        if (!(ado instanceof Racun)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Racun!");
        }

        Racun r = (Racun) ado;

        if (r.getStavke().isEmpty()) {
            throw new Exception("Racun mora imati barem jednu stavku!");
        }
        System.out.println(r.getPacijent().getImeIPrezimePacijent());
    }

    @Override
    protected void izvrsi(ApstraktniDomenskiObjekat ado) throws Exception {
        
        PreparedStatement ps = DBBroker.getInstance().insert(ado);
       
        ResultSet kljuc = ps.getGeneratedKeys();
        kljuc.next();
        int idRacun=kljuc.getInt(1);
        
        Racun noviRacun = (Racun) ado;
        noviRacun.setIdRacun(idRacun);
        
        System.out.println(noviRacun.getPacijent().getImeIPrezimePacijent());
        
        for (StavkaRacuna stavkaRacuna : noviRacun.getStavke()) {
            stavkaRacuna.setRacun(noviRacun);
            DBBroker.getInstance().insert(stavkaRacuna);
        }
        
    }
    
}
