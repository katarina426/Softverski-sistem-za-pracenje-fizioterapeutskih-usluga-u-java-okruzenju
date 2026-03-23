/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije;

import db.DBBroker;
import domen.ApstraktniDomenskiObjekat;
import java.sql.SQLException;

/**
 *
 * @author Katarina
 */
public abstract class ApstraktnaGenerickaOperacija {
    
    private DBBroker dbb;
    
    protected abstract void validacija(ApstraktniDomenskiObjekat ado) throws Exception;
    protected abstract void izvrsi(ApstraktniDomenskiObjekat ado) throws Exception;

    public void templateExecute(ApstraktniDomenskiObjekat ado) throws Exception {
        try {
            //dbb= new DBBroker();
            validacija(ado);
            izvrsi(ado);
            commit();
        } catch (Exception e) {
            rollback();
            throw e;
        }
    }

    public void commit() throws SQLException {
        DBBroker.getInstance().getConnection().commit();
    }

    public void rollback() throws SQLException {
        DBBroker.getInstance().getConnection().rollback();
    }
}
