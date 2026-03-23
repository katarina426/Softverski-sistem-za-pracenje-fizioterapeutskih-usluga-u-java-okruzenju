/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Katarina
 */
public class Racun implements Serializable, ApstraktniDomenskiObjekat {

    private int idRacun;
    private Date datumIzdavanja;
    private double ukupanIznos;
    private Pacijent pacijent;
    private Fizioterapeut fizio;
    private List<StavkaRacuna> stavke;

    public Racun() {
    }

    public Racun(int idRacun, Date datumIzdavanja, double ukupanIznos, Pacijent pacijent, Fizioterapeut fizio, ArrayList<StavkaRacuna> stavke) {
        this.idRacun = idRacun;
        this.datumIzdavanja = datumIzdavanja;
        this.ukupanIznos = ukupanIznos;
        this.pacijent = pacijent;
        this.fizio = fizio;
        if (stavke != null) {
            this.stavke = stavke;
        }
    }

    public Pacijent getPacijent() {
        return pacijent;
    }

    public void setPacijent(Pacijent pacijent) {
        this.pacijent = pacijent;
    }

    public Fizioterapeut getFizio() {
        return fizio;
    }

    public void setFizio(Fizioterapeut fizio) {
        this.fizio = fizio;
    }

    public int getIdRacun() {
        return idRacun;
    }

    public void setIdRacun(int idRacun) {
        this.idRacun = idRacun;
    }

    public Date getDatumIzdavanja() {
        return datumIzdavanja;
    }

    public void setDatumIzdavanja(Date datumIzdavanja) {
        this.datumIzdavanja = datumIzdavanja;
    }

    public List<StavkaRacuna> getStavke() {
        return stavke;
    }

    public void setStavke(List<StavkaRacuna> stavke) {
        this.stavke = stavke;
    }

    public double getUkupanIznos() {
        return ukupanIznos;
    }

    public void setUkupanIznos(double ukupanIznos) {
        this.ukupanIznos = ukupanIznos;
    }

    @Override
    public int hashCode() {
        int hash = 3;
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
        final Racun other = (Racun) obj;
        if (this.idRacun != other.idRacun) {
            return false;
        }
        return Objects.equals(this.datumIzdavanja, other.datumIzdavanja);
    }

    @Override
    public String toString() {
        return "Racun:" + "idRacun=" + idRacun + ", datumIzdavanja=" + datumIzdavanja + ", ukupanIznos=" + ukupanIznos;
    }

    @Override
    public String vratiNazivTabele() {
        return " racun ";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        ArrayList<ApstraktniDomenskiObjekat> lista = new ArrayList<>();

        while (rs.next()) {
            int idR = rs.getInt("idRacun");
            Racun racun = null;

            
            for (ApstraktniDomenskiObjekat ado : lista) {
                Racun r = (Racun) ado;
                if (r.getIdRacun() == idR) {
                    racun = r;
                    break;
                }
            }
            
            if (racun == null) {
                TipPacijenta tp = new TipPacijenta(rs.getInt("idTipPacijenta"), rs.getString("nazivTipa"));
                Pacijent p = new Pacijent(rs.getInt("idPacijent"), rs.getString("gmailPacijent"),
                        rs.getString("telefonPacijent"), rs.getString("imeIPrezimePacijent"), tp, rs.getInt("godinePacijent"));

                Fizioterapeut f = new Fizioterapeut(rs.getInt("idFizioterapeut"), rs.getString("imeIPrezime"),
                        rs.getInt("radniStaz"), rs.getString("emailFizioterapeut"), rs.getString("sifra"));

                racun = new Racun(idR, rs.getTimestamp("datumIzdavanja"), rs.getDouble("ukupanIznos"), p, f, new ArrayList<>());
                lista.add(racun);
            }

            int rb = rs.getInt("rb");
            if (!rs.wasNull()) {
                Tretman t = new Tretman(rs.getInt("idTretman"), rs.getString("tipTretmana"),
                        rs.getString("nazivTretmana"), rs.getString("opis"), rs.getDouble("cena"));
                StavkaRacuna sr = new StavkaRacuna(racun, rb, rs.getDouble("iznos"), t);
                racun.getStavke().add(sr);
            }
        }

        rs.close();
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return " (datumIzdavanja, ukupanIznos, idPacijent, idFizioterapeut) ";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String datum = sdf.format(datumIzdavanja);
        return "'" + datum + "', " + ukupanIznos + ", " + pacijent.getIdPacijent() + ", " + fizio.getIdFizioterapeut();
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String datum = sdf.format(datumIzdavanja);
        return "datumIzdavanja='" + datum + "', ukupanIznos=" + ukupanIznos + ", idPacijent=" + pacijent.getIdPacijent() + ", idFizioterapeut=" + fizio.getIdFizioterapeut();
    }

    @Override
    public String join() {
        return " JOIN fizioterapeut f ON f.idFizioterapeut = r.idFizioterapeut "
                + "JOIN pacijent p ON p.idPacijent = r.idPacijent "
                + "JOIN tip_pacijenta tp ON tp.idTipPacijenta = p.idTipPacijenta "
                + "LEFT JOIN stavka_racuna sr ON sr.idRacun = r.idRacun "
                + "LEFT JOIN tretman t ON t.idTretman = sr.idTretman ";
    }

    @Override
    public String alijas() {
        return " r ";
    }

    @Override
    public String uslovZaSelect() {
        String uslov = "";
        boolean imaUslov = false;

        if (idRacun > 0) {
            uslov += " WHERE r.idRacun=" + idRacun;
            imaUslov = true;
        }
//        if (tretman != null) {
//            uslov += (imaUslov ? " AND " : " WHERE ")
//                    + "t.idTretman=" + tretman.getIdTretman();
//            imaUslov = true;
//        }

        if (pacijent != null) {
            uslov += (imaUslov ? " AND " : " WHERE ")
                    + "p.idPacijent=" + pacijent.getIdPacijent();
            imaUslov = true;
        }

        if (fizio != null) {
            uslov += (imaUslov ? " AND " : " WHERE ")
                    + "r.idFizioterapeut=" + fizio.getIdFizioterapeut();
            imaUslov = true;
        }

        return uslov + " ORDER BY r.idRacun ASC";

    }

    @Override
    public String uslov() {
        return " idRacun=" + idRacun;
    }

}
