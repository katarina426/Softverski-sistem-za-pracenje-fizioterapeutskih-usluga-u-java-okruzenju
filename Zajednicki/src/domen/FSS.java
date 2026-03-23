/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Katarina
 */
public class FSS implements Serializable, ApstraktniDomenskiObjekat {

    private Fizioterapeut fizio;
    private StrucnaSprema ss;
    private Date datumSticanja;
    private Date datumZaposlenja;
   

    public FSS() {
    }

    public FSS(Fizioterapeut fizio, StrucnaSprema ss, Date datumSticanja, Date datumZaposlenja) {
        this.fizio = fizio;
        this.ss = ss;
        this.datumSticanja = datumSticanja;
        this.datumZaposlenja = datumZaposlenja;
    }

    public Fizioterapeut getFizio() {
        return fizio;
    }

    public void setFizio(Fizioterapeut fizio) {
        this.fizio = fizio;
    }

    public StrucnaSprema getSs() {
        return ss;
    }

    public void setSs(StrucnaSprema ss) {
        this.ss = ss;
    }

    public Date getDatumSticanja() {
        return datumSticanja;
    }

    public void setDatumSticanja(Date datumSticanja) {
        this.datumSticanja = datumSticanja;
    }

    public Date getDatumZaposlenja() {
        return datumZaposlenja;
    }

    public void setDatumZaposlenja(Date datumZaposlenja) {
        this.datumZaposlenja = datumZaposlenja;
    }
    
    

    @Override
    public int hashCode() {
        return super.hashCode(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    public String toString() {
        return super.toString(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    public String vratiNazivTabele() {
        return " fss";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        ArrayList<ApstraktniDomenskiObjekat> lista= new ArrayList<>();
        
        while(rs.next()){
            Fizioterapeut fizio= new Fizioterapeut(rs.getInt("f.idFizioterapeut"), rs.getString("f.imeIPrezime"), rs.getInt("f.radniStaz"), rs.getString("f.emailFizioterapeut"), rs.getString("f.sifra"));
            
            int idStrucnaSprema= rs.getInt("idStrucnaSprema");
            String nazivStrucnaSprema= rs.getString("nazivStrucnaSprema");
            String nivoStrucnaSprema= rs.getString("nivoStrucnaSprema");

            StrucnaSprema ss= new StrucnaSprema(idStrucnaSprema, nazivStrucnaSprema, nivoStrucnaSprema);
            lista.add(ss);
        }
        rs.close();
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return " (idFizioterapeut, idStrucnaSprema, datumSticanja, datumZaposlenja) ";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return fizio.getIdFizioterapeut()+", "+ss.getIdStrucnaSprema()+", '" + datumSticanja + "', '" +datumZaposlenja+"'";
    }


    @Override
    public String vratiVrednostiZaIzmenu() {
        return "datumSticanja='" + new java.sql.Date(datumSticanja.getTime()) + "', datumZaposlenja='"+datumZaposlenja+"'";
    }

    @Override
    public String join() {
        return " JOIN fizioterapeut f ON (f.idFizioterapeut = fss.idFizioterapeut) "
                + " JOIN strucna_sprema ss ON (ss.idStrucnaSprema = fss.idStrucnaSprema) ";
    }

    @Override
    public String alijas() {
        return " fss ";
    }

    @Override
    public String uslovZaSelect() {
        return "";
    }

    @Override
    public String uslov() {
        return " idFizioterapeut = " + fizio.getIdFizioterapeut()
                + " AND idStrucnaSprema = " + ss.getIdStrucnaSprema();
    }

}
