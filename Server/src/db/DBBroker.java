/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package db;

import domen.ApstraktniDomenskiObjekat;
import java.sql.Connection;
import konfiguracija.Konfiguracija;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import konfiguracija.Konstante;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;

/**
 *
 * @author Katarina
 */
public class DBBroker {

    private static DBBroker instance;
    private Connection connection;

    public Connection getConnection() {
        return connection;
    }

    public static DBBroker getInstance() {
        if (instance == null) {
            instance = new DBBroker();
        }
        return instance;
    }

    public DBBroker() {

        try {

            String url = Konfiguracija.getInstance().getProperty(Konstante.DB_CONFIG_URL);
            String username = Konfiguracija.getInstance().getProperty(Konstante.DB_CONFIG_USERNAME);
            String password = Konfiguracija.getInstance().getProperty(Konstante.DB_CONFIG_PASSWORD);

            connection = DriverManager.getConnection(url, username, password);
            connection.setAutoCommit(false);
        } catch (SQLException ex) {
            System.getLogger(DBBroker.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public List<ApstraktniDomenskiObjekat> select(ApstraktniDomenskiObjekat ado) throws Exception {

        String upit = "SELECT DISTINCT * FROM "
                + ado.vratiNazivTabele() + " "
                + ado.alijas() + " "
                + ado.join() + " "
                + ado.uslovZaSelect();
        System.out.println(upit + "\n");
        Statement s = connection.createStatement();
        ResultSet rs = s.executeQuery(upit);

        return ado.vratiListu(rs);
    }

    public ArrayList<ApstraktniDomenskiObjekat> selectCustom(ApstraktniDomenskiObjekat ado) throws SQLException, Exception {
        String upit = "SELECT DISTINCT * FROM "
                + ado.vratiNazivTabele() + " "
                + ado.alijas() + " "
                + ado.join() + " "
                + ado.uslovZaSelect();
        System.out.println(upit + "\n");
        Statement s = connection.createStatement();
        ResultSet rs = s.executeQuery(upit);

        return (ArrayList<ApstraktniDomenskiObjekat>) ado.vratiListu(rs);

    }

    public PreparedStatement insert(ApstraktniDomenskiObjekat ado) throws Exception {

        String upit = "INSERT INTO "
                + ado.vratiNazivTabele() + " "
                + ado.vratiKoloneZaUbacivanje()
                + " VALUES (" + ado.vratiVrednostiZaUbacivanje() + ")";
        System.out.println(upit + "\n");
        PreparedStatement ps = connection.prepareStatement(upit, Statement.RETURN_GENERATED_KEYS);
        ps.executeUpdate();
        return ps;
    }

    public void update(ApstraktniDomenskiObjekat ado) throws SQLException {

        String upit = "UPDATE "
                + ado.vratiNazivTabele()
                + " SET " + ado.vratiVrednostiZaIzmenu()
                + " WHERE " + ado.uslov();
        System.out.println(upit + "\n");
        Statement s = connection.createStatement();
        s.executeUpdate(upit);
        s.close();
    }

    public void delete(ApstraktniDomenskiObjekat ado) throws Exception {
        String upit = "DELETE FROM "
                + ado.vratiNazivTabele()
                + " WHERE " + ado.uslov();
        //System.out.println(upit + "\n");
        Statement s = connection.createStatement();
        s.executeUpdate(upit);
        s.close();
    }
}
