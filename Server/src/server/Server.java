/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import niti.ObradaKlijentskihZahteva;

/**
 *
 * @author Katarina
 */
public class Server extends Thread {

    boolean kraj = false;
    ServerSocket serverS;

    @Override
    public void run() {
        try {
            serverS = new ServerSocket(9000);
            System.out.println("Cekam klijenta");
            while (!kraj) {
                Socket s = serverS.accept();
                System.out.println("Klijent je povezan");

                ObradaKlijentskihZahteva okz = new ObradaKlijentskihZahteva(s);

                okz.start();

            }
        } catch (IOException ex) {
            if(kraj){
            System.out.println("Server je zaustavljen");
        } else {
            ex.printStackTrace();
        }
        }
    }

    public void zaustaviServer() {
        kraj = true;
        try {
            serverS.close();
        } catch (IOException ex) {
            ex.printStackTrace();
            System.getLogger(Server.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

}
