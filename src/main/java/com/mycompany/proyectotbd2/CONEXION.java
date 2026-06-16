/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectotbd2;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.print.DocFlavor;

/**
 *
 * @author elkyn
 */
public class CONEXION {

    File archivo = null;

    public void escribir(String host, String user, String pass) throws IOException {
        archivo = new File("cone.bin");
        try {
            RandomAccessFile conn = new RandomAccessFile(archivo, "rw");
            long pos = conn.length();
            conn.seek(pos);

            conn.writeUTF(host);
            conn.writeUTF(user);
            conn.writeUTF(pass);

            conn.close();

        } catch (FileNotFoundException ex) {
            Logger.getLogger(CONEXION.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    public boolean encontrar(String user, String password) throws IOException {

        try {
            archivo = new File("cone.bin");
            RandomAccessFile conn = new RandomAccessFile(archivo, "rw");

            conn.seek(0);
            while (conn.getFilePointer() < conn.length()) {
                conn.readUTF();
                String userC = conn.readUTF();
                String PassC = conn.readUTF();
                if (user.equalsIgnoreCase(userC) && password.equalsIgnoreCase(password)) {

                    conn.close();
                    return true;
                }
            }

            conn.close();

        } catch (FileNotFoundException ex) {
            Logger.getLogger(CONEXION.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

}
