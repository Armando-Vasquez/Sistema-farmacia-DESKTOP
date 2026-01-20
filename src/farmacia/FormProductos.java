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
public class FormProductos extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormProductos.class.getName());

    DefaultTableModel dibujo;
    private boolean modoEdicion = false;
    private boolean creandoNuevo = false;

    /**
     * Creates new form FormProductos
     */
    public FormProductos() {
        initComponents();

        this.setLocationRelativeTo(null);
        
        CmbCategoria.removeAllItems();
        CmbProveedor.removeAllItems();

        txtCodigo.setEnabled(false);

        dibujo = new DefaultTableModel();

        dibujo.addColumn("Codigo Producto");
        dibujo.addColumn("Codigo Proveedor");
        dibujo.addColumn("Codigo Categoria");
        dibujo.addColumn("Nombre Producto");
        dibujo.addColumn("Descripcion");
        dibujo.addColumn("Cantidad");
        dibujo.addColumn("Precio");
        dibujo.addColumn("Estado");

        TablaProductos.setModel(dibujo);

        // Cargar Combobox  
        cargarCategorias();
        cargarProveedores();
        cargarEstado();
        cargarFiltroEstado();

        // Cargar datos desde la API
        cargarProductos();
        deshabilitartxt();
        btnEditar.setEnabled(false);
        
        btnFiltroCancelar.setEnabled(false);
        cbbFiltroEstado.setEnabled(false);
    }

    //Metodo para cargar los productos 
    private void cargarProductos() {
        JSONArray arr = ApiClient.getArray("producto/");

        if (arr.length() == 0) {
            logger.warning("No hay productos o error en la API");
            return;
        }

        // Limpiar tabla antes de cargar
        dibujo.setRowCount(0);

        for (int i = 0; i < arr.length(); i++) {
            JSONObject o = arr.getJSONObject(i);

            String estadoTexto = o.optInt("estado", 1) == 1 ? "Activo" : "Inactivo";

            Object[] fila = {
                o.optString("cod_producto", ""),
                o.optString("cod_proveedor", ""),
                o.optString("cod_categoria", ""),
                o.optString("nombre_producto", ""),
                o.optString("desc_prod", ""),
                o.optString("cantidad_prod", ""),
                o.optString("precio", ""),
                estadoTexto
            };

            dibujo.addRow(fila);
        }
    }

    // Método para cargar categorías en el ComboBox
    private void cargarCategorias() {
        JSONArray arr = ApiClient.getArray("categorias/");

        CmbCategoria.removeAllItems();
        CmbCategoria.addItem("-- Seleccione Categoría --");  // Opción por defecto

        if (arr.length() == 0) {
            logger.warning("No hay categorías disponibles");
            return;
        }

        for (int i = 0; i < arr.length(); i++) {
            JSONObject o = arr.getJSONObject(i);
            String codigo = o.optString("cod_categoria", "");
            String nombre = o.optString("nombre_categorias", "");

            // Formato: "COD001 - Nombre Categoría"
            String item = codigo + " - " + nombre;
            CmbCategoria.addItem(item);
        }
    }

    // Metodo para cargar el estado
    private void cargarEstado() {
        //JSONArray arr = ApiClient.getArray("producto");
        CmbEstado.removeAllItems();
        CmbEstado.addItem("-- Seleccionar Estado --");
        CmbEstado.addItem("1 - Activo");
        CmbEstado.addItem("0 - Inactivo");

    }

    // Método para cargar proveedores en el ComboBox
    private void cargarProveedores() {
        JSONArray arr = ApiClient.getArray("proveedores/");

        CmbProveedor.removeAllItems();
        CmbProveedor.addItem("-- Seleccione Proveedor --");  // Opción por defecto

        if (arr.length() == 0) {
            logger.warning("No hay proveedores disponibles");
            return;
        }

        for (int i = 0; i < arr.length(); i++) {
            JSONObject o = arr.getJSONObject(i);
            String codigo = o.optString("cod_proveedor", "");
            String nombre = o.optString("nombre_prov", "");

            // Formato: "PROV001 - Nombre Proveedor"
            String item = codigo + " - " + nombre;
            CmbProveedor.addItem(item);
        }
    }
    
    private void cargarFiltroEstado() {
        cbbFiltroEstado.removeAllItems();
        cbbFiltroEstado.addItem("-- Seleccionar Estado --");
        cbbFiltroEstado.addItem("1 - Activo");
        cbbFiltroEstado.addItem("0 - Inactivo");
    }

    // Método auxiliar para seleccionar un item en el ComboBox por su código
    private void seleccionarEnCombo(javax.swing.JComboBox<String> combo, String codigo) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            String item = combo.getItemAt(i);
            if (item.startsWith(codigo + " - ")) {
                combo.setSelectedIndex(i);
                return;
            }
        }
        // Si no encuentra el código, dejar en la posición por defecto
        combo.setSelectedIndex(0);
    }

    //Metodo auxiliar para extraer el estado 
    private String extraerEstado() {
        String seleccion = (String) CmbEstado.getSelectedItem();
        if (seleccion == null || seleccion.startsWith("--")) {
            return null;
        }
        // Devuelve "1" o "0"
        return seleccion.split(" - ")[0];
    }

    // Método auxiliar para extraer solo el código del ComboBox
    private String extraerCodigoCategoria() {
        String seleccion = (String) CmbCategoria.getSelectedItem();
        if (seleccion == null || seleccion.startsWith("--")) {
            return null;
        }
        // Extraer solo el código antes del " - "
        return seleccion.split(" - ")[0];
    }

    // Método auxiliar para extraer solo el código del proveedor
    private String extraerCodigoProveedor() {
        String seleccion = (String) CmbProveedor.getSelectedItem();
        if (seleccion == null || seleccion.startsWith("--")) {
            return null;
        }
        return seleccion.split(" - ")[0];
    }

    private void seleccionarEstado(int estado) {
        if (estado == 1) {
            CmbEstado.setSelectedItem("1 - Activo");
        } else if (estado == 0) {
            CmbEstado.setSelectedItem("0 - Inactivo");
        } else {
            CmbEstado.setSelectedIndex(0);
        }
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
        
        if (txtCodigo.getText().trim().isEmpty()
                || txtNombre.getText().trim().isEmpty()
                || txtPrecio.getText().trim().isEmpty()
                || txtDescripcion.getText().trim().isEmpty()
                || txtStock.getText().trim().isEmpty()
                || extraerCodigoCategoria() == null
                || extraerCodigoProveedor() == null
                || extraerEstado() == null) {

            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios");
            return false;
        }

        // Validar que precio y stock sean números
        try {
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            int stock = Integer.parseInt(txtStock.getText().trim());
            
            if (stock < 0) {
                JOptionPane.showMessageDialog(this, 
                    "La cantidad no puede ser menor que 0", 
                    "Cantidad inválida", 
                    JOptionPane.ERROR_MESSAGE);
                txtStock.requestFocus();
                return false;
            }

            if (stock > 250) {
                JOptionPane.showMessageDialog(this, 
                    "La cantidad no puede superar los 250 productos", 
                    "Cantidad inválida", 
                    JOptionPane.ERROR_MESSAGE);
                txtStock.requestFocus();
                return false;
            }
            
            if (precio < 0) {
                JOptionPane.showMessageDialog(this, 
                    "El precio debe ser mayor o igual a 0", 
                    "Precio inválido", 
                    JOptionPane.ERROR_MESSAGE);
                txtPrecio.requestFocus();
                return false;
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Precio y Stock deben ser números válidos");
            return false;
        }

        return true;
    }

    public void deshabilitartxt() {
        txtCodigo.setEnabled(false);
        txtNombre.setEnabled(false);
        txtPrecio.setEnabled(false);
        txtStock.setEnabled(false);
        txtDescripcion.setEnabled(false);
        CmbCategoria.setEnabled(false);
        CmbProveedor.setEnabled(false);
        CmbEstado.setEnabled(false);
    }

    public void Limpiar() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtPrecio.setText("");
        txtStock.setText("");
        txtDescripcion.setText("");

    }

    
    private void setModoNuevo(boolean nuevo) {
        creandoNuevo = nuevo;
        // botón que inicialmente dice "Nuevo" pasa a "Guardar" cuando nuevo = true
        btnGuardar.setText(nuevo ? "Guardar" : "Nuevo");
        // botón buscar cambia a "Cancelar" mientras estamos creando
        btnBuscar.setText(nuevo ? "Cancelar" : "Buscar");

        // habilitar/deshabilitar campos según el modo
        txtCodigo.setEnabled(nuevo);
        txtNombre.setEnabled(nuevo);
        txtPrecio.setEnabled(nuevo);
        txtStock.setEnabled(nuevo);
        txtDescripcion.setEnabled(nuevo);
        CmbCategoria.setEnabled(nuevo);
        CmbProveedor.setEnabled(nuevo);
        CmbEstado.setEnabled(nuevo);

        // si salimos del modo nuevo limpiamos campos
        if (!nuevo) {
            Limpiar();
        } else {
            txtCodigo.requestFocus();
        }

    }
   
    private void realizarBusqueda() {
        String codigo = txtCodigo.getText().trim();

        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un código para buscar.");
            return;
        }

        // endpoint
        JSONArray arr = ApiClient.getArray("producto/");

        boolean encontrado = false;
        for (int i = 0; i < arr.length(); i++) {
            JSONObject o = arr.getJSONObject(i);

            // Comparar el código del producto
            if (codigo.equals(o.optString("cod_producto", ""))) {
                //Asignar los valores a los campos
                txtNombre.setText(o.optString("nombre_producto", ""));
                txtPrecio.setText(o.optString("precio", ""));
                txtStock.setText(o.optString("cantidad_prod", ""));
                txtDescripcion.setText(o.optString("desc_prod", ""));

                // Seleccionar categoría en el ComboBox
                String codCategoria = o.optString("cod_categoria", "");
                seleccionarEnCombo(CmbCategoria, codCategoria);

                // Seleccionar proveedor en el ComboBox
                String codProveedor = o.optString("cod_proveedor", "");
                seleccionarEnCombo(CmbProveedor, codProveedor);

                //Sellecionar estado en el Cmb
                int estado = o.optInt("estado", 1);
                seleccionarEstado(estado);

                // Deshabilitar campos y habilitar botón editar
                deshabilitartxt();
                btnEditar.setEnabled(true);
                btnGuardar.setText("Nuevo");
                btnBuscar.setText("Buscar");
                

                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            JOptionPane.showMessageDialog(this, "Producto no encontrado");
            txtCodigo.setText("");
            txtCodigo.requestFocus();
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

        jScrollPane1 = new javax.swing.JScrollPane();
        TablaProductos = new javax.swing.JTable();
        btnGuardar = new javax.swing.JButton();
        btnRefrescar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtDescripcion = new javax.swing.JTextArea();
        jLabel5 = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtStock = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        CmbCategoria = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        CmbProveedor = new javax.swing.JComboBox<>();
        btnEditar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnRegresar = new javax.swing.JButton();
        CmbEstado = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        cbbFiltroEstado = new javax.swing.JComboBox<>();
        btnFiltrar = new javax.swing.JButton();
        btnFiltroCancelar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1400, 760));

        TablaProductos.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(TablaProductos);

        btnGuardar.setText("Nuevo");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);

        btnRefrescar.setText("Refrescar");
        btnRefrescar.addActionListener(this::btnRefrescarActionPerformed);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setText("Lista de Productos");

        txtCodigo.addActionListener(this::txtCodigoActionPerformed);

        jLabel2.setText("Codigo:");

        jLabel3.setText("Nombre:");

        jLabel4.setText("Descripcion:");

        txtDescripcion.setColumns(20);
        txtDescripcion.setRows(5);
        jScrollPane2.setViewportView(txtDescripcion);

        jLabel5.setText("Precio:");

        jLabel6.setText("Stock:");

        jLabel7.setText("Categoria:");

        CmbCategoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel8.setText("Proveedor:");

        CmbProveedor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnEditar.setText("Editar");
        btnEditar.addActionListener(this::btnEditarActionPerformed);

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);

        btnRegresar.setText("Regresar");
        btnRegresar.addActionListener(this::btnRegresarActionPerformed);

        CmbEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel9.setText("Estado:");

        jLabel10.setText("Filtrar por estado: ");

        cbbFiltroEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnFiltrar.setText("Filtro");
        btnFiltrar.addActionListener(this::btnFiltrarActionPerformed);

        btnFiltroCancelar.setText("Cancelar");
        btnFiltroCancelar.addActionListener(this::btnFiltroCancelarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbbFiltroEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addComponent(btnFiltrar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnFiltroCancelar))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(1, 1, 1)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(txtNombre, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtPrecio, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtStock, javax.swing.GroupLayout.Alignment.LEADING))
                                        .addGap(28, 28, 28))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(btnBuscar)
                                                .addGap(18, 18, 18)
                                                .addComponent(btnEditar))
                                            .addComponent(jLabel6)
                                            .addComponent(jLabel5)
                                            .addComponent(CmbProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel8)
                                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(btnRegresar)
                                                .addGap(18, 18, 18)
                                                .addComponent(btnRefrescar))
                                            .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(CmbCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(jLabel7))
                                                .addGap(54, 54, 54)
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jLabel9)
                                                    .addComponent(CmbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                            .addComponent(jLabel4))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 61, Short.MAX_VALUE))))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtCodigo)
                                .addGap(28, 28, 28))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 867, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(33, 33, 33))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel10)
                    .addComponent(cbbFiltroEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFiltrar)
                    .addComponent(btnFiltroCancelar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtStock, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(jLabel9))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(CmbCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(CmbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(CmbProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnGuardar)
                            .addComponent(btnBuscar)
                            .addComponent(btnEditar))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnRegresar)
                            .addComponent(btnRefrescar)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 554, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(40, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRefrescarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefrescarActionPerformed
        // TODO add your handling code here:
        cargarProductos();
    }//GEN-LAST:event_btnRefrescarActionPerformed

    private void txtCodigoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodigoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCodigoActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // TODO add your handling code here:

        // 1) Modo edición
        if (modoEdicion) {
            if (!validarCampos()) {
                return;
            }

            JSONObject obj = new JSONObject();
            obj.put("cod_producto", txtCodigo.getText().trim().toUpperCase());
            obj.put("cod_proveedor", extraerCodigoProveedor());
            obj.put("cod_categoria", extraerCodigoCategoria());
            obj.put("nombre_producto", txtNombre.getText().trim());
            obj.put("desc_prod", txtDescripcion.getText().trim());
            obj.put("cantidad_prod", Integer.parseInt(txtStock.getText().trim()));
            obj.put("precio", Double.parseDouble(txtPrecio.getText().trim()));
            obj.put("estado", Integer.parseInt(extraerEstado()));
            
            // endpoint
            boolean ok = ApiClient.putJson("producto/" + txtCodigo.getText().trim(), obj);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Producto actualizado correctamente");
                cargarProductos();
                modoEdicion = false;
                deshabilitartxt();
                btnGuardar.setText("Nuevo");
                btnBuscar.setText("Buscar");
                btnEditar.setEnabled(false);
                Limpiar();
                cargarEstado();
                cargarCategorias();
                cargarProveedores();
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar el producto");
            }
            return;
        }

        // 2) Buscar desde el botón guardar
        if ("Buscar".equals(btnGuardar.getText())) {
            realizarBusqueda();
            
            return;
        }

        // 3) Entrar en modo nuevo
        if (!creandoNuevo) {
            setModoNuevo(true);
            Limpiar();
            return;
        }

        // 4) Crear un nuevo producto
        if (!validarCampos()) {
            return;
        }

        JSONArray arrExist = ApiClient.getArray("producto/");
        String codigoNuevo = txtCodigo.getText().trim().toUpperCase();
        for (int i = 0; i < arrExist.length(); i++) {
            JSONObject o = arrExist.getJSONObject(i);
            if (codigoNuevo.equals(o.optString("cod_producto", ""))) {
                JOptionPane.showMessageDialog(this, "El código del producto ya existe. Elija otro código");
                txtCodigo.requestFocus();
                return;
            }
        }

        JSONObject obj = new JSONObject();
        obj.put("cod_producto", codigoNuevo);
        obj.put("cod_proveedor", extraerCodigoProveedor());
        obj.put("cod_categoria", extraerCodigoCategoria());
        obj.put("nombre_producto", txtNombre.getText().trim());
        obj.put("desc_prod", txtDescripcion.getText().trim());
        obj.put("cantidad_prod", Integer.parseInt(txtStock.getText().trim()));
        obj.put("precio", Double.parseDouble(txtPrecio.getText().trim()));
        obj.put("estado", Integer.parseInt(extraerEstado()));
        
        boolean ok = ApiClient.postJson("producto/", obj);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Producto creado correctamente");
            cargarProductos();
            cargarEstado();
            cargarCategorias();
            cargarProveedores();
            setModoNuevo(false);
        } else {
            JOptionPane.showMessageDialog(this, "Error al crear el producto");
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        // TODO add your handling code here:
        // Si el botón dice "Buscar", activar modo búsqueda
        if ("Buscar".equals(btnBuscar.getText())) {
            btnGuardar.setText("Buscar");
            btnBuscar.setText("Cancelar");
            Limpiar();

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
            
            cargarEstado();
            cargarCategorias();
            cargarProveedores();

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
        txtPrecio.setEnabled(true);
        txtDescripcion.setEnabled(true);
        txtStock.setEnabled(true);
        CmbCategoria.setEnabled(true);
        CmbProveedor.setEnabled(true);
        CmbEstado.setEnabled(true);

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

    private void btnFiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarActionPerformed
        // TODO add your handling code here:\
        String fil =  btnFiltrar.getText();
        if(fil.equals("Filtro"))
        {
            btnFiltroCancelar.setEnabled(true);
            cbbFiltroEstado.setEnabled(true);
            btnFiltrar.setText("Filtrar");
            cbbFiltroEstado.requestFocus();
            return;
        }
        
        else if(fil.equals("Filtrar"))
        {
            String seleccion = (String) cbbFiltroEstado.getSelectedItem();
            
            if (seleccion == null || seleccion.startsWith("--")) {
                JOptionPane.showMessageDialog(this, 
                    "Por favor seleccione un estado para filtrar", 
                    "Selección requerida", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String estadoStr = seleccion.split(" - ")[0];
            int estado = Integer.parseInt(estadoStr);
            
            filtrarProductosPorEstado(estado);
        }
    }//GEN-LAST:event_btnFiltrarActionPerformed

    private void btnFiltroCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltroCancelarActionPerformed
        // TODO add your handling code here:
        cargarProductos();
        btnFiltroCancelar.setEnabled(false);
        cbbFiltroEstado.setEnabled(false);
        btnFiltrar.setText("Filtro");
        cbbFiltroEstado.setSelectedIndex(0);
    }//GEN-LAST:event_btnFiltroCancelarActionPerformed

    private void filtrarProductosPorEstado(int estado) {
        JSONArray arr = ApiClient.getProductosPorEstado(estado);

        if (arr.length() == 0) {
            dibujo.setRowCount(0);
            JOptionPane.showMessageDialog(this, 
                "No hay productos con el estado seleccionado", 
                "Sin resultados", 
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        dibujo.setRowCount(0);

        for (int i = 0; i < arr.length(); i++) {
            JSONObject o = arr.getJSONObject(i);

            String estadoTexto = o.optInt("estado", 1) == 1 ? "Activo" : "Inactivo";

            Object[] fila = {
                o.optString("cod_producto", ""),
                o.optString("cod_proveedor", ""),
                o.optString("cod_categoria", ""),
                o.optString("nombre_producto", ""),
                o.optString("desc_prod", ""),
                o.optString("cantidad_prod", ""),
                o.optString("precio", ""),
                estadoTexto
            };

            dibujo.addRow(fila);
        }

        JOptionPane.showMessageDialog(this, 
            "Filtro aplicado: " + arr.length() + " producto(s) encontrado(s)", 
            "Filtro exitoso", 
            JOptionPane.INFORMATION_MESSAGE);
    }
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
        java.awt.EventQueue.invokeLater(() -> new FormProductos().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> CmbCategoria;
    private javax.swing.JComboBox<String> CmbEstado;
    private javax.swing.JComboBox<String> CmbProveedor;
    private javax.swing.JTable TablaProductos;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JButton btnFiltroCancelar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnRefrescar;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JComboBox<String> cbbFiltroEstado;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextArea txtDescripcion;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPrecio;
    private javax.swing.JTextField txtStock;
    // End of variables declaration//GEN-END:variables
}
