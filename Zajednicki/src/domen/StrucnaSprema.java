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
public class StrucnaSprema implements Serializable,ApstraktniDomenskiObjekat {
    private int idStrucnaSprema;
    private String nazivStrucnaSprema;
    private String nivoStrucnaSprema;

    public StrucnaSprema() {
    }

    public StrucnaSprema(int idStrucnaSprema, String nazivStrucnaSprema, String nivoStrucnaSprema) {
        this.idStrucnaSprema = idStrucnaSprema;
        this.nazivStrucnaSprema = nazivStrucnaSprema;
        this.nivoStrucnaSprema = nivoStrucnaSprema;
    }

    public int getIdStrucnaSprema() {
        return idStrucnaSprema;
    }

    public void setIdStrucnaSprema(int idStrucnaSprema) {
        this.idStrucnaSprema = idStrucnaSprema;
    }

    public String getNazivStrucnaSprema() {
        return nazivStrucnaSprema;
    }

    public void setNazivStrucnaSprema(String nazivStrucnaSprema) {
        this.nazivStrucnaSprema = nazivStrucnaSprema;
    }

    public String getNivoStrucnaSprema() {
        return nivoStrucnaSprema;
    }

    public void setNivoStrucnaSprema(String nivoStrucnaSprema) {
        this.nivoStrucnaSprema = nivoStrucnaSprema;
    }

    @Override
    public int hashCode() {
        int hash = 5;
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
        final StrucnaSprema other = (StrucnaSprema) obj;
        if (this.idStrucnaSprema != other.idStrucnaSprema) {
            return false;
        }
        return Objects.equals(this.nazivStrucnaSprema, other.nazivStrucnaSprema);
    }

    @Override
    public String toString() {
        return "StrucnaSprema{" + "idStrucnaSprema=" + idStrucnaSprema + ", nazivStrucnaSprema=" + nazivStrucnaSprema + ", nivoStrucnaSprema=" + nivoStrucnaSprema + '}';
    }

    @Override
    public String vratiNazivTabele() {
        return "strucna_sprema";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista= new ArrayList<>();
        while(rs.next()){
            int idStrucnaSprema= rs.getInt("idStrucnaSprema");
            String nazivStrucnaSprema= rs.getString("nazivStrucnaSprema");
            String nivoStrucnaSprema= rs.getString("nivoStrucnaSprema");

            StrucnaSprema ss= new StrucnaSprema(idStrucnaSprema, nazivStrucnaSprema, nivoStrucnaSprema);
            lista.add(ss);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return " (nazivStrucnaSprema, nivcoStrucnaSprema) ";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'"+nazivStrucnaSprema+"', '"+nivoStrucnaSprema+"'";
        }


    @Override
    public String vratiVrednostiZaIzmenu() {
        return "nazivStrucnaSprema='"+nazivStrucnaSprema+"', nivoStrucnaSprema='"+nivoStrucnaSprema+"'";
    }

    @Override
    public String join() {
        return "";
    }

    @Override
    public String alijas() {
        return " ss ";
    }

    @Override
    public String uslovZaSelect() {
        return "";
    }

    @Override
    public String uslov() {
        return " idStrucnaSprema ="+idStrucnaSprema;
    }
    
    
    
}
