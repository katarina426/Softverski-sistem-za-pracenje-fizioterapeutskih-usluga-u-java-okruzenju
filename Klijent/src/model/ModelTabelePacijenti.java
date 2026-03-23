/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import domen.ApstraktniDomenskiObjekat;
import domen.Pacijent;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.AbstractTableModel;
import kontroleri.KlijentKontroler;

/**
 *
 * @author Katarina
 */
public class ModelTabelePacijenti extends AbstractTableModel implements Runnable {

    ArrayList<Pacijent> lista= new ArrayList<>();
    private String[] kolone = {"ID", "Email", "Ime i prezime", "Godine", "Tip pacijenta", "Telefon"};
    private String parametar = "";

    public ModelTabelePacijenti() {
        try {
            lista = KlijentKontroler.getInstance().vratiSvePacijent();
        } catch (Exception ex) {
            Logger.getLogger(ModelTabelePacijenti.class.getName()).log(Level.SEVERE, null, ex);
            lista = new ArrayList<>();
        }
    }

    public ModelTabelePacijenti(Pacijent pacijent) {
        try {
            if (pacijent == null) {
                lista = KlijentKontroler.getInstance().vratiSvePacijent();
            }else{
                lista= new ArrayList<>();
                lista.add(pacijent);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            lista= new ArrayList<>();
        }
    }

    public ArrayList<Pacijent> getLista() {
        return lista;
    }

    public void setLista(ArrayList<Pacijent> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }
    
    

    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }
    
    public Pacijent getSelectedPacijent(int row){
        return lista.get(row);
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Pacijent p= lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return p.getIdPacijent();
            case 1:
                return p.getGmailPacijent();
            case 2:
                return p.getImeIPrezimePacijent();
            case 3:
                return p.getGodinePacijent();
            case 4:
                return p.getTip();
            case 5:
                return p.getTelefonPacijent();
            default:
                return null;
        }
        
    }

    @Override
    public void run() {
        while(!Thread.currentThread().isInterrupted()){
            try {
                Thread.sleep(5000000);
                osveziTabelu();
            } catch (InterruptedException ex) {
                System.getLogger(ModelTabelePacijenti.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }

    public void osveziTabelu() {
        try {
            lista=KlijentKontroler.getInstance().vratiSvePacijent();
            if(!parametar.equals("")){
                ArrayList<Pacijent> novaLista = new ArrayList<>();
                for (Pacijent p : lista) {
                    if(p.getGmailPacijent().toLowerCase().contains(parametar.toLowerCase()) || p.getImeIPrezimePacijent().toLowerCase().contains(parametar.toLowerCase())){
                        novaLista.add(p);
                    }
                }
                lista= novaLista;
            }
            fireTableDataChanged();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    
    public void setParametar(String parametar) {
        this.parametar = parametar;
        osveziTabelu();
    }

    
    
}
