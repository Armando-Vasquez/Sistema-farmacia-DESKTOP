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
public class FormCategorias extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormCategorias.class.getName());

    DefaultTableModel dibujo;
    private boolean modoEdicion = false;
    private boolean creandoNuevo = false;

    /**
     * Creates new form FormCategorias
     */
    public FormCategorias() {
        initComponents();

        this.setLocationRelativeTo(null);

        dibujo = new DefaultTableModel();

        dibujo.addColumn("Codigo");
        dibujo.addColumn("Nombre");
        dibujo.addColumn("Descripcion");

        TablaCat.setModel(dibujo);

        cargarCategorias();
        setModoNuevo(false);

        // Deshabilitar campos al inicio
        txtCodigo.setEnabled(false);
        txtNombre.setEnabled(false);
        txtDescripcion.setEnabled(false);
        btnEditar.setEnabled(false);

    }

    // Metodo para realizar la busqueda de las categorias
    private void realizarBusqueda() {
        String codigo = txtCodigo.getText().trim();

        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un código para buscar");
            return;
        }

        // Obtener todas las categorías
        JSONArray arr = ApiClient.getArray("categorias/");

        boolean encontrado = false;
        for (int i = 0; i < arr.length(); i++) {
            JSONObject o = arr.getJSONObject(i);
            // Comparar el código de la categoría
            if (codigo.equals(o.optString("cod_categoria", ""))) {
                txtNombre.setText(o.optString("nombre_categorias", ""));
                txtDescripcion.setText(o.optString("desc_categ", ""));

                // Deshabilitar el campo de código y habilitar botones
                deshabilitartxt();

                btnEditar.setEnabled(true);
                btnGuardar.setText("Nuevo");
                btnBuscar.setText("Buscar");

                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            JOptionPane.showMessageDialog(this, "Categoría no encontrada");
            txtCodigo.setText("");
            txtCodigo.requestFocus();
        }
    }

    // Metodo para obtener las categorias
    private void cargarCategorias() {
        JSONArray arr = ApiClient.getArray("categorias/");

        if (arr.length() == 0) {
            logger.warning("No hay categorias o error en la API");
            return;
        }

        // Limpiar tabla antes de cargar
        dibujo.setRowCount(0);

        for (int i = 0; i < arr.length(); i++) {
            JSONObject o = arr.getJSONObject(i);

            Object[] fila = {
                o.optString("cod_categoria", ""),
                o.optString("nombre_categorias", ""),
                o.optString("desc_categ", ""),};

            dibujo.addRow(fila);
        }
    }

    private void setModoNuevo(boolean nuevo) {
        creandoNuevo = nuevo;
        // botón que inicialmente dice "Nuevo" pasa a "Guardar" cuando nuevo=true
        btnGuardar.setText(nuevo ? "Guardar" : "Nuevo");
        // botón buscar cambia a "Cancelar" mientras estamos creando
        btnBuscar.setText(nuevo ? "Cancelar" : "Buscar");

        // habilitar/deshabilitar campos según el modo
        txtCodigo.setEnabled(nuevo);
        txtNombre.setEnabled(nuevo);
        txtDescripcion.setEnabled(nuevo);

        // si salimos del modo nuevo limpiamos campos
        if (!nuevo) {
            limpiarCampos();
        } else {
            txtCodigo.requestFocus();
        }
    }

    private void deshabilitartxt() {
        txtCodigo.setEnabled(false);
        txtDescripcion.setEnabled(false);
        txtNombre.setEnabled(false);
    }

    private void limpiarCampos() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtDescripcion.setText("");
    }

    private boolean validarCampos() {
        
        String codigo = txtCodigo.getText().trim();
        if (codigo.length() != 5 || !codigo.matches("[a-zA-Z0-9]{5}")) {
            JOptionPane.showMessageDialog(this, 
                "El código debe tener exactamente 5 caracteres", 
                "Código inválido", 
                JOptionPane.ERROR_MESSAGE);
            txtCodigo.requestFocus();
            return false;
        }
        
        if (txtCodigo.getText().trim().isEmpty() || txtNombre.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Código y Nombre son obligatorios");
            return false;
        }
        return true;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tableCat = new javax.swing.JScrollPane();
        TablaCat = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDescripcion = new javax.swing.JTextArea();
        btnGuardar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        txtCodigo = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        btnRegresar = new javax.swing.JButton();
        btnRefrescarCat = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1100, 600));
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        TablaCat.setModel(new javax.swing.table.DefaultTableModel(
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
        tableCat.setViewportView(TablaCat);

        jLabel1.setText("Codigo:");

        jLabel2.setText("Nombre:");

        jLabel3.setText("Descripcion:");

        txtDescripcion.setColumns(20);
        txtDescripcion.setRows(5);
        jScrollPane1.setViewportView(txtDescripcion);

        btnGuardar.setText("Nuevo");
        btnGuardar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);

        btnEditar.setText("Editar");
        btnEditar.addActionListener(this::btnEditarActionPerformed);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel4.setText("Lista de Categorias");

        btnRegresar.setText("Regresar");
        btnRegresar.addActionListener(this::btnRegresarActionPerformed);

        btnRefrescarCat.setText("Refrescar");
        btnRefrescarCat.addActionListener(this::btnRefrescarCatActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel3)
                        .addComponent(jLabel2)
                        .addComponent(jLabel1)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(btnGuardar)
                            .addGap(18, 18, 18)
                            .addComponent(btnBuscar)
                            .addGap(18, 18, 18)
                            .addComponent(btnEditar))
                        .addComponent(txtCodigo)
                        .addComponent(txtNombre)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 263, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnRegresar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnRefrescarCat)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 109, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(tableCat, javax.swing.GroupLayout.PREFERRED_SIZE, 636, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(19, 19, 19))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(tableCat, javax.swing.GroupLayout.PREFERRED_SIZE, 436, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(43, 43, 43)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel3)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(72, 72, 72)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnGuardar)
                            .addComponent(btnBuscar)
                            .addComponent(btnEditar))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnRegresar)
                            .addComponent(btnRefrescarCat))))
                .addContainerGap(21, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // TODO add your handling code here:

        // 1 modo edición 
        if (modoEdicion) {
            if (!validarCampos()) {
                return;
            }
            JSONObject obj = new JSONObject();
            // opcional incluir cod en body si tu API lo requiere
            obj.put("cod_categoria", txtCodigo.getText().trim().toUpperCase());
            obj.put("nombre_categorias", txtNombre.getText().trim());
            obj.put("desc_categ", txtDescripcion.getText().trim());

            boolean ok = ApiClient.putJson("categorias/" + txtCodigo.getText().trim(), obj);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Categoría actualizada correctamente");
                cargarCategorias();
                modoEdicion = false;
                deshabilitartxt();
                btnGuardar.setText("Nuevo");
                btnBuscar.setText("Buscar");
                btnEditar.setEnabled(false);
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar la categoría");
            }
            return;
        }

        // 2) buscar desde el boton guardar
        if ("Buscar".equals(btnGuardar.getText())) {
            realizarBusqueda();
            return;
        }

        // 3) entrar en el modo nuevo
        if (!creandoNuevo) {
            setModoNuevo(true);
            limpiarCampos();
            return;
        }

        // 4) Crear una nueva cat
        if (!validarCampos()) {
            return;
        }
        JSONArray arrExist = ApiClient.getArray("categorias/");
        String codigoNuevo = txtCodigo.getText().trim().toUpperCase();
        for (int i = 0; i < arrExist.length(); i++) {
            JSONObject o = arrExist.getJSONObject(i);
            if (codigoNuevo.equals(o.optString("cod_categoria", ""))) {
                JOptionPane.showMessageDialog(this, "El código de categoría ya existe. Elija otro código");
                txtCodigo.requestFocus();
                return;
            }
        }
        JSONObject obj = new JSONObject();
        obj.put("cod_categoria", codigoNuevo);
        obj.put("nombre_categorias", txtNombre.getText().trim());
        obj.put("desc_categ", txtDescripcion.getText().trim());

        boolean ok = ApiClient.postJson("categorias/", obj);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Categoría creada correctamente");
            cargarCategorias();
            setModoNuevo(false);
        } else {
            JOptionPane.showMessageDialog(this, "Error al crear la categoría");
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        // TODO add your handling code here:

        // Si el botón dice "Buscar", activar modo búsqueda
        if ("Buscar".equals(btnBuscar.getText())) {
            btnGuardar.setText("Buscar");
            btnBuscar.setText("Cancelar");
            limpiarCampos();

            txtCodigo.setEnabled(true);
            txtNombre.setEnabled(false);
            txtDescripcion.setEnabled(false);

            btnEditar.setEnabled(false);
            btnGuardar.setEnabled(true);

            txtCodigo.requestFocus();

            creandoNuevo = false;
            modoEdicion = false;
            return;
        }

        // Si el botón dice "Cancelar", cancelar operación actual
        if ("Cancelar".equals(btnBuscar.getText())) {
            setModoNuevo(false);
            btnEditar.setEnabled(false);
            btnGuardar.setEnabled(true);
            modoEdicion = false;
            creandoNuevo = false;

            deshabilitartxt();
            return;
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        // TODO add your handling code here:

        // Activar modo edición
        modoEdicion = true;
        creandoNuevo = false;

        btnGuardar.setText("Guardar");
        btnBuscar.setText("Cancelar");

        txtCodigo.setEnabled(false);
        txtNombre.setEnabled(true);
        txtDescripcion.setEnabled(true);

        btnEditar.setEnabled(false);
        btnGuardar.setEnabled(true);

        txtNombre.requestFocus();
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        // TODO add your handling code here:
        FormGeneral f1 = new FormGeneral();
        f1.setVisible(true);
        this.dispose();  // Cerrar este formulario
    }//GEN-LAST:event_btnRegresarActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        // TODO add your handling code here:
    }//GEN-LAST:event_formWindowClosing

    private void btnRefrescarCatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefrescarCatActionPerformed
        // TODO add your handling code here:
        cargarCategorias();
    }//GEN-LAST:event_btnRefrescarCatActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new FormCategorias().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable TablaCat;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnRefrescarCat;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane tableCat;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextArea txtDescripcion;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
