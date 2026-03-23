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
public class Tretman implements Serializable,ApstraktniDomenskiObjekat {
    private int idTretman;
    private String tipTretman;
    private String nazivTretman;
    private String opis;
    private double cena;

    public Tretman() {
    }

    public Tretman(int idTretman, String tipTretman, String nazivTretman, String opis, double cena) {
        this.idTretman = idTretman;
        this.tipTretman = tipTretman;
        this.nazivTretman = nazivTretman;
        this.opis = opis;
        this.cena = cena;
    }

    public int getIdTretman() {
        return idTretman;
    }

    public void setIdTretman(int idTretman) {
        this.idTretman = idTretman;
    }

    public String getTipTretman() {
        return tipTretman;
    }

    public void setTipTretman(String tipTretman) {
        this.tipTretman = tipTretman;
    }

    public String getNazivTretman() {
        return nazivTretman;
    }

    public void setNazivTretman(String nazivTretman) {
        this.nazivTretman = nazivTretman;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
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
        final Tretman other = (Tretman) obj;
        return this.idTretman == other.idTretman;
    }

    @Override
    public String toString() {
        return nazivTretman+" ("+cena+")" ;
    }

    @Override
    public String vratiNazivTabele() {
        return " tretman ";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista= new ArrayList<>();
        while(rs.next()){
            int idTretman= rs.getInt("idTretman");
            String tipTretmana= rs.getString("tipTretmana");
            String nazivTretmana= rs.getString("nazivTretmana");            
            String opis= rs.getString("opis");
            double cena= rs.getDouble("cena");
            
            Tretman tretman= new Tretman(idTretman, tipTretmana, nazivTretmana, opis, cena);
            lista.add(tretman);
            
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return " (tipTretmana, nazivTretmana, opis, cena) ";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'"+tipTretman+"', '"+nazivTretman+"', '"+opis+"', "+cena;
    }

  

    @Override
    public String vratiVrednostiZaIzmenu() {
        return " tipTretmana='"+tipTretman+"', nazivTretmana='"+nazivTretman+"', opis='"+opis+"', cena="+cena;
    }

    @Override
    public String join() {
        return "";
    }

    @Override
    public String alijas() {
        return " t ";
    }

    @Override
    public String uslovZaSelect() {
        return "";
    }

    @Override
    public String uslov() {
        return " idTretman= "+ idTretman;
    }
    
    
            
}
