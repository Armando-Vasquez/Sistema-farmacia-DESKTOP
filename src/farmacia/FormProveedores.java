/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package farmacia;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author pc gamer
 */
public class FormProveedores extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormProveedores.class.getName());

    DefaultTableModel dibujo;
    private boolean modoEdicion = false;
    private boolean creandoNuevo = false;

    /**
     * Creates new form FormProveedores
     */
    public FormProveedores() {
        initComponents();

        this.setLocationRelativeTo(null);
        
        dibujo = new DefaultTableModel();

        dibujo.addColumn("Codigo");
        dibujo.addColumn("Nombre");
        dibujo.addColumn("Direccion");
        dibujo.addColumn("Telefono");
        dibujo.addColumn("Nombre Contacto");
        dibujo.addColumn("Correo");
        dibujo.addColumn("Comentarios");

        TablaProv.setModel(dibujo);

        cargarProveedores();
        deshabilitartxt();

        btnEditar.setEnabled(false);
        btnGuardar.setText("Nuevo");
        btnBuscar.setText("Buscar");

    }

    //Metodo para obtener los proveedores
    private void cargarProveedores() {
        JSONArray arr = ApiClient.getArray("proveedores/");
        if (arr.length() == 0) {
            logger.warning("No hay proveedores o error en la API");
            return;
        }
        // Limpiar tabla 
        dibujo.setRowCount(0);

        for (int i = 0; i < arr.length(); i++) {
            JSONObject o = arr.getJSONObject(i);

            Object[] fila = {
                o.optString("cod_proveedor", ""),
                o.optString("nombre_prov", ""),
                o.optString("direccion", ""),
                o.optString("telefono", ""),
                o.optString("nombreContacto", ""),
                o.optString("correo", ""),
                o.optString("comentarios", ""),};

            dibujo.addRow(fila);
        }
    }

    //Metodos auxiliares
    private boolean validarCampos() {
        
        String codigo = txtCodProv.getText().trim();
        if (codigo.length() != 5 || !codigo.matches("[a-zA-Z0-9]{5}")) {
            JOptionPane.showMessageDialog(this, 
                "El código debe tener exactamente 5 caracteres", 
                "Código inválido", 
                JOptionPane.ERROR_MESSAGE);
            txtCodProv.requestFocus();
            return false;
        }
        
        if (txtCodProv.getText().trim().isEmpty() || txtNombreProv.getText().trim().isEmpty() || txtDireccionProv.getText().trim().isEmpty()
                || txtTelefonoProv.getText().trim().isEmpty() || txtContactoProv.getText().trim().isEmpty()
                || txtCorreoProv.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son necesarios son obligatorios");
            return false;
        }
        return true;
    }

    public void deshabilitartxt() {
        txtCodProv.setEnabled(false);
        txtNombreProv.setEnabled(false);
        txtDireccionProv.setEnabled(false);
        txtComentariosProv.setEnabled(false);
        txtTelefonoProv.setEnabled(false);
        txtContactoProv.setEnabled(false);
        txtCorreoProv.setEnabled(false);
    }

    public void Limpiar() {
        txtCodProv.setText("");
        txtDireccionProv.setText("");
        txtTelefonoProv.setText("");
        txtContactoProv.setText("");
        txtComentariosProv.setText("");
        txtNombreProv.setText("");
        txtCorreoProv.setText("");
    }

    private void setModoNuevo(boolean nuevo) {
        creandoNuevo = nuevo;
        // botón que inicialmente dice "Nuevo" pasa a "Guardar" cuando nuevo = true
        btnGuardar.setText(nuevo ? "Guardar" : "Nuevo");
        // botón buscar cambia a "Cancelar" mientras estamos creando
        btnBuscar.setText(nuevo ? "Cancelar" : "Buscar");

        // habilitar/deshabilitar campos según el modo
        txtCodProv.setEnabled(nuevo);
        txtNombreProv.setEnabled(nuevo);
        txtDireccionProv.setEnabled(nuevo);
        txtTelefonoProv.setEnabled(nuevo);
        txtContactoProv.setEnabled(nuevo);
        txtComentariosProv.setEnabled(nuevo);
        txtCorreoProv.setEnabled(nuevo);

        // si salimos del modo nuevo se limpian los campos
        if (!nuevo) {
            Limpiar();
        } else {
            txtCodProv.requestFocus();
        }
    }

    private void realizarBusqueda() {
        String codigo = txtCodProv.getText().trim();

        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un código para buscar");
            return;
        }

        // Obtenemos todas las categorías en un JsonArray
        JSONArray arr = ApiClient.getArray("proveedores/");

        boolean encontrado = false;
        for (int i = 0; i < arr.length(); i++) {
            JSONObject o = arr.getJSONObject(i);
            // Comparar el código de la categoría
            if (codigo.equals(o.optString("cod_proveedor", ""))) {
                txtNombreProv.setText(o.optString("nombre_prov", ""));
                txtDireccionProv.setText(o.optString("direccion", ""));
                txtTelefonoProv.setText(o.optString("telefono", ""));
                txtContactoProv.setText(o.optString("nombreContacto", ""));
                txtCorreoProv.setText(o.optString("correo"));
                txtComentariosProv.setText(o.optString("comentarios", ""));

                // Deshabilitar el campo de código y habilitar botones
                deshabilitartxt();

                txtCodProv.setEnabled(false);
                btnEditar.setEnabled(true);
                btnGuardar.setText("Nuevo");
                btnBuscar.setText("Buscar");

                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            JOptionPane.showMessageDialog(this, "Categoría no encontrada");
            txtCodProv.setText("");
            txtCodProv.requestFocus();
        }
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
        TablaProv = new javax.swing.JTable();
        btnGuardar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        txtCodProv = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtDireccionProv = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtTelefonoProv = new javax.swing.JTextField();
        txtContactoProv = new javax.swing.JTextField();
        txtNombreProv = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtCorreoProv = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtComentariosProv = new javax.swing.JTextArea();
        btnRegresar = new javax.swing.JButton();
        btnRefrescarProv = new javax.swing.JButton();

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1239, 650));

        TablaProv.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(TablaProv);

        btnGuardar.setText("Nuevo");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);

        btnEditar.setText("Editar");
        btnEditar.addActionListener(this::btnEditarActionPerformed);

        jLabel1.setText("Codigo:");

        jLabel2.setText("Nombre:");

        jLabel3.setText("Dirección:");

        jLabel4.setText("Telefono:");

        jLabel5.setText("Contacto:");

        jLabel6.setText("Comentarios:");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel7.setText("Lista de Proveedores");

        jLabel8.setText("Correo");

        txtComentariosProv.setColumns(20);
        txtComentariosProv.setRows(5);
        jScrollPane2.setViewportView(txtComentariosProv);

        btnRegresar.setText("Regresar");
        btnRegresar.addActionListener(this::btnRegresarActionPerformed);

        btnRefrescarProv.setText("Refrescar");
        btnRefrescarProv.addActionListener(this::btnRefrescarProvActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(35, 35, 35))
                                        .addComponent(jLabel3))
                                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtCodProv, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNombreProv, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtTelefonoProv, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtDireccionProv, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(40, 40, 40)
                                .addComponent(txtContactoProv, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(19, 19, 19)
                                .addComponent(txtCorreoProv, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane2))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnRegresar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnRefrescarProv))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnGuardar)
                                .addGap(18, 18, 18)
                                .addComponent(btnBuscar)
                                .addGap(18, 18, 18)
                                .addComponent(btnEditar)))))
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 812, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel1)
                            .addComponent(txtCodProv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(27, 27, 27)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtNombreProv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(27, 27, 27)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(txtDireccionProv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(33, 33, 33)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTelefonoProv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addGap(35, 35, 35)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(txtContactoProv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(txtCorreoProv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(35, 35, 35)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(jScrollPane2)))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 441, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 131, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar)
                    .addComponent(btnBuscar)
                    .addComponent(btnEditar))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegresar)
                    .addComponent(btnRefrescarProv))
                .addGap(20, 20, 20))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed

        // 1 Modo edición 
        if (modoEdicion) {
            if (!validarCampos()) {
                return;
            }
            JSONObject obj = new JSONObject();
            obj.put("nombre_prov", txtNombreProv.getText().trim());
            obj.put("direccion", txtDireccionProv.getText().trim());
            obj.put("telefono", txtTelefonoProv.getText().trim());
            obj.put("nombreContacto", txtContactoProv.getText().trim());
            obj.put("correo", txtCorreoProv.getText().trim());
            obj.put("comentarios", txtComentariosProv.getText().trim());

            boolean ok = ApiClient.putJson("proveedores/" + txtCodProv.getText().trim(), obj);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Proveedor actualizado correctamente");
                cargarProveedores();
                modoEdicion = false;
                setModoNuevo(false);
                deshabilitartxt();
                btnEditar.setEnabled(false);
                Limpiar();
                
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar el proveedor");
            }
            return;
        }

        // 2) Buscar desde el botón guardar
        if ("Buscar".equals(btnGuardar.getText())) {
            realizarBusqueda();
            return;
        }

        // 3) Entrar en el modo nuevo
        if (!creandoNuevo) {
            setModoNuevo(true);
            return;
        }

        // 4) Crear un nuevo prove
        if (!validarCampos()) {
            return;
        }
        JSONObject obj = new JSONObject();

        JSONArray arrExist = ApiClient.getArray("proveedores/");
        String codigoNuevo = txtCodProv.getText().trim().toUpperCase();
        for (int i = 0; i < arrExist.length(); i++) {
            JSONObject o = arrExist.getJSONObject(i);
            if (codigoNuevo.equals(o.optString("cod_proveedor", ""))) {
                JOptionPane.showMessageDialog(this, "El código del proveedor ya existe. Elija otro código");
                txtCodProv.requestFocus();
                return;
            }
        }
        obj.put("cod_proveedor", txtCodProv.getText().trim().toUpperCase());
        obj.put("nombre_prov", txtNombreProv.getText().trim());
        obj.put("direccion", txtDireccionProv.getText().trim());
        obj.put("telefono", txtTelefonoProv.getText().trim());
        obj.put("nombreContacto", txtContactoProv.getText().trim());
        obj.put("correo", txtCorreoProv.getText().trim());
        obj.put("comentarios", txtComentariosProv.getText().trim());

        boolean ok = ApiClient.postJson("proveedores/", obj);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Proveedor creado correctamente");
            cargarProveedores();
            setModoNuevo(false);
        } else {
            JOptionPane.showMessageDialog(this, "Error al crear el proveedor");
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed

        if ("Buscar".equals(btnBuscar.getText())) {
            // Entrar en modo búsqueda: habilita solo el campo código
            btnGuardar.setText("Buscar");
            btnBuscar.setText("Cancelar");
            Limpiar();

            txtCodProv.setEnabled(true);
            txtNombreProv.setEnabled(false);
            txtDireccionProv.setEnabled(false);
            txtTelefonoProv.setEnabled(false);
            txtContactoProv.setEnabled(false);
            txtCorreoProv.setEnabled(false);
            txtComentariosProv.setEnabled(false);

            btnEditar.setEnabled(false);
            btnGuardar.setEnabled(true);

            txtCodProv.requestFocus();
            return;
        }

        if ("Cancelar".equals(btnBuscar.getText())) {
            // Cancelar: volver al estado inicial
            setModoNuevo(false);
            btnEditar.setEnabled(false);
            btnGuardar.setEnabled(true);
            modoEdicion = false;
            creandoNuevo = false;

            // Deshabilitar todos los campos
            deshabilitartxt();
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        // TODO add your handling code here:
        modoEdicion = true;
        creandoNuevo = false;

        btnGuardar.setText("Guardar");
        btnBuscar.setText("Cancelar");

        txtCodProv.setEnabled(false);
        txtNombreProv.setEnabled(true);
        txtDireccionProv.setEnabled(true);
        txtTelefonoProv.setEnabled(true);
        txtContactoProv.setEnabled(true);
        txtCorreoProv.setEnabled(true);
        txtComentariosProv.setEnabled(true);

        btnEditar.setEnabled(false);
        btnGuardar.setEnabled(true);

        txtNombreProv.requestFocus();
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        // TODO add your handling code here:
        FormGeneral f1 = new FormGeneral();
        f1.setVisible(true);
        this.dispose();  // Cerrar este formulario
    }//GEN-LAST:event_btnRegresarActionPerformed

    private void btnRefrescarProvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefrescarProvActionPerformed
        // TODO add your handling code here:
        cargarProveedores();
    }//GEN-LAST:event_btnRefrescarProvActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FormProveedores().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable TablaProv;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnRefrescarProv;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField txtCodProv;
    private javax.swing.JTextArea txtComentariosProv;
    private javax.swing.JTextField txtContactoProv;
    private javax.swing.JTextField txtCorreoProv;
    private javax.swing.JTextField txtDireccionProv;
    private javax.swing.JTextField txtNombreProv;
    private javax.swing.JTextField txtTelefonoProv;
    // End of variables declaration//GEN-END:variables
}
