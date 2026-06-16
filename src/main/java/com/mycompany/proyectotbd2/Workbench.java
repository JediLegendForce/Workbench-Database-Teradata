/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.proyectotbd2;

import static com.mycompany.proyectotbd2.CONECTOR.password;
import static com.mycompany.proyectotbd2.CONECTOR.servidor;
import static com.mycompany.proyectotbd2.CONECTOR.user;
import com.sun.jdi.Value;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultCellEditor;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeNode;
import javax.swing.JOptionPane;

/**
 *
 * @author jmald
 */
public class Workbench extends javax.swing.JFrame {

    String servidor1;
    String name1;
    String password1;
    DefaultTableModel TablaC;
    DefaultTableModel tablaQ;

    /**
     * Creates new form Workbench
     */
    public Workbench() {

        servidor1 = servidor;
        System.out.println("SERVIDOR: ");
        System.out.println(servidor1);

        name1 = user;
        System.out.println("USERNAME: " + name1);

        password1 = password;

        System.out.println("PASSWORD :" + password1);
        initComponents();

        refresh(servidor1, name1, password1);
        //CONEXION.acceptC(servidor1, name1, password1);

        TablaC = (DefaultTableModel) creacionT.getModel();

        TableColumn values = creacionT.getColumnModel().getColumn(1);

        values.setCellEditor(new DefaultCellEditor(new Value()));

    }

    public boolean Buscarcadena(String text, String text2) {
        int t, contador = 0;

        for (int i = 0; i < text.length() - text2.length(); i++) {
            contador = 0;
            t = i;
            for (int e = 0; e < text2.length(); e++) {
                if (text.charAt(i) == text2.charAt(e)) {

                    contador++;
                }
                t++;
                if (contador == text2.length()) {
                    return true;

                }
            }
        }

        return false;
    }
    int filasI;

