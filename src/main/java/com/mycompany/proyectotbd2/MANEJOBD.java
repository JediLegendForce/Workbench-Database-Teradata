/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectotbd2;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author elkyn
 */
public class MANEJOBD {

    public String DB_URL = "jdbc:teradata://";
    //static String USER = "DBA_ELKYN";
    //static String PASS = "DBA_ELKYN";
    //static String QUERY = "SELECT * FROM DBC.dbcinfo";
    public Connection conn = null;

    //Metodo para acceder a la conexion 
    public boolean acceptC(String Ip,String user, String password) {
              
        DB_URL=DB_URL+Ip;
        try {
            conn = DriverManager.getConnection(DB_URL, user, password);

            System.out.println("VALOR DEL SERVIDOR"+DB_URL);
            DB_URL="jdbc:teradata://";
             
            return true;
        } catch (SQLException e) {

            System.out.println("ERROR DATABASE CONNECTION");

        }
        

        return false;
    }

    public void closeConnection(Connection conne) {
        if (conne != null) {
            try {
                conne.close();
                DB_URL = "jdbc:teradata://";
                System.out.println("SALISTE");
            } catch (SQLException ex) {
                /* Ignored */
                Logger.getLogger(MANEJOBD.class.getName()).log(Level.SEVERE,null,ex);
            }
        }
    }

    public ResultSet SQLConsult(String Sql) {
        Connection cn = conn;
        ResultSet result = null;
        
        Statement st;
        if (conn != null) {
            try{
                st=cn.createStatement();
                result=st.executeQuery(Sql);
            
            }catch(SQLException ex){
               Logger.getLogger(MANEJOBD.class.getName()).log(Level.SEVERE,null,ex);
            }
            
        }

        return result;

    }

}
