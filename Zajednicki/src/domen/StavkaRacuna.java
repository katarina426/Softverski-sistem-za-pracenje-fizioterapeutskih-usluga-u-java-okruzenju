/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Katarina
 */
public class StavkaRacuna implements Serializable, ApstraktniDomenskiObjekat {

    private Racun racun;
    private int rBr;
    private double iznos;
    private Tretman tretman;

    public StavkaRacuna() {
    }

    public StavkaRacuna(Racun racun, int rBr, double iznos, Tretman tretman) {
        this.racun = racun;
        this.rBr = rBr;
        this.iznos = iznos;
        this.tretman = tretman;
    }

    public Tretman getTretman() {
        return tretman;
    }

    public void setTretman(Tretman tretman) {
        this.tretman = tretman;
    }

    public Racun getRacun() {
        return racun;
    }

    public void setRacun(Racun racun) {
        this.racun = racun;
    }

    public int getrBr() {
        return rBr;
    }

    public void setrBr(int rBr) {
        this.rBr = rBr;
    }

    
    public double getIznos() {
        return iznos;
    }

    public void setIznos(double iznos) {
        this.iznos = iznos;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final StavkaRacuna other = (StavkaRacuna) obj;
        if (this.rBr != other.rBr) {
            return false;
        }
        return Objects.equals(this.racun, other.racun);
    }

    @Override
    public String toString() {
        return "StavkaRacuna:" + "racun=" + racun + ", rBr=" + rBr +", iznos=" + iznos ;
    }

    @Override
    public String vratiNazivTabele() {
        return " stavka_racuna ";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        ArrayList<ApstraktniDomenskiObjekat> lista = new ArrayList<>();

        while (rs.next()) {
            TipPacijenta tp = new TipPacijenta(rs.getInt("idTipPacijenta"), rs.getString("nazivTipa"));
            Pacijent p = new Pacijent(rs.getInt("idPacijent"), rs.getString("gmailPacijent"), rs.getString("telefonPacijent"), rs.getString("imeIPrezimePacijent"), tp, rs.getInt("godinePacijent"));

            int idFizioterapeut = rs.getInt("idFizioterapeut");
            String imeIPrezime = rs.getString("imeIPrezime");
            int radniStaz = rs.getInt("radniStaz");
            String emailFizioterapeut = rs.getString("emailFizioterapeut");
            String sifra=rs.getString("sifra");
            Fizioterapeut f = new Fizioterapeut(idFizioterapeut, imeIPrezime, radniStaz, emailFizioterapeut,sifra);

            Racun r = new Racun(rs.getInt("r.idRacun"), rs.getTimestamp("r.datumIzdavanja"), rs.getDouble("r.ukupanIznos"), p, f, new ArrayList<>());

            int idTretman = rs.getInt("idTretman");
            String tipTretmana = rs.getString("tipTretmana");
            String nazivTretmana = rs.getString("nazivTretmana");
            String opis = rs.getString("opis");
            double cena = rs.getDouble("cena");

            Tretman t = new Tretman(idTretman, tipTretmana, nazivTretmana, opis, cena);

            StavkaRacuna sr = new StavkaRacuna(r, rs.getInt("rb"), rs.getDouble("iznos"), t);

            lista.add(sr);
        }
        rs.close();
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return " (idRacun, rb, iznos, idTretman) ";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return racun.getIdRacun()+", "+rBr + ", " + iznos + ", " + tretman.getIdTretman();
    }

  

    @Override
    public String vratiVrednostiZaIzmenu() {
        return  " iznos=" + iznos + ", idTretman=" + tretman.getIdTretman();
    }

    @Override
    public String join() {
        return " JOIN racun r ON (r.idRacun = sr.idRacun) "
                + " JOIN fizioterapeut f ON (f.idFizioterapeut = r.idFizioterapeut) "
                + " JOIN pacijent p ON (p.idPacijent = r.idPacijent) "
                + " JOIN tip_pacijenta tp ON (tp.idTipPacijenta = p.idTipPacijenta) "
                + " JOIN tretman t ON (t.idTretman = sr.idTretman) ";
    }

    @Override
    public String alijas() {
        return " sr ";
    }

    @Override
    public String uslovZaSelect() {
        return " WHERE sr.idRacun = " + racun.getIdRacun();
    }

    @Override
    public String uslov() {
        return "idRacun = " + racun.getIdRacun()+ " AND rb="+rBr;
    }

}
