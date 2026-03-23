/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Katarina
 */
public class TipPacijenta implements Serializable, ApstraktniDomenskiObjekat {

    private int idTipPacijenta;
    private String nazivTipa;

    public TipPacijenta() {
    }

    public TipPacijenta(int idTipPacijenta, String nazivTipa) {
        this.idTipPacijenta = idTipPacijenta;
        this.nazivTipa = nazivTipa;
    }

    public int getIdTipPacijenta() {
        return idTipPacijenta;
    }

    public void setIdTipPacijenta(int idTipPacijenta) {
        this.idTipPacijenta = idTipPacijenta;
    }

    public String getNazivTipa() {
        return nazivTipa;
    }

    public void setNazivTipa(String nazivTipa) {
        this.nazivTipa = nazivTipa;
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
        final TipPacijenta other = (TipPacijenta) obj;
        return this.idTipPacijenta == other.idTipPacijenta;
    }

    @Override
    public String toString() {
        return nazivTipa;
    }

    @Override
    public String vratiNazivTabele() {
        return "tip_pacijenta";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            int idTipPacijenta = rs.getInt("idTipPacijenta");
            String nazivTipa = rs.getString("nazivTipa");
            TipPacijenta tp = new TipPacijenta(idTipPacijenta, nazivTipa);
            lista.add(tp);
        }
        rs.close();
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "nazivTipa";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'" + nazivTipa + "'";
    }
    @Override
    public String vratiVrednostiZaIzmenu() {
        return "nazivTipa='" + nazivTipa + "'";
    }

    @Override
    public String join() {
        return "";
    }

    @Override
    public String alijas() {
        return " tp ";
    }

    @Override
    public String uslovZaSelect() {
        return "";
    }

    @Override
    public String uslov() {
        return " idTipPaciijenta="+idTipPacijenta;
    }

}
