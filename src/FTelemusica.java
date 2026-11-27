
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.io.IOException;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.util.ArrayList;

public class FTelemusica extends javax.swing.JFrame {

    Conexion2 cnx = new Conexion2();
    String canciones = "SELECT * FROM canciones ORDER BY titulo";
    String versiones = "SELECT * FROM versiones WHERE canciones_idcanciones = '%s'";
    String interpretaciones = "SELECT versiones_idversiones, artistas_idartistas, nombrea, rol FROM rolas WHERE versiones_idversiones = '%s'";

    ArrayList<String> idsArtistas = new ArrayList<>();

    public FTelemusica() {
        initComponents();

        ajustesUI();

        if (cnx.conectar("localhost", "telemusica", "root", "") == 1) {
            cargarArtistas();
            cnx.entablar(canciones, TCanciones, 20, 40, 40);
            cascada();
        } else {
            JOptionPane.showMessageDialog(this, "Sin acceso a la BD");
            System.exit(0);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PEncabezado = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        PAcciones = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        BNuevo = new javax.swing.JButton();
        BRegistrar = new javax.swing.JButton();
        BEditar = new javax.swing.JButton();
        BBorrar = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        tTitulo = new javax.swing.JTextField();
        jPanel5 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        tGenero = new javax.swing.JTextField();
        jPanel4 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        tArtista = new javax.swing.JTextField();
        PCanciones = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        TID = new javax.swing.JTextField();
        TTitulo = new javax.swing.JTextField();
        TAutor = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        TCanciones = new javax.swing.JTable();
        jLabel13 = new javax.swing.JLabel();
        PVersiones = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        TGenero = new javax.swing.JTextField();
        SDuracion = new javax.swing.JSpinner();
        jScrollPane2 = new javax.swing.JScrollPane();
        TVersiones = new javax.swing.JTable();
        BAgregarVersion = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        PInterpretes = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        TInterpretes = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        CBArtista = new javax.swing.JComboBox<>();
        CBRol = new javax.swing.JComboBox<>();
        BAgregarInterprete = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Gestión de Canciones");
        setBackground(new java.awt.Color(244, 246, 249));
        setPreferredSize(new java.awt.Dimension(1001, 740));
        setResizable(false);

        PEncabezado.setLayout(null);

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/guitarra48.png"))); // NOI18N
        PEncabezado.add(jLabel15);
        jLabel15.setBounds(20, 0, 50, 60);

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("Gestión de Canciones");
        PEncabezado.add(jLabel16);
        jLabel16.setBounds(100, 20, 300, 25);

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondo.png"))); // NOI18N
        PEncabezado.add(jLabel14);
        jLabel14.setBounds(0, 0, 1001, 69);

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "GESTION", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.BOTTOM));
        jPanel2.setMaximumSize(new java.awt.Dimension(200, 70));
        jPanel2.setMinimumSize(new java.awt.Dimension(200, 70));
        jPanel2.setPreferredSize(new java.awt.Dimension(200, 70));
        jPanel2.setLayout(new java.awt.GridLayout(1, 0));

        BNuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/new2.png"))); // NOI18N
        BNuevo.setToolTipText("Nuevo registro");
        BNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BNuevoActionPerformed(evt);
            }
        });
        jPanel2.add(BNuevo);

        BRegistrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/add1.png"))); // NOI18N
        BRegistrar.setToolTipText("Registrar");
        BRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BRegistrarActionPerformed(evt);
            }
        });
        jPanel2.add(BRegistrar);

        BEditar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/edit2.png"))); // NOI18N
        BEditar.setToolTipText("Editar");
        BEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BEditarActionPerformed(evt);
            }
        });
        jPanel2.add(BEditar);

        BBorrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/delete1.png"))); // NOI18N
        BBorrar.setToolTipText("Remover");
        BBorrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BBorrarActionPerformed(evt);
            }
        });
        jPanel2.add(BBorrar);

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "BUSQUEDAS", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.BOTTOM));
        jPanel3.setMaximumSize(new java.awt.Dimension(500, 70));
        jPanel3.setMinimumSize(new java.awt.Dimension(500, 70));
        jPanel3.setPreferredSize(new java.awt.Dimension(500, 70));
        jPanel3.setLayout(new java.awt.GridLayout(1, 3));

        jPanel6.setLayout(new java.awt.GridLayout(2, 1));

        jLabel8.setText("Titulo/Autor");
        jPanel6.add(jLabel8);
        jPanel6.add(tTitulo);

        jPanel3.add(jPanel6);

        jPanel5.setLayout(new java.awt.GridLayout(2, 1));

        jLabel9.setText("Género");
        jPanel5.add(jLabel9);
        jPanel5.add(tGenero);

        jPanel3.add(jPanel5);

        jPanel4.setLayout(new java.awt.GridLayout(2, 1));

        jLabel10.setText("Artista");
        jPanel4.add(jLabel10);
        jPanel4.add(tArtista);

        jPanel3.add(jPanel4);

        javax.swing.GroupLayout PAccionesLayout = new javax.swing.GroupLayout(PAcciones);
        PAcciones.setLayout(PAccionesLayout);
        PAccionesLayout.setHorizontalGroup(
            PAccionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PAccionesLayout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PAccionesLayout.setVerticalGroup(
            PAccionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PAccionesLayout.createSequentialGroup()
                .addGroup(PAccionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 76, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        PCanciones.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16)));

        jLabel1.setForeground(new java.awt.Color(100, 116, 139));
        jLabel1.setText("ID:");

        jLabel2.setForeground(new java.awt.Color(100, 116, 139));
        jLabel2.setText("TITULO:");

        jLabel3.setForeground(new java.awt.Color(100, 116, 139));
        jLabel3.setText("AUTOR:");

        TID.setForeground(new java.awt.Color(30, 41, 59));

        TCanciones.setModel(new javax.swing.table.DefaultTableModel(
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
        TCanciones.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                TCancionesMousePressed(evt);
            }
        });
        jScrollPane1.setViewportView(TCanciones);

        jLabel13.setBackground(new java.awt.Color(30, 41, 59));
        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(30, 41, 59));
        jLabel13.setText("Canciones");

        javax.swing.GroupLayout PCancionesLayout = new javax.swing.GroupLayout(PCanciones);
        PCanciones.setLayout(PCancionesLayout);
        PCancionesLayout.setHorizontalGroup(
            PCancionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PCancionesLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(PCancionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PCancionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jLabel2)
                        .addComponent(jLabel1))
                    .addComponent(jLabel3))
                .addGap(26, 26, 26)
                .addGroup(PCancionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(TID, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 346, Short.MAX_VALUE)
                    .addComponent(TAutor))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1)
                .addContainerGap())
            .addGroup(PCancionesLayout.createSequentialGroup()
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        PCancionesLayout.setVerticalGroup(
            PCancionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PCancionesLayout.createSequentialGroup()
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PCancionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PCancionesLayout.createSequentialGroup()
                        .addGroup(PCancionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(TID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(PCancionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(TTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(PCancionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(TAutor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        PVersiones.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16)));

        jLabel4.setForeground(new java.awt.Color(100, 116, 139));
        jLabel4.setText("GENERO:");

        jLabel5.setForeground(new java.awt.Color(100, 116, 139));
        jLabel5.setText("DURACION (seg):");

        SDuracion.setModel(new javax.swing.SpinnerNumberModel(60, 60, null, 1));

        TVersiones.setModel(new javax.swing.table.DefaultTableModel(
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
        TVersiones.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                TVersionesMousePressed(evt);
            }
        });
        jScrollPane2.setViewportView(TVersiones);

        BAgregarVersion.setBackground(new java.awt.Color(25, 118, 210));
        BAgregarVersion.setForeground(new java.awt.Color(255, 255, 255));
        BAgregarVersion.setText("Agregar versión");
        BAgregarVersion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BAgregarVersionActionPerformed(evt);
            }
        });

        jLabel11.setBackground(new java.awt.Color(30, 41, 59));
        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(30, 41, 59));
        jLabel11.setText("Versiones");

        javax.swing.GroupLayout PVersionesLayout = new javax.swing.GroupLayout(PVersiones);
        PVersiones.setLayout(PVersionesLayout);
        PVersionesLayout.setHorizontalGroup(
            PVersionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PVersionesLayout.createSequentialGroup()
                .addGroup(PVersionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PVersionesLayout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(PVersionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel4))
                        .addGap(35, 35, 35)
                        .addGroup(PVersionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PVersionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(BAgregarVersion, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(SDuracion, javax.swing.GroupLayout.Alignment.LEADING))
                            .addComponent(TGenero, javax.swing.GroupLayout.PREFERRED_SIZE, 287, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 504, Short.MAX_VALUE))
                    .addComponent(jLabel11))
                .addContainerGap())
        );
        PVersionesLayout.setVerticalGroup(
            PVersionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PVersionesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel11)
                .addGap(14, 14, 14)
                .addGroup(PVersionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PVersionesLayout.createSequentialGroup()
                        .addGroup(PVersionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(TGenero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(PVersionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(SDuracion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(BAgregarVersion, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        PInterpretes.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16)));

        TInterpretes.setModel(new javax.swing.table.DefaultTableModel(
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
        TInterpretes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                TInterpretesMousePressed(evt);
            }
        });
        jScrollPane3.setViewportView(TInterpretes);

        jLabel6.setForeground(new java.awt.Color(100, 116, 139));
        jLabel6.setText("ARTISTA:");

        jLabel7.setForeground(new java.awt.Color(100, 116, 139));
        jLabel7.setText("ROL:");

        CBArtista.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        CBRol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Principal", "Colaborador" }));

        BAgregarInterprete.setBackground(new java.awt.Color(25, 118, 210));
        BAgregarInterprete.setForeground(new java.awt.Color(255, 255, 255));
        BAgregarInterprete.setText("Agregar intérprete");
        BAgregarInterprete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BAgregarInterpreteActionPerformed(evt);
            }
        });

        jLabel12.setBackground(new java.awt.Color(30, 41, 59));
        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(30, 41, 59));
        jLabel12.setText("Artistas");

        javax.swing.GroupLayout PInterpretesLayout = new javax.swing.GroupLayout(PInterpretes);
        PInterpretes.setLayout(PInterpretesLayout);
        PInterpretesLayout.setHorizontalGroup(
            PInterpretesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PInterpretesLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(PInterpretesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7))
                .addGap(18, 18, 18)
                .addGroup(PInterpretesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PInterpretesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(CBRol, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(BAgregarInterprete, javax.swing.GroupLayout.DEFAULT_SIZE, 171, Short.MAX_VALUE))
                    .addComponent(CBArtista, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addComponent(jScrollPane3))
            .addGroup(PInterpretesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PInterpretesLayout.setVerticalGroup(
            PInterpretesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PInterpretesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel12)
                .addGap(18, 18, 18)
                .addGroup(PInterpretesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PInterpretesLayout.createSequentialGroup()
                        .addGroup(PInterpretesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(CBArtista, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(PInterpretesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(CBRol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7))
                        .addGap(18, 18, 18)
                        .addComponent(BAgregarInterprete, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PAcciones, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PCanciones, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(PVersiones, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(PInterpretes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
            .addComponent(PEncabezado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(PEncabezado, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(PAcciones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(PCanciones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(PVersiones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(PInterpretes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BRegistrarActionPerformed

        if (TID.getText().trim().isEmpty()
                || TTitulo.getText().trim().isEmpty()
                || TAutor.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Completa todos los campos.");
            return;
        }

        Object[] res = cnx.ejecutarCRUD(
                "gestionar_cancion",
                new Object[]{
                    "I",
                    TID.getText().trim(),
                    TTitulo.getText().trim(),
                    TAutor.getText().trim()
                }
        );

        JOptionPane.showMessageDialog(this, res[1]);

        if (Integer.parseInt(res[0].toString()) == 1) {
            cnx.entablar(canciones, TCanciones);
            limpiarCampos();
        }


    }//GEN-LAST:event_BRegistrarActionPerformed

    private void TCancionesMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TCancionesMousePressed

        int fila = TCanciones.getSelectedRow();

        if (fila >= 0) {
            TID.setText(TCanciones.getValueAt(fila, 0).toString());
            TTitulo.setText(TCanciones.getValueAt(fila, 1).toString());
            TAutor.setText(TCanciones.getValueAt(fila, 2).toString());

            String id = TID.getText();

            cnx.entablar(String.format(versiones, id), TVersiones);

            TInterpretes.setModel(new DefaultTableModel());
        }

    }//GEN-LAST:event_TCancionesMousePressed

    private void TVersionesMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TVersionesMousePressed
        int fila = TVersiones.getSelectedRow();

        if (fila >= 0) {
            TGenero.setText(TVersiones.getValueAt(fila, 1).toString());
            SDuracion.setValue(
                    Integer.parseInt(TVersiones.getValueAt(fila, 2).toString())
            );

            String id = TVersiones.getValueAt(fila, 0).toString();

            cnx.entablar(String.format(interpretaciones, id), TInterpretes);
        }
    }//GEN-LAST:event_TVersionesMousePressed

    private void BEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BEditarActionPerformed
 

    int fila;
    Object[] res;

    // 1. ACTUALIZAR CANCIÓN
    fila = TCanciones.getSelectedRow();

    if (fila != -1) {

        String idCancion = TCanciones.getValueAt(fila, 0).toString();

        res = cnx.ejecutarCRUD(
                "gestionar_cancion",
                new Object[]{
                    "U",
                    idCancion,
                    TTitulo.getText(),
                    TAutor.getText()
                }
        );

        if (res[0].toString().equals("1")) {
            cnx.entablar(canciones, TCanciones);
        }

        JOptionPane.showMessageDialog(this, res[1].toString());
        return;
    }

    // 2. ACTUALIZAR VERSIÓN
    fila = TVersiones.getSelectedRow();

    if (fila != -1) {

        String idVersion = TVersiones.getValueAt(fila, 0).toString();
        String idCancion = TVersiones.getValueAt(fila, 3).toString();

        res = cnx.ejecutarCRUD(
                "gestionar_version",
                new Object[]{
                    "U",
                    Integer.parseInt(idVersion),
                    TGenero.getText(),
                    Integer.parseInt(SDuracion.getValue().toString()),
                    idCancion
                }
        );

        if (res[0].toString().equals("1")) {
            cnx.entablar(String.format(versiones, idCancion), TVersiones);
            cnx.entablar(String.format(interpretaciones, idVersion), TInterpretes);
        }

        JOptionPane.showMessageDialog(this, res[1].toString());
        return;
    }

    // 3. ACTUALIZAR INTERPRETACIÓN
    fila = TInterpretes.getSelectedRow();

    if (fila != -1) {

        String idVersion = TInterpretes.getValueAt(fila, 0).toString();
        String artistaAnterior = TInterpretes.getValueAt(fila, 1).toString();

        int indice = CBArtista.getSelectedIndex();

        if (indice < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un artista");
            return;
        }

        String artistaNuevo = idsArtistas.get(indice);
        String rol = CBRol.getSelectedItem().toString();

        if (artistaAnterior.equals(artistaNuevo)) {

            res = cnx.ejecutarCRUD(
                    "gestionar_interpretacion",
                    new Object[]{
                        "U",
                        Integer.parseInt(idVersion),
                        artistaAnterior,
                        rol
                    }
            );

        } else {

            res = cnx.ejecutarCRUD(
                    "gestionar_interpretacion",
                    new Object[]{
                        "D",
                        Integer.parseInt(idVersion),
                        artistaAnterior,
                        ""
                    }
            );

            if (res[0].toString().equals("1")) {
                res = cnx.ejecutarCRUD(
                        "gestionar_interpretacion",
                        new Object[]{
                            "I",
                            Integer.parseInt(idVersion),
                            artistaNuevo,
                            rol
                        }
                );
            }
        }

        if (res[0].toString().equals("1")) {
            cnx.entablar(String.format(interpretaciones, idVersion), TInterpretes);
        }

        JOptionPane.showMessageDialog(this, res[1].toString());
        return;
    }

    JOptionPane.showMessageDialog(this, "Selecciona un registro para editar");

    }//GEN-LAST:event_BEditarActionPerformed

    private void BBorrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BBorrarActionPerformed

        int filaI = TInterpretes.getSelectedRow();
        int filaV = TVersiones.getSelectedRow();
        int filaC = TCanciones.getSelectedRow();

        Object[] res;

        if (filaI >= 0) {
            String idVersion = TInterpretes.getValueAt(filaI, 0).toString();
            String idArtista = TInterpretes.getValueAt(filaI, 1).toString();

            int confirmar = JOptionPane.showConfirmDialog(this,
                    "¿Deseas borrar esta interpretación?",
                    "Confirmar eliminación", JOptionPane.YES_NO_OPTION);

            if (confirmar != JOptionPane.YES_OPTION) {
                return;
            }

            res = cnx.ejecutarCRUD("gestionar_interpretacion",
                    new Object[]{"D", Integer.parseInt(idVersion), idArtista, ""});

            cnx.entablar(String.format(interpretaciones, idVersion), TInterpretes);

        } else if (filaV >= 0) {
            String idVersion = TVersiones.getValueAt(filaV, 0).toString();
            String idCancion = TVersiones.getValueAt(filaV, 3).toString();

            ArrayList<ArrayList<String>> datos = cnx.consultar(
                    "SELECT versiones_idversiones FROM interpretaciones "
                    + "WHERE versiones_idversiones = '" + idVersion + "'");

            if (datos.size() > 1) {
                JOptionPane.showMessageDialog(this,
                        "No puedes borrar esta versión porque tiene interpretaciones");
                return;
            }

            int confirmar = JOptionPane.showConfirmDialog(this,
                    "¿Deseas borrar esta versión?",
                    "Confirmar eliminación", JOptionPane.YES_NO_OPTION);

            if (confirmar != JOptionPane.YES_OPTION) {
                return;
            }

            res = cnx.ejecutarCRUD("gestionar_version",
                    new Object[]{"D", Integer.parseInt(idVersion), "", 0, idCancion});

            cnx.entablar(String.format(versiones, idCancion), TVersiones);
            TInterpretes.setModel(new DefaultTableModel());

        } else if (filaC >= 0) {
            String idCancion = TCanciones.getValueAt(filaC, 0).toString();

            ArrayList<ArrayList<String>> datos = cnx.consultar(
                    "SELECT idversiones FROM versiones "
                    + "WHERE canciones_idcanciones = '" + idCancion + "'");

            if (datos.size() > 1) {
                JOptionPane.showMessageDialog(this,
                        "No puedes borrar esta canción porque tiene versiones");
                return;
            }

            int confirmar = JOptionPane.showConfirmDialog(this,
                    "¿Deseas borrar esta canción?",
                    "Confirmar eliminación", JOptionPane.YES_NO_OPTION);

            if (confirmar != JOptionPane.YES_OPTION) {
                return;
            }

            res = cnx.ejecutarCRUD("gestionar_cancion",
                    new Object[]{"D", idCancion, "", ""});

            cnx.entablar(canciones, TCanciones);
            TVersiones.setModel(new DefaultTableModel());
            TInterpretes.setModel(new DefaultTableModel());

        } else {
            JOptionPane.showMessageDialog(this, "Selecciona un registro para borrar");
            return;
        }

        if (res != null) {
            JOptionPane.showMessageDialog(this, res[1].toString());
        }

    }//GEN-LAST:event_BBorrarActionPerformed

    private void BAgregarVersionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BAgregarVersionActionPerformed

        if (TID.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona una canción primero.");
            return;
        }

        if (TGenero.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escribe el género de la versión.");
            return;
        }

        Object[] res = cnx.ejecutarCRUD(
                "gestionar_version",
                new Object[]{
                    "I",
                    0,
                    TGenero.getText().trim(),
                    Integer.parseInt(SDuracion.getValue().toString()),
                    TID.getText()
                }
        );

        JOptionPane.showMessageDialog(this, res[1]);

        if (Integer.parseInt(res[0].toString()) == 1) {
            cnx.entablar(String.format(versiones, TID.getText()), TVersiones);
            TInterpretes.setModel(new DefaultTableModel());
        }

    }//GEN-LAST:event_BAgregarVersionActionPerformed

    private void BAgregarInterpreteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BAgregarInterpreteActionPerformed

        int fila = TVersiones.getSelectedRow();

        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona una versión primero.");
            return;
        }

        int indice = CBArtista.getSelectedIndex();

        if (indice < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un artista.");
            return;
        }

        String idVersion = TVersiones.getValueAt(fila, 0).toString();
        String idArtista = idsArtistas.get(indice);
        String rol = CBRol.getSelectedItem().toString().toLowerCase();

        Object[] res = cnx.ejecutarCRUD(
                "gestionar_interpretacion",
                new Object[]{
                    "I",
                    Integer.parseInt(idVersion),
                    idArtista,
                    rol
                }
        );

        JOptionPane.showMessageDialog(this, res[1]);

        if (Integer.parseInt(res[0].toString()) == 1) {
            cnx.entablar(
                    String.format(interpretaciones, idVersion),
                    TInterpretes
            );
        }

    }//GEN-LAST:event_BAgregarInterpreteActionPerformed

    private void BNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BNuevoActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_BNuevoActionPerformed

    private void TInterpretesMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TInterpretesMousePressed

        int fila = TInterpretes.getSelectedRow();

        if (fila >= 0) {
            CBArtista.setSelectedItem(
                    TInterpretes.getValueAt(fila, 2).toString()
            );

            CBRol.setSelectedItem(
                    TInterpretes.getValueAt(fila, 3).toString()
            );
        }

    }//GEN-LAST:event_TInterpretesMousePressed

    public static void main(String args[]) {
        try {
            // Tema Flat para la ventana
            com.formdev.flatlaf.FlatLightLaf.setup();

            // Bordes redondeados
            UIManager.put("Button.arc", 12);
            UIManager.put("Component.arc", 10);
            UIManager.put("TextComponent.arc", 10);
            UIManager.put("Component.focusWidth", 2);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FTelemusica().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BAgregarInterprete;
    private javax.swing.JButton BAgregarVersion;
    private javax.swing.JButton BBorrar;
    private javax.swing.JButton BEditar;
    private javax.swing.JButton BNuevo;
    private javax.swing.JButton BRegistrar;
    private javax.swing.JComboBox<String> CBArtista;
    private javax.swing.JComboBox<String> CBRol;
    private javax.swing.JPanel PAcciones;
    private javax.swing.JPanel PCanciones;
    private javax.swing.JPanel PEncabezado;
    private javax.swing.JPanel PInterpretes;
    private javax.swing.JPanel PVersiones;
    private javax.swing.JSpinner SDuracion;
    private javax.swing.JTextField TAutor;
    private javax.swing.JTable TCanciones;
    private javax.swing.JTextField TGenero;
    private javax.swing.JTextField TID;
    private javax.swing.JTable TInterpretes;
    private javax.swing.JTextField TTitulo;
    private javax.swing.JTable TVersiones;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextField tArtista;
    private javax.swing.JTextField tGenero;
    private javax.swing.JTextField tTitulo;
    // End of variables declaration//GEN-END:variables

    private void estilizarTabla(JTable tabla) {
        tabla.setRowHeight(20); // Filas más altas y legibles
        tabla.setShowHorizontalLines(true);
        tabla.setShowVerticalLines(false); // Quitar líneas verticales
        tabla.setGridColor(new Color(241, 245, 249));
        tabla.setSelectionBackground(new Color(238, 242, 255)); // Selección azul suave
        tabla.setSelectionForeground(new Color(67, 56, 202));

        // Encabezado limpio
        JTableHeader header = tabla.getTableHeader();
        header.setBackground(new Color(248, 250, 252));
        header.setForeground(new Color(100, 116, 139));
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setPreferredSize(new Dimension(header.getWidth(), 34));
    }

    private void ajustesUI() {
        PCanciones.putClientProperty("FlatLaf.style", "arc: 16; border: 1,1,1,1, #E2E8F0, 1, 16");
        PVersiones.putClientProperty("FlatLaf.style", "arc: 16; border: 1,1,1,1, #E2E8F0, 1, 16");
        PInterpretes.putClientProperty("FlatLaf.style", "arc: 16; border: 1,1,1,1, #E2E8F0, 1, 16");

        tTitulo.putClientProperty("JTextField.placeholderText", "Buscar por título o autor...");
        tGenero.putClientProperty("JTextField.placeholderText", "Filtrar género...");
        tArtista.putClientProperty("JTextField.placeholderText", "Filtrar artista...");

        estilizarTabla(TCanciones);
        estilizarTabla(TVersiones);
        estilizarTabla(TInterpretes);

        jScrollPane1.setBorder(BorderFactory.createEmptyBorder());
        jScrollPane2.setBorder(BorderFactory.createEmptyBorder());
        jScrollPane3.setBorder(BorderFactory.createEmptyBorder());

        setIconImage(new javax.swing.ImageIcon(getClass().getResource("/imagenes/guitarra.png")).getImage());

        setLocationRelativeTo(this);
    }

    public void cascada() {
        cnx.entablar(canciones, TCanciones);

        TVersiones.setModel(new DefaultTableModel());
        TInterpretes.setModel(new DefaultTableModel());

        TID.setText("");
        TTitulo.setText("");
        TAutor.setText("");
        TGenero.setText("");
        SDuracion.setValue(60);

        if (TCanciones.getRowCount() > 0) {
            TCanciones.setRowSelectionInterval(0, 0);

            TID.setText(TCanciones.getValueAt(0, 0).toString());
            TTitulo.setText(TCanciones.getValueAt(0, 1).toString());
            TAutor.setText(TCanciones.getValueAt(0, 2).toString());

            String id = TID.getText();

            cnx.entablar(String.format(versiones, id), TVersiones);

            if (TVersiones.getRowCount() > 0) {
                TVersiones.setRowSelectionInterval(0, 0);

                TGenero.setText(TVersiones.getValueAt(0, 1).toString());
                SDuracion.setValue(
                        Integer.parseInt(TVersiones.getValueAt(0, 2).toString())
                );

                String idV = TVersiones.getValueAt(0, 0).toString();

                cnx.entablar(String.format(interpretaciones, idV), TInterpretes);

                if (TInterpretes.getRowCount() > 0) {
                    TInterpretes.setRowSelectionInterval(0, 0);

                    CBArtista.setSelectedItem(TInterpretes.getValueAt(0, 2).toString());
                    CBRol.setSelectedItem(TInterpretes.getValueAt(0, 3).toString());
                }
            }
        }
    }

    private void cargarArtistas() {
        ArrayList<ArrayList<String>> datos = cnx.consultar(
                "SELECT idartistas, nombrea FROM artistas ORDER BY nombrea"
        );

        CBArtista.removeAllItems();
        idsArtistas.clear();

        for (int i = 1; i < datos.size(); i++) {
            idsArtistas.add(datos.get(i).get(0));
            CBArtista.addItem(datos.get(i).get(1));
        }
    }

    private void limpiarCampos() {
        TID.setText("");
        TTitulo.setText("");
        TAutor.setText("");
        TGenero.setText("");
        SDuracion.setValue(60);

        TCanciones.clearSelection();
        TVersiones.setModel(new DefaultTableModel());
        TInterpretes.setModel(new DefaultTableModel());
    }

}
