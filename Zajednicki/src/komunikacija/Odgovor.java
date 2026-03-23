/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.Socket;

/**
 *
 * @author Katarina
 */
public class Odgovor implements Serializable {
    private Object param;
    private Exception exception;
    private StatusOdgovora statusOdgovora;

    public Odgovor() {
    }

    public Odgovor(Object param, Exception exception, StatusOdgovora statusOdgovora) {
        this.param = param;
        this.exception = exception;
        this.statusOdgovora = statusOdgovora;
    }

    public StatusOdgovora getStatusOdgovora() {
        return statusOdgovora;
    }

    public void setStatusOdgovora(StatusOdgovora statusOdgovora) {
        this.statusOdgovora = statusOdgovora;
    }

    
    
    public Object getParam() {
        return param;
    }

    public void setParam(Object param) {
        this.param = param;
    }

    public Exception getException() {
        return exception;
    }

    public void setException(Exception exception) {
        this.exception = exception;
    }

    @Override
    public String toString() {
        return "Response{" + "result=" + param + ", exception=" + exception + '}';
    }
}
