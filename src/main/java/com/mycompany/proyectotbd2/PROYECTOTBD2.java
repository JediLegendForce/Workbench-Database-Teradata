/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.proyectotbd2;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author elkyn
 */
public class PROYECTOTBD2 {

    public static void main(String[] args) {
       /* MANEJOBD Probando = new MANEJOBD();

        System.out.println(Probando.acceptC("localhost","dbc","dbc"));

        Probando.closeConnection(Probando.conn);
       */
       CONEXION NEW=new CONEXION();
       
       
        try {
            //NEW.escribir("localhost","DBC","DBC");
            System.out.println(NEW.encontrar("DBA_ADMIN","DBA_ADMIN"));
            
        } catch (IOException ex) {
            Logger.getLogger(PROYECTOTBD2.class.getName()).log(Level.SEVERE, null, ex);
        }

    }
}
