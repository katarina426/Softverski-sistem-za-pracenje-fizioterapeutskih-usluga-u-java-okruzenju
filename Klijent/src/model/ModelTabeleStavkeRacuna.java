/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import domen.StavkaRacuna;
import domen.Tretman;
import java.util.ArrayList;
import javax.swing.event.TableModelListener;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Katarina
 */
public class ModelTabeleStavkeRacuna extends AbstractTableModel {

    private ArrayList<StavkaRacuna> lista;
    private String[] kolone={"Rb", "Tretman", "Iznos"};
    private int rb=0;

    public ModelTabeleStavkeRacuna(ArrayList<StavkaRacuna> stavkeLista) {
        this.lista = stavkeLista;
    }

    public ModelTabeleStavkeRacuna() {
        lista = new ArrayList<>();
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
        StavkaRacuna sr= lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return sr.getrBr();
            case 1:
                return sr.getTretman().getNazivTretman();
            case 2:
                return sr.getIznos();
            default:
                return null;
        }   
    }
    
    public ArrayList<StavkaRacuna> getLista() {
        return lista;
    }
    
    public boolean postojiTretman(Tretman t) {
        for (StavkaRacuna stavkaRacuna : lista) {
            if (stavkaRacuna.getTretman().getIdTretman()== t.getIdTretman()) {
                return true;
            }
        }
        return false;
    }

    public void dodajStavku(StavkaRacuna sr) {
        rb = lista.size();
        sr.setrBr(++rb);
        lista.add(sr);
        fireTableDataChanged();
    }

    public double vratiUkupanIznos() {
        double ukIznos=0;
        for (StavkaRacuna sr : lista) {
            ukIznos+=sr.getIznos();
        }
        return ukIznos;
    }

    public void obrisiStavku(int red) {
        lista.remove(red);
        rb= 0;
        for (StavkaRacuna stavkaRacuna : lista) {
            stavkaRacuna.setrBr(++rb);
        }
        fireTableDataChanged();
    }
    
}
