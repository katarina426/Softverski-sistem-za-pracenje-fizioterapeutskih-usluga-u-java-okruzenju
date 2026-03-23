/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Katarina
 */
public class Fizioterapeut implements Serializable,ApstraktniDomenskiObjekat {
    private int idFizioterapeut;
    private String imeIPrezimeFizioterapeut;
    private int radniStaz;
    private String emailFizioterapeut;
    private String sifra;

    public Fizioterapeut() {
    }

    public Fizioterapeut(int idFizioterapeut, String imeIPrezimeFizioterapeut, int radniStaz, String emailFizioterapeut, String sifra) {
        this.idFizioterapeut = idFizioterapeut;
        this.imeIPrezimeFizioterapeut = imeIPrezimeFizioterapeut;
        this.radniStaz = radniStaz;
        this.emailFizioterapeut = emailFizioterapeut;
        this.sifra=sifra;
    }

    public String getSifra() {
        return sifra;
    }

    public void setSifra(String sifra) {
        this.sifra = sifra;
    }
    
    public int getIdFizioterapeut() {
        return idFizioterapeut;
    }

    public void setIdFizioterapeut(int idFizioterapeut) {
        this.idFizioterapeut = idFizioterapeut;
    }

    public String getImeIPrezimeFizioterapeut() {
        return imeIPrezimeFizioterapeut;
    }

    public void setImeIPrezimeFizioterapeut(String imeIPrezimeFizioterapeut) {
        this.imeIPrezimeFizioterapeut = imeIPrezimeFizioterapeut;
    }

    public int getRadniStaz() {
        return radniStaz;
    }

    public void setRadniStaz(int radniStaz) {
        this.radniStaz = radniStaz;
    }

    public String getEmailFizioterapeut() {
        return emailFizioterapeut;
    }

    public void setEmailFizioterapeut(String emailFizioterapeut) {
        this.emailFizioterapeut = emailFizioterapeut;
    }
    
    

    @Override
    public String toString() {
        return imeIPrezimeFizioterapeut;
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
        final Fizioterapeut other = (Fizioterapeut) obj;
        if (this.idFizioterapeut != other.idFizioterapeut) {
            return false;
        }
        return Objects.equals(this.imeIPrezimeFizioterapeut, other.imeIPrezimeFizioterapeut);
    }

    @Override
    public String vratiNazivTabele() {
        return " fizioterapeut ";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        
        List<ApstraktniDomenskiObjekat> lista= new ArrayList<>();
        while(rs.next()){
            int idFizioterapeut= rs.getInt("idFizioterapeut");
            String imeIPrezime= rs.getString("imeIPrezime");
            int radniStaz= rs.getInt("radniStaz");
            String emailFizioterapeut= rs.getString("emailFizioterapeut");
            String sifra= rs.getString("sifra");

            Fizioterapeut fizioterapeut= new Fizioterapeut(idFizioterapeut, imeIPrezime, radniStaz, emailFizioterapeut,sifra);
            lista.add(fizioterapeut);
        }
        rs.close();
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return " (imeIPrezime, radniStaz, emailFizioterapeut, sifra) ";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'"+imeIPrezimeFizioterapeut+"', "+radniStaz+", '"+emailFizioterapeut+"', '"+sifra+"'";
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "imeIPrezime='"+imeIPrezimeFizioterapeut+"', radniStaz="+radniStaz+", emailFizioterapeut='"+emailFizioterapeut+"', sifra='"+ sifra+"'";
    }

    @Override
    public String join() {
        return "";
    }

    @Override
    public String alijas() {
        return " f ";
    }

    @Override
    public String uslovZaSelect() {
        return "";
    }

    @Override
    public String uslov() {
        return " idFizioterapeut="+idFizioterapeut;
    }
    
    
    
    
}
