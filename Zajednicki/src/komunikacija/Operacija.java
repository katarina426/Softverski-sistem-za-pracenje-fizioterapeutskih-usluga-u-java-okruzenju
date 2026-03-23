/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package komunikacija;

import java.io.Serializable;

/**
 *
 * @author Katarina
 */
public enum Operacija implements Serializable{
    
    LOGIN, LOGOUT, DODAJ_PACIJENT, DODAJ_RACUN, DODAJ_TRETMAN, 
    OBRISI_PACIJENT, AZURIRAJ_PACIJENT, VRATI_SVE_PACIJENT, VRATI_SVE_RACUN,
    VRATI_SVE_TIP_OSOBE, VRATI_SVE_TRETMAN, AZURIRAJ_RACUN,
    VRATI_SVE_FIZIOTERAPEUT, PRETRAZI_RACUNI, PRETRAZI_PACIJENT
    
}