    public void executequery() {
        //TableColumn col = null;

        DefaultTableModel Tabla = new DefaultTableModel();
        MANEJOBD CONEXION = new MANEJOBD();
        CONEXION.acceptC(servidor, user, password);
        //tablequery.setModel(null);

        try {
            if (Buscarcadena(textquery.getText(), "CREATE") == true||Buscarcadena(textquery.getText(),"INSERT") || Buscarcadena(textquery.getText(),"ALTER")||Buscarcadena(textquery.getText(),"CALL")||Buscarcadena(textquery.getText(),"DELETE")||Buscarcadena(textquery.getText(),"DROP")) {
                ResultSet result = CONEXION.SQLConsult(textquery.getText());
            } else {
                // TODO add your handling code here:
                ResultSet result = CONEXION.SQLConsult(textquery.getText());
                ResultSetMetaData rs = result.getMetaData();
                int cantColumns = rs.getColumnCount();

                for (int i = 0; i < cantColumns; i++) {
                    Tabla.addColumn(rs.getColumnName(i + 1));
                }

                while (result.next()) {
                    Object[] fila = new Object[cantColumns];
                    for (int i = 0; i < cantColumns; i++) {
                        fila[i] = result.getObject(i + 1);
                    }
                    Tabla.addRow(fila);
                }
                filasI = tablequery.getRowCount();
                tablequery.setModel(Tabla);
                JOptionPane.showMessageDialog(null, "Consulta ejecutada!", "SQL Query",JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Hubo un error con la consulta | ejecucion! ("+ex.getMessage()+")", "Error SQL",JOptionPane.ERROR_MESSAGE);
            Logger.getLogger(Workbench.class.getName()).log(Level.SEVERE, null, ex);
        }
        CONEXION.closeConnection(CONEXION.conn);
    }
    
    public void droptable() {
        //TableColumn col = null;

        DefaultTableModel Tabla = new DefaultTableModel();
        MANEJOBD CONEXION = new MANEJOBD();
        CONEXION.acceptC(servidor, user, password);
        //tablequery.setModel(null);

        try {
                // TODO add your handling code here:
                ResultSet result = CONEXION.SQLConsult(textquery.getText());
                ResultSetMetaData rs = result.getMetaData();
                
                JOptionPane.showMessageDialog(null, "Tabla eliminada!", "Drop Table",JOptionPane.INFORMATION_MESSAGE);

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Hubo un error con la consulta | ejecucion! ("+ex.getMessage()+")", "Error SQL",JOptionPane.ERROR_MESSAGE);
            Logger.getLogger(Workbench.class.getName()).log(Level.SEVERE, null, ex);
        }
        CONEXION.closeConnection(CONEXION.conn);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTreeFolders = new javax.swing.JTree();
        jScrollPane2 = new javax.swing.JScrollPane();
        textquery = new javax.swing.JTextArea();
        jScrollPane3 = new javax.swing.JScrollPane();
        tablequery = new javax.swing.JTable();
        bclear = new javax.swing.JButton();
        bexecute = new javax.swing.JButton();
        Dconnect1 = new javax.swing.JButton();
        bshow = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        creacionT = new javax.swing.JTable();
        AddColumn = new javax.swing.JButton();
        CREARTABLA = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        DATABOX = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        TABLEBOX = new javax.swing.JTextField();
        REFRE = new javax.swing.JButton();
        Addrow = new javax.swing.JButton();
        Commit = new javax.swing.JButton();
        Triggers = new javax.swing.JButton();
        MACRO = new javax.swing.JButton();
        STORED = new javax.swing.JButton();
        bdelete = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(255, 153, 102));

        jTreeFolders.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTreeFoldersMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTreeFolders);

        textquery.setColumns(20);
        textquery.setRows(5);
        jScrollPane2.setViewportView(textquery);

        jScrollPane3.setViewportView(tablequery);

        bclear.setText("Clear");
        bclear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bclearActionPerformed(evt);
            }
        });

        bexecute.setText("Execute");
        bexecute.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bexecuteActionPerformed(evt);
            }
        });

        Dconnect1.setText("Disconnect");
        Dconnect1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Dconnect1ActionPerformed(evt);
            }
        });

        bshow.setText("Show");
        bshow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bshowActionPerformed(evt);
            }
        });

        creacionT.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Column Name", "Data Type"
            }
        ));
        jScrollPane4.setViewportView(creacionT);
        if (creacionT.getColumnModel().getColumnCount() > 0) {
            creacionT.getColumnModel().getColumn(0).setResizable(false);
        }

        AddColumn.setText("Add Columns");
        AddColumn.setToolTipText("");
        AddColumn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddColumnActionPerformed(evt);
            }
        });

        CREARTABLA.setText("CREAR TABLA");
        CREARTABLA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CREARTABLAActionPerformed(evt);
            }
        });

        jLabel1.setText("DATABASE");

        DATABOX.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DATABOXActionPerformed(evt);
            }
        });

        jLabel2.setText("Name Table");

        REFRE.setText("REFRESH");
        REFRE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                REFREActionPerformed(evt);
            }
        });

        Addrow.setText("Add Row");
        Addrow.setToolTipText("");
        Addrow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddrowActionPerformed(evt);
            }
        });

        Commit.setText("Commit");
        Commit.setToolTipText("");
        Commit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CommitActionPerformed(evt);
            }
        });

        Triggers.setText("TRIGGERS");
        Triggers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TriggersActionPerformed(evt);
            }
        });

        MACRO.setText("MACROS");
        MACRO.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MACROActionPerformed(evt);
            }
        });

        STORED.setText("STORED PROCEDURES");
        STORED.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                STOREDActionPerformed(evt);
            }
        });

        bdelete.setText("Delete");
        bdelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bdeleteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(Dconnect1, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(bshow)
                        .addGap(49, 49, 49)
                        .addComponent(bdelete, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(bclear, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(bexecute)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(Triggers, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(MACRO, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(STORED)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 197, Short.MAX_VALUE)
                            .addComponent(REFRE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 762, Short.MAX_VALUE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 372, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(DATABOX, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(TABLEBOX, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                            .addComponent(AddColumn)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                            .addComponent(CREARTABLA, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(Addrow)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(Commit)))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Dconnect1)
                    .addComponent(bshow)
                    .addComponent(bclear)
                    .addComponent(bexecute)
                    .addComponent(Triggers)
                    .addComponent(MACRO)
                    .addComponent(STORED)
                    .addComponent(bdelete))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(REFRE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1)
                        .addContainerGap())
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Addrow)
                            .addComponent(Commit))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(AddColumn)
                            .addComponent(CREARTABLA))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(DATABOX, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2)
                            .addComponent(TABLEBOX, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(36, 36, 36))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Dconnect1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Dconnect1ActionPerformed
        // TODO add your handling code here:

        CONECTOR ventanaP = new CONECTOR();
        servidor = "";
        user = "";
        password = "";

        ventanaP.setVisible(true);
        this.dispose();


    }//GEN-LAST:event_Dconnect1ActionPerformed

    private void bexecuteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bexecuteActionPerformed

        executequery();
    }//GEN-LAST:event_bexecuteActionPerformed

    private void bclearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bclearActionPerformed
        // TODO add your handling code here:

        textquery.setText("");

    }//GEN-LAST:event_bclearActionPerformed

    private void jTreeFoldersMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTreeFoldersMouseClicked

    }//GEN-LAST:event_jTreeFoldersMouseClicked

    private void bshowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bshowActionPerformed
        DefaultMutableTreeNode selectedNode = (DefaultMutableTreeNode) jTreeFolders.getSelectionPath().getLastPathComponent();

        String findtree = selectedNode.getUserObject().toString();

        if (findtree.equalsIgnoreCase("DBC.tables")) {
            textquery.setText("SELECT * FROM DBC.tables where TableKind = 'T' OR TableKind = 'O' order by DatabaseName asc;");
            executequery();
        } else if (findtree.equalsIgnoreCase("DBC.views")) {
            textquery.setText("SELECT * FROM DBC.tables where TableKind = 'V' order by DatabaseName asc;");
            executequery();
        } else if (findtree.equalsIgnoreCase("DBC.Stored_Procedures")) {
            textquery.setText("SELECT * FROM DBC.tables where TableKind = 'P' OR TableKind = 'E' order by DatabaseName asc;");
            executequery();
        } else if (findtree.equalsIgnoreCase("DBC.Functions")) {
            textquery.setText("SELECT * FROM DBC.Functions;");
            executequery();
        } else if (findtree.equalsIgnoreCase("DBC.Triggers")) {
            textquery.setText("SELECT * from DBC.Triggers;");
            executequery();
        } else if (findtree.equalsIgnoreCase("DBC.Indexes")) {
            textquery.setText("SELECT * from DBC.Indexes;");
            executequery();
        } else if (findtree.equalsIgnoreCase("DBC.AllSpace")) {
            textquery.setText("SELECT * from DBC.AllSpace;");
            executequery();
        } else if (findtree.equalsIgnoreCase("DBC.Users")) {
            textquery.setText("SELECT * from DBC.Users;");
            executequery();
        } else {
            TreeNode nodeparent = selectedNode.getPreviousNode();
            String test4 = nodeparent.getParent().toString();

            TreeNode test5 = nodeparent.getParent();
            String test6 = test5.getParent().toString();
            System.out.println(test4);
            //int count = test4.length();
            System.out.println(test6);
            
            String dbstring = test4.trim();
            
            if(dbstring.equalsIgnoreCase("Tables"))
            {
                dbstring = test6.trim();
            }
            
            String findtree_trim = findtree.trim();

            String query_string = "SELECT * FROM " + dbstring + "." + findtree_trim + ";";
            textquery.setText(query_string);
            executequery();
        }

        //textquery.setText(selectedNode.getUserObject().toString());
    }//GEN-LAST:event_bshowActionPerformed

    private void AddColumnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddColumnActionPerformed
        // TODO add your handling code here:

        Object datos[] = new Object[2];

        datos[0] = "";
        datos[1] = "";

        TablaC.addRow(datos);


    }//GEN-LAST:event_AddColumnActionPerformed

    private void CREARTABLAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CREARTABLAActionPerformed
        // TODO add your handling code here:
        String database = DATABOX.getText();
        String nombreT = TABLEBOX.getText();
        String SQLCONSULT = "CREATE SET TABLE " + database + "." + nombreT + ", FALLBACK(";

        for (int i = 0; i < TablaC.getRowCount(); i++) {

            if (i + 1 == TablaC.getRowCount()) {
                SQLCONSULT += TablaC.getValueAt(i, 0).toString() + "\n ";
                SQLCONSULT += TablaC.getValueAt(i, 1).toString() + ")";
            } else {
                SQLCONSULT += TablaC.getValueAt(i, 0).toString() + "\n";
                SQLCONSULT += TablaC.getValueAt(i, 1).toString() + ",";
            }
            System.out.println("valor :" + TablaC.getRowCount());
            System.out.println("valor de i:" + i);
        }

        //SQLCONSULT+=")";
        textquery.setText(SQLCONSULT);


    }//GEN-LAST:event_CREARTABLAActionPerformed

    private void DATABOXActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DATABOXActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DATABOXActionPerformed

    private void REFREActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_REFREActionPerformed
        // TODO add your handling code here:
        refresh(servidor1, name1, password1);
    }//GEN-LAST:event_REFREActionPerformed

    private void AddrowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddrowActionPerformed
        // TODO add your handling code here:

        DefaultTableModel Tabla = new DefaultTableModel();
        int cantColumns = tablequery.getColumnCount();
        Object[] fila = new Object[cantColumns];
        for (int i = 0; i < cantColumns; i++) {
            fila[i] = "";
        }
        Tabla.addRow(fila);
        tablequery.setModel(Tabla);
        System.out.println("entro");

    }//GEN-LAST:event_AddrowActionPerformed

    private void CommitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CommitActionPerformed
        // TODO add your handling code here:
        int tamanofila = tablequery.getRowCount();


    }//GEN-LAST:event_CommitActionPerformed

    private void TriggersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TriggersActionPerformed
        // TODO add your handling code here:
        
        textquery.setText("""
                          CREATE  TRIGGER <Trigger-name><TRIGGER  ACTION> {BEFORE | AFTER | INSTEAD OF}
                            [ ORDER  <sequence-number> ]<TRIGGERING  ACTION > {INSERT | UPDATE | DELETE | INSERT/SELECT}
                            [ OF  (<column-name>, ... ) ] ON <subject-table>
                            REFERENCING  OLD AS <before-imaged-row>
                            NEW AS  <after-image-row>
                            FOR EACH  ROW
                            [ WHEN (optional condition) ]
                            (  <TRIGGERED ACTION> { INSERT | INSERT/SELECT} ; )
                            ;""");
    }//GEN-LAST:event_TriggersActionPerformed

    private void MACROActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MACROActionPerformed
        // TODO add your handling code here:
        textquery.setText("CREATE MACRO <macroname> [(parameter1, parameter2,...)] ( \n" +
"   <sql statements> \n" +
");");
    }//GEN-LAST:event_MACROActionPerformed

    private void STOREDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_STOREDActionPerformed
        // TODO add your handling code here:
        textquery.setText("""
                          CREATE PROCEDURE <procedurename> ( [parameter 1 data type, parameter 2 data type..] ) 
                          BEGIN 
                             <SQL or SPL statements>; 
                          END;""");
    }//GEN-LAST:event_STOREDActionPerformed

    private void bdeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bdeleteActionPerformed
            DefaultMutableTreeNode selectedNode = (DefaultMutableTreeNode) jTreeFolders.getSelectionPath().getLastPathComponent();

            String findtree = selectedNode.getUserObject().toString();
            TreeNode nodeparent = selectedNode.getPreviousNode();
            String test4 = nodeparent.getParent().toString();

            TreeNode test5 = nodeparent.getParent();
            String test6 = test5.getParent().toString();
            System.out.println(test4);
            System.out.println(test6);
            //int count = test4.length();
            //System.out.println(count);

            String dbstring = test4.trim();
            String findtree_trim = findtree.trim();
            
            if(dbstring.equalsIgnoreCase("Tables"))
            {
                dbstring = test6.trim();
            }

            String query_string = "DROP TABLE " + dbstring + "." + findtree_trim + ";";
            textquery.setText(query_string);
            droptable();
    }//GEN-LAST:event_bdeleteActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Workbench.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Workbench.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Workbench.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Workbench.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Workbench().setVisible(true);

            }
        });
    }

    public void refresh(String IP, String user, String pass) {
        String DB_URL = "jdbc:teradata://" + IP;
        String USER = user;
        String PASS = pass;
        String QUERY = "SELECT * FROM DBC.Databases Order by DatabaseName asc;";

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        DefaultTreeModel model = (DefaultTreeModel) jTreeFolders.getModel();
        DefaultMutableTreeNode maintree = new DefaultMutableTreeNode("Database Connection");
        DefaultMutableTreeNode database = new DefaultMutableTreeNode("Databases");
        model.setRoot(maintree);
        maintree.add(database);
        //System.out.println(model.toString());
        //System.out.println(database.toString());
        //DefaultMutableTreeNode database = new DefaultMutableTreeNode("Databases");

        // Open a connection
        try {
            conn = DriverManager.getConnection(DB_URL, USER, PASS);
            stmt = conn.createStatement();
            rs = stmt.executeQuery(QUERY);

            //Agregar Macros a los arreglos
            Statement stmt_macro = conn.createStatement();
            ResultSet rs_macro = stmt_macro.executeQuery("SELECT * FROM DBC.tables where TableKind = 'M' order by DatabaseName asc;");

            ArrayList<String> macros_db;
            macros_db = new ArrayList<>();

            ArrayList<String> macros_string;
            macros_string = new ArrayList<>();

            while (rs_macro.next()) {
                macros_db.add(rs_macro.getString(1));
                macros_string.add(rs_macro.getString(2));
                //System.out.println(rs_macro.getRow());
            }

            //Agregar Procedimiento Almacenado a los arreglos
            Statement stmt_stored_procedure = conn.createStatement();
            ResultSet rs_stored_procedure = stmt_stored_procedure.executeQuery("SELECT * FROM DBC.tables where TableKind = 'P' OR TableKind = 'E' order by DatabaseName asc;");

            ArrayList<String> stored_procedure_db;
            stored_procedure_db = new ArrayList<>();

            ArrayList<String> stored_procedure_string;
            stored_procedure_string = new ArrayList<>();

            while (rs_stored_procedure.next()) {
                stored_procedure_db.add(rs_stored_procedure.getString(1));
                stored_procedure_string.add(rs_stored_procedure.getString(2));
                //System.out.println(rs_stored_procedure.getRow());
            }

            //Agregar Tablas a los arreglos
            Statement stmt_tables = conn.createStatement();
            ResultSet rs_tables = stmt_tables.executeQuery("SELECT * FROM DBC.tables where TableKind = 'T' OR TableKind = 'O' order by DatabaseName asc;");

            ArrayList<String> tables_db;
            tables_db = new ArrayList<>();

            ArrayList<String> tables_string;
            tables_string = new ArrayList<>();

            while (rs_tables.next()) {
                tables_db.add(rs_tables.getString(1));
                tables_string.add(rs_tables.getString(2));
                //System.out.println(rs_tables.getRow());
            }

            //Agregar User-Defined Functions a los arreglos
            Statement stmt_functions = conn.createStatement();
            ResultSet rs_functions = stmt_functions.executeQuery("SELECT * FROM DBC.tables where TableKind = 'C' OR TableKind = 'L' OR TableKind = 'R' OR TableKind = 'F' OR TableKind = 'A' order by DatabaseName asc;");

            ArrayList<String> functions_db;
            functions_db = new ArrayList<>();

            ArrayList<String> functions_string;
            functions_string = new ArrayList<>();

            while (rs_functions.next()) {
                functions_db.add(rs_functions.getString(1));
                functions_string.add(rs_functions.getString(2));
                //System.out.println(rs_functions.getRow());
            }

            //Agregar Vistas a los arreglos
            Statement stmt_views = conn.createStatement();
            ResultSet rs_views = stmt_views.executeQuery("SELECT * FROM DBC.tables where TableKind = 'V' order by DatabaseName asc;");

            ArrayList<String> views_db;
            views_db = new ArrayList<>();

            ArrayList<String> views_string;
            views_string = new ArrayList<>();

            while (rs_views.next()) {
                views_db.add(rs_views.getString(1));
                views_string.add(rs_views.getString(2));
                //System.out.println(rs_views.getRow());
            }

            //int contador = 0;
            // Extract data from result set
            while (rs.next()) {
                //System.out.println(String.format("DatabaseName: %s, CreatorName: %s, Row: %s", rs.getString(1), rs.getString(2),rs.getRow()));
                /*ResultSetMetaData rsmeta = rs.getMetaData();
                int entera = rsmeta.getColumnCount();
                System.out.println(entera);
                
                for(int i = 0; i < entera;i++)
                {
                    System.out.print(" ");
                    System.out.print(rsmeta.getColumnLabel(i+1));
                    System.out.print(" ");
                }
                System.out.println("");*/

                DefaultMutableTreeNode name_db = new DefaultMutableTreeNode(rs.getString(1));
                database.add(name_db);
                DefaultMutableTreeNode indexes = new DefaultMutableTreeNode("Indexes");
                DefaultMutableTreeNode macros = new DefaultMutableTreeNode("Macros");
                DefaultMutableTreeNode stored_procedures = new DefaultMutableTreeNode("Stored Procedures");
                DefaultMutableTreeNode tables = new DefaultMutableTreeNode("Tables");
                DefaultMutableTreeNode user_defined_functions = new DefaultMutableTreeNode("User-Defined Functions");
                DefaultMutableTreeNode views = new DefaultMutableTreeNode("Views");

                name_db.add(indexes);
                //No hay informacion sobre indexes
                name_db.add(macros);
                //Agregar macros al Jtree
                String findmacro = rs.getString(1);

                for (int i = 0; i < macros_db.size(); i++) {

                    if (findmacro.equals(macros_db.get(i))) {
                        //contador++;
                        DefaultMutableTreeNode newmacro = new DefaultMutableTreeNode(macros_string.get(i));
                        macros.add(newmacro);
                    }
                }

                name_db.add(stored_procedures);
                //Agregar Procedimiento Almacenado al Jtree
                String findstored = rs.getString(1);

                for (int i = 0; i < stored_procedure_db.size(); i++) {

                    if (findstored.equals(stored_procedure_db.get(i))) {
                        //contador++;
                        DefaultMutableTreeNode newstored = new DefaultMutableTreeNode(stored_procedure_string.get(i));
                        stored_procedures.add(newstored);
                    }
                }

                name_db.add(tables);
                //Agregar Tablas al Jtree
                String findtable = rs.getString(1);

                for (int i = 0; i < tables_db.size(); i++) {

                    if (findtable.equals(tables_db.get(i))) {
                        //contador++;
                        DefaultMutableTreeNode newtable = new DefaultMutableTreeNode(tables_string.get(i));
                        tables.add(newtable);
                    }
                }

                name_db.add(user_defined_functions);
                //Agregar Tablas al Jtree
                String findfunction = rs.getString(1);

                for (int i = 0; i < functions_db.size(); i++) {

                    if (findfunction.equals(functions_db.get(i))) {
                        //contador++;
                        DefaultMutableTreeNode newfunction = new DefaultMutableTreeNode(functions_string.get(i));
                        user_defined_functions.add(newfunction);
                    }
                }

                name_db.add(views);
                //Agregar Vistas al Jtree
                String findview = rs.getString(1);

                for (int i = 0; i < views_db.size(); i++) {

                    if (findview.equals(views_db.get(i))) {
                        //contador++;
                        DefaultMutableTreeNode newview = new DefaultMutableTreeNode(views_string.get(i));
                        views.add(newview);
                    }
                }
            }

            DefaultMutableTreeNode dbc_tables = new DefaultMutableTreeNode("DBC.tables");
            DefaultMutableTreeNode dbc_views = new DefaultMutableTreeNode("DBC.views");
            DefaultMutableTreeNode dbc_stored_procedures = new DefaultMutableTreeNode("DBC.Stored_Procedures");
            DefaultMutableTreeNode dbc_functions = new DefaultMutableTreeNode("DBC.Functions");
            DefaultMutableTreeNode dbc_triggers = new DefaultMutableTreeNode("DBC.Triggers"); //Vacio
            DefaultMutableTreeNode dbc_indexes = new DefaultMutableTreeNode("DBC.Indexes"); //Rara informacion
            DefaultMutableTreeNode dbc_tablespaces = new DefaultMutableTreeNode("DBC.AllSpace");
            DefaultMutableTreeNode dbc_users = new DefaultMutableTreeNode("DBC.Users");

            DefaultMutableTreeNode dbc_directory = new DefaultMutableTreeNode("DBC Objects");

            maintree.add(dbc_directory);

            dbc_directory.add(dbc_tables);
            dbc_directory.add(dbc_views);
            dbc_directory.add(dbc_stored_procedures);
            dbc_directory.add(dbc_functions);
            dbc_directory.add(dbc_triggers);
            dbc_directory.add(dbc_indexes);
            dbc_directory.add(dbc_tablespaces);
            dbc_directory.add(dbc_users);

            model.reload(database);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Hubo un error con la consulta | ejecucion! ("+e.getMessage()+")", "Error SQL",JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    /* Ignored */
                }
            }
            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException e) {
                    /* Ignored */
                }
            }

        }
    }

    public class Value extends JComboBox {

        Value() {

            addItem("VARCHAR()");
            addItem("CHAR()");
            addItem("INTEGER");
            addItem("REAL");
            addItem("SMALLINT");
            addItem("BYTEINT()");
            addItem("FLOAT()");
            addItem("DECIMAL(,)");
            addItem("DATE");

            setEditable(true);

        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddColumn;
    private javax.swing.JButton Addrow;
    private javax.swing.JButton CREARTABLA;
    private javax.swing.JButton Commit;
    private javax.swing.JTextField DATABOX;
    private javax.swing.JButton Dconnect1;
    private javax.swing.JButton MACRO;
    private javax.swing.JButton REFRE;
    private javax.swing.JButton STORED;
    private javax.swing.JTextField TABLEBOX;
    private javax.swing.JButton Triggers;
    private javax.swing.JButton bclear;
    private javax.swing.JButton bdelete;
    private javax.swing.JButton bexecute;
    private javax.swing.JButton bshow;
    private javax.swing.JTable creacionT;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTree jTreeFolders;
    private javax.swing.JTable tablequery;
    private javax.swing.JTextArea textquery;
    // End of variables declaration//GEN-END:variables
}
