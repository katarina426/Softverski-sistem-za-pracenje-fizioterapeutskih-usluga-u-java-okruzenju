/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import domen.Pacijent;
import domen.Racun;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.AbstractTableModel;
import kontroleri.KlijentKontroler;

/**
 *
 * @author Katarina
 */
public class ModelTabeleRacuni extends AbstractTableModel implements Runnable {

    ArrayList<Racun> lista = new ArrayList<>();
    private String[] kolone = {"ID", "Datum Izdavanja", "Ukupan iznos", "Pacijent", "Fizioterapeut"};
    private String parametar = "";

    public ModelTabeleRacuni() {
        try {
            lista = KlijentKontroler.getInstance().vratiSveRacun(null);
        } catch (Exception ex) {
            Logger.getLogger(ModelTabeleRacuni.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public ModelTabeleRacuni(Pacijent pacijent) {
        try {
            lista = KlijentKontroler.getInstance().vratiSveRacun(pacijent);
        } catch (Exception ex) {
            Logger.getLogger(ModelTabeleRacuni.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public ModelTabeleRacuni(ArrayList<Racun> lista) {
        if (lista != null) {
        this.lista = lista;
    } else {
        this.lista = new ArrayList<>();
    }
    }

    public ArrayList<Racun> getLista() {
        return lista;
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

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Racun r = lista.get(rowIndex);
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");

        switch (columnIndex) {
            case 0:
                return r.getIdRacun();
            case 1:
                return sdf.format(r.getDatumIzdavanja());
            case 2:
                return r.getUkupanIznos();
            case 3:
                return r.getPacijent() != null ? r.getPacijent().getImeIPrezimePacijent() : "";
            case 4:
                return r.getFizio() != null ? r.getFizio().getImeIPrezimeFizioterapeut(): "";
            default:
                return null;
        }
    }

    public Racun getSelectedRacun(int row) {
        return lista.get(row);
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Thread.sleep(10000);
                refreshTable();
            }
        } catch (InterruptedException ex) {
            Logger.getLogger(ModelTabeleRacuni.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

//    public void setParametar(String parametar) {
//        this.parametar = parametar;
//        refreshTable();
//    }
    public void refreshTable() {
        try {
            lista = KlijentKontroler.getInstance().vratiSveRacun(null);
            if (!parametar.equals("")) {
                ArrayList<Racun> novaLista = new ArrayList<>();
                for (Racun r : lista) {
                    if (r.getPacijent() != null && r.getPacijent().getImeIPrezimePacijent() != null && r.getPacijent().getImeIPrezimePacijent().toLowerCase().contains(parametar.toLowerCase())) {
                        novaLista.add(r);
                    }
                }
                lista = novaLista;
            }

            fireTableDataChanged();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void setLista(ArrayList<Racun> lista) {
        this.lista = lista;
        fireTableDataChanged(); // obaveštava tabelu da se podaci promene i da osveži prikaz
    }

}
