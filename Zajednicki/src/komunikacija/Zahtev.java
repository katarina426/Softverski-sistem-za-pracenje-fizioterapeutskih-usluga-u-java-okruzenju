/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import java.io.Serializable;

/**
 *
 * @author Katarina
 */
public class Zahtev implements Serializable {
    private Operacija opeacija;
    private Object param;

    public Zahtev() {
    }

    public Zahtev(Operacija opeacija, Object param) {
        this.opeacija = opeacija;
        this.param = param;
    }

    public Operacija getOpeacija() {
        return opeacija;
    }

    public void setOpeacija(Operacija opeacija) {
        this.opeacija = opeacija;
    }

    public Object getParam() {
        return param;
    }

    public void setParam(Object param) {
        this.param = param;
    }
    


    @Override
    public String toString() {
        return "Response{" + "result=" + opeacija + ", exception=" + param + '}';
    }
}
