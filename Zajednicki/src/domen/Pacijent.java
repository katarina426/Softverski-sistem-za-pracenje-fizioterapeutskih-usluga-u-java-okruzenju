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
public class Pacijent implements Serializable,ApstraktniDomenskiObjekat {
    private int idPacijent;
    private String gmailPacijent;
    private String imeIPrezimePacijent;
    private int godinePacijent;
    private TipPacijenta tip;
    private String telefonPacijent;

    public Pacijent() {
    }

    public Pacijent(int idPacijent, String gmailPacijent, String telefonPacijent, String imeIPrezimePacijent, TipPacijenta tip, int godinePacijent) {
        this.idPacijent = idPacijent;
        this.gmailPacijent = gmailPacijent;
        this.telefonPacijent = telefonPacijent;
        this.imeIPrezimePacijent = imeIPrezimePacijent;
        this.tip = tip;
        this.godinePacijent = godinePacijent;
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
        final Pacijent other = (Pacijent) obj;
        if (this.idPacijent != other.idPacijent) {
            return false;
        }
        return Objects.equals(this.gmailPacijent, other.gmailPacijent);
    }

    public int getIdPacijent() {
        return idPacijent;
    }

    public void setIdPacijent(int idPacijent) {
        this.idPacijent = idPacijent;
    }

    public String getGmailPacijent() {
        return gmailPacijent;
    }

    public void setGmailPacijent(String gmailPacijent) {
        this.gmailPacijent = gmailPacijent;
    }

    public String getImeIPrezimePacijent() {
        return imeIPrezimePacijent;
    }

    public void setImeIPrezimePacijent(String imeIPrezimePacijent) {
        this.imeIPrezimePacijent = imeIPrezimePacijent;
    }

    public TipPacijenta getTip() {
        return tip;
    }

    public void setTip(TipPacijenta tip) {
        this.tip = tip;
    }

    public int getGodinePacijent() {
        return godinePacijent;
    }

    public void setGodinePacijent(int godinePacijent) {
        this.godinePacijent = godinePacijent;
    }

    public String getTelefonPacijent() {
        return telefonPacijent;
    }

    public void setTelefonPacijent(String telefonPacijent) {
        this.telefonPacijent = telefonPacijent;
    }

    @Override
    public String toString() {
        return imeIPrezimePacijent;
    }

    @Override
    public String vratiNazivTabele() {
        return "pacijent";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        ArrayList<ApstraktniDomenskiObjekat> lista= new ArrayList<>();
        while(rs.next()){
            int tipId= rs.getInt("idTipPacijenta");
            String tipNaziv= rs.getString("nazivTipa");
            TipPacijenta tp= new TipPacijenta(tipId, tipNaziv);
            
            Pacijent p= new Pacijent(rs.getInt("idPacijent"), rs.getString("gmailPacijent"), rs.getString("telefonPacijent"), rs.getString("imeIPrezimePacijent"), tp, rs.getInt("godinePacijent"));
            
            lista.add(p);
        }
        rs.close();
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return " (gmailPacijent, imeIPrezimePacijent, godinePacijent,idTipPacijenta, telefonPacijent)";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'"+gmailPacijent+"', '"+imeIPrezimePacijent+"', "+godinePacijent+", "+tip.getIdTipPacijenta()+", '"+telefonPacijent+"'";
    }

    
    @Override
    public String vratiVrednostiZaIzmenu() {
        return "gmailPacijent='"+gmailPacijent+"', imeIPrezimePacijent='"+imeIPrezimePacijent+"', godinePacijent="+godinePacijent+", idTipPacijenta="+tip.getIdTipPacijenta()+", telefonPacijent='"+telefonPacijent+"'";
    }

    @Override
    public String join() {
        return " JOIN tip_pacijenta tp ON (tp.idTipPacijenta = p.idTipPacijenta) ";
    }

    @Override
    public String alijas() {
        return " p ";
    }

    @Override
    public String uslovZaSelect() {
        String uslov = "";
    boolean imaUslov = false;

    if (idPacijent > 0) {
        uslov += " WHERE p.idPacijent=" + idPacijent;
        imaUslov = true;
    }

    if (tip != null) {
        uslov += (imaUslov ? " AND " : " WHERE ")
                + "p.idTipPacijenta=" + tip.getIdTipPacijenta();
        imaUslov = true;
    }

    if (imeIPrezimePacijent != null && !imeIPrezimePacijent.isEmpty()) {
        uslov += (imaUslov ? " AND " : " WHERE ")
                + "LOWER(p.imeIPrezimePacijent) LIKE LOWER('%" + imeIPrezimePacijent + "%')";
        imaUslov = true;
    }

    return uslov + " ORDER BY p.idPacijent ASC";
    }

    @Override
    public String uslov() {
        return " idPacijent= "+idPacijent;
    }
    
    
    
}
