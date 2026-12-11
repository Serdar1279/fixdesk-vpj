package bg.uevarna.vpj.fixdesk;

import java.awt.Color;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainFrame.class.getName());
    private Color normalBg;
    private Connect db;
    private CustomerRepository customerRepo;
    private ServiceTicketRepository ticketRepo;
    private int selectedTicketId = -1;

    public MainFrame() {
        initComponents();

    }

    public MainFrame(Connect db) {
        initComponents();
        this.db = db;
        this.customerRepo = new CustomerRepository(db);
        this.ticketRepo = new ServiceTicketRepository(db);
        loadTicketsTable(-1);
        setLocationRelativeTo(null);
        normalBg = txtFullName.getBackground();
        updateStatusCount();
        loadCustomersTable();
    }

    private void updateStatusCount() {
        try {
            lblStatus.setText("В базата има " + customerRepo.count() + " клиенти.");
        } catch (SQLException ex) {
            lblStatus.setText("Грешка при четене от базата.");
        }
    }

    private void loadCustomersTable() {
        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"ID", "Име", "Фирма", "Телефон", "Имейл"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        try {
            for (Customer c : customerRepo.loadAll()) {
                model.addRow(new Object[]{
                    c.getId(),
                    c.getFullName(),
                    c.getCompany(),
                    c.getPhone(),
                    c.getEmail()
                });
            }
            tblCustomers.setModel(model);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Грешка при зареждане на клиенти", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void filterCustomersTable() {
        String query = txtSearch.getText().trim();

        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"ID", "Ime", "Firma", "Telefon", "Imeyl"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        try {
            java.util.List<Customer> list = query.isEmpty() || query.equalsIgnoreCase("Tursene")
                    ? customerRepo.loadAll()
                    : customerRepo.search(query);
            for (Customer c : list) {
                model.addRow(new Object[]{
                    c.getId(),
                    c.getFullName(),
                    c.getCompany(),
                    c.getPhone(),
                    c.getEmail()
                });
            }
            tblCustomers.setModel(model);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greshka pri tursene", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean reject(JTextField field, String message) {
        field.setBackground(Color.RED);
        field.requestFocus();
        JOptionPane.showMessageDialog(this, message, "Непълни данни", JOptionPane.WARNING_MESSAGE);
        return false;
    }

    private boolean formIsValid() {
        txtFullName.setBackground(normalBg);
        txtPhone.setBackground(normalBg);
        txtCompany.setBackground(normalBg);
        txtEmail.setBackground(normalBg);

        if (txtFullName.getText().isBlank()) {
            return reject(txtFullName, "Името на клиента е задължително.");
        }
        String phone = txtPhone.getText().trim();
        if (phone.isBlank()) {
            return reject(txtPhone, "Телефонът е задължителен.");
        }
        if (!phone.matches("[+0-9\\s-]{6,20}")) {
            return reject(txtPhone, "Невалиден телефонен номер.");
        }
        if (txtCompany.getText().trim().length() > 100) {
            return reject(txtCompany, "Името на фирмата е твърде дълго.");
        }
        String email = txtEmail.getText().trim();
        if (!email.isBlank() && !email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            return reject(txtEmail, "Невалиден имейл адрес.");
        }
        return true;
    }

    private void clearFields() {
        txtFullName.setText("");
        txtPhone.setText("");
        txtCompany.setText("");
        txtEmail.setText("");
        txtFullName.setBackground(normalBg);
        txtPhone.setBackground(normalBg);
        txtCompany.setBackground(normalBg);
        txtFullName.requestFocus();
    }

    private boolean confirmExit() {
        int answer = JOptionPane.showConfirmDialog(
                this, "Наистина ли искате да излезете?", "Изход?", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        return answer == JOptionPane.YES_OPTION;
    }

    private void clearTicketFields() {
        int selectedTicketId = -1;
        txtDevice.setText("");
        txtIssue.setText("");
        cmbStatus.setSelectedIndex(0);
        txtPrice.setText("0.00");
    }

    private void loadTicketsTable(int customerId) {
        javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(
                new Object[]{"ID", "Устройство", "Проблем", "Статус", "Цена"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        if (customerId == -1) {
            lblSelectedCustomer.setText("Избери клиент от таблица с клиенти.");
            tblTickets.setModel(model);
            return;
        }

        int selectedRow = tblCustomers.getSelectedRow();
        String customerName = selectedRow != -1 ? String.valueOf(tblCustomers.getValueAt(selectedRow, 1))
                : ("ID" + customerId);
        lblSelectedCustomer.setText("Заявки на клиент: " + customerName + " (ID: " + customerId + ")");
        try {
            for (ServiceTicket t : ticketRepo.loadByCustomerId(customerId)) {
                model.addRow(new Object[]{
                    t.getId(), t.getDevice(), t.getIssue(), t.getStatus(), t.getPrice()
                });
            }
            tblTickets.setModel(model);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Грешка при зареждане на заявки", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblStatus = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        lblEmail = new javax.swing.JLabel();
        txtCompany = new javax.swing.JTextField();
        btnDelete = new javax.swing.JButton();
        btnSample = new javax.swing.JButton();
        txtFullName = new javax.swing.JTextField();
        lblFullName = new javax.swing.JLabel();
        btnAdd = new javax.swing.JButton();
        lblCompany = new javax.swing.JLabel();
        btnEdit = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCustomers = new javax.swing.JTable();
        lblPhone = new javax.swing.JLabel();
        txtPhone = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        txtSearch = new javax.swing.JTextField();
        lblSearch = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lblSelectedCustomer = new javax.swing.JLabel();
        txtDevice = new javax.swing.JTextField();
        txtIssue = new javax.swing.JTextField();
        txtPrice = new javax.swing.JTextField();
        cmbStatus = new javax.swing.JComboBox<>();
        btnAddTicket = new javax.swing.JButton();
        btnEditTicket = new javax.swing.JButton();
        btnDeleteTicket = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblTickets = new javax.swing.JTable();
        lblDevice = new javax.swing.JLabel();
        lblIssue = new javax.swing.JLabel();
        lblPrice = new javax.swing.JLabel();
        lblStatus2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("FixDesk - Сервиз за офис техника");
        setPreferredSize(new java.awt.Dimension(900, 700));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        lblStatus.setText("Готово");

        jPanel1.setPreferredSize(new java.awt.Dimension(550, 550));

        lblEmail.setText("Имейл:");

        txtCompany.setPreferredSize(new java.awt.Dimension(80, 20));

        btnDelete.setText("Изтрий избрания");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);

        btnSample.setText("Примерни клиенти");
        btnSample.addActionListener(this::btnSampleActionPerformed);

        txtFullName.setPreferredSize(new java.awt.Dimension(80, 20));
        txtFullName.addActionListener(this::txtFullNameActionPerformed);

        lblFullName.setText("Име на клиент:");

        btnAdd.setText("Добави клиент");
        btnAdd.addActionListener(this::btnAddActionPerformed);

        lblCompany.setText("Фирма:");

        btnEdit.setText("Обнови избрания");
        btnEdit.addActionListener(this::btnEditActionPerformed);

        tblCustomers.setModel(new javax.swing.table.DefaultTableModel(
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
        tblCustomers.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblCustomersMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblCustomers);

        lblPhone.setText("Телефон:");

        txtPhone.setPreferredSize(new java.awt.Dimension(80, 20));
        txtPhone.addActionListener(this::txtPhoneActionPerformed);

        txtEmail.setPreferredSize(new java.awt.Dimension(80, 20));
        txtEmail.addActionListener(this::txtEmailActionPerformed);

        txtSearch.addActionListener(this::txtSearchActionPerformed);
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSearchKeyReleased(evt);
            }
        });

        lblSearch.setText("Търсене по ключова дума:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(397, 397, 397)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblSearch, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtSearch)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnDelete)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSample)))
                .addContainerGap(45, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(9, 9, 9)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 575, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(lblCompany, javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(lblEmail))
                                    .addGap(87, 87, 87)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(txtEmail, javax.swing.GroupLayout.DEFAULT_SIZE, 140, Short.MAX_VALUE)
                                        .addComponent(txtCompany, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(lblFullName)
                                        .addComponent(lblPhone))
                                    .addGap(44, 44, 44)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txtPhone, javax.swing.GroupLayout.DEFAULT_SIZE, 140, Short.MAX_VALUE)
                                        .addComponent(txtFullName, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                            .addGap(0, 0, Short.MAX_VALUE)))
                    .addContainerGap()))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addComponent(lblSearch)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 364, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAdd)
                    .addComponent(btnEdit)
                    .addComponent(btnDelete)
                    .addComponent(btnSample))
                .addGap(204, 204, 204))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(25, 25, 25)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtFullName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblFullName))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblPhone)
                        .addComponent(txtPhone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(6, 6, 6)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblCompany)
                        .addComponent(txtCompany, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(6, 6, 6)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblEmail)
                        .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 271, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(271, 271, 271)))
        );

        jTabbedPane1.addTab("Клиенти", jPanel1);

        txtDevice.addActionListener(this::txtDeviceActionPerformed);

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Приета", "В ремонт", "Готова", "Предадена" }));

        btnAddTicket.setText("Добави ");
        btnAddTicket.addActionListener(this::btnAddTicketActionPerformed);

        btnEditTicket.setText("Обнови");
        btnEditTicket.addActionListener(this::btnEditTicketActionPerformed);

        btnDeleteTicket.setText("Изтрий");
        btnDeleteTicket.addActionListener(this::btnDeleteTicketActionPerformed);

        tblTickets.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Устройство", "Проблем", "Статус", "Цена"
            }
        ));
        tblTickets.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblTicketsMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblTickets);

        lblDevice.setText("Устройство:");

        lblIssue.setText("Проблем:");

        lblPrice.setText("Цена:");

        lblStatus2.setText("Статус:");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(22, 22, 22)
                                .addComponent(btnAddTicket)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnEditTicket)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnDeleteTicket))
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                    .addGap(12, 12, 12)
                                    .addComponent(lblSelectedCustomer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                    .addGap(45, 45, 45)
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(lblDevice)
                                        .addComponent(lblPrice)
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(lblStatus2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(lblIssue, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                    .addGap(69, 69, 69)
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtIssue)
                                        .addComponent(txtPrice)
                                        .addComponent(cmbStatus, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(jPanel2Layout.createSequentialGroup()
                                            .addComponent(txtDevice, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(0, 0, Short.MAX_VALUE))))))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 584, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDevice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblDevice))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtIssue, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblIssue))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtPrice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPrice))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblStatus2))
                .addGap(4, 4, 4)
                .addComponent(lblSelectedCustomer, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDeleteTicket)
                    .addComponent(btnEditTicket)
                    .addComponent(btnAddTicket))
                .addContainerGap(26, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Сервизни заявки", jPanel2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(312, 312, 312)
                        .addComponent(lblStatus))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(64, 64, 64)
                        .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 590, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(32, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 567, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblStatus)
                .addContainerGap(90, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        if (confirmExit()) {
            setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        } else {
            setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        }
    }//GEN-LAST:event_formWindowClosing
    private int getSelectedCustomerId() {
        int row = tblCustomers.getSelectedRow();
        if (row == -1) {
            return -1;
        }
        return Integer.parseInt(tblCustomers.getValueAt(row, 0).toString());
    }
    private void txtDeviceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDeviceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDeviceActionPerformed

    private void btnEditTicketActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditTicketActionPerformed
        int customerId = getSelectedCustomerId();
        if (selectedTicketId == -1 || customerId == -1) {
            JOptionPane.showMessageDialog(this, "Избери заявка от таблицата за редакция.");
            return;
        }

        String device = txtDevice.getText().trim();
        String issue = txtIssue.getText().trim();
        if (device.isEmpty() || issue.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Попълни устройство и описание на проблема.");
            return;
        }

        double price;
        try {
            price = Double.parseDouble(txtPrice.getText().trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Невалидна цена.");
            return;
        }

        String status = String.valueOf(cmbStatus.getSelectedItem());
        ServiceTicket ticket = new ServiceTicket(selectedTicketId, customerId, device, issue, status, price);

        try {
            ticketRepo.update(ticket);
            lblStatus.setText("Обновена е сервизна заявка #" + selectedTicketId + ".");
            clearTicketFields();
            loadTicketsTable(customerId);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Грешка при редакция на заявка", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnEditTicketActionPerformed

    private void btnAddTicketActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddTicketActionPerformed
        int customerId = getSelectedCustomerId();
        if (customerId == -1) {
            JOptionPane.showMessageDialog(this, "Първо избери клиент от таблицата с клиенти.");
            return;
        }

        String device = txtDevice.getText().trim();
        String issue = txtIssue.getText().trim();
        if (device.isEmpty() || issue.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Попълни устройство и описание на проблема.");
            return;
        }

        double price = 0.0;
        try {
            String rawPrice = txtPrice.getText().trim().replace(",", ".");
            if (!rawPrice.isEmpty()) {
                price = Double.parseDouble(rawPrice);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Невалидна цена. Въведи число (напр. 45.00).");
            return;
        }

        String status = String.valueOf(cmbStatus.getSelectedItem());
        ServiceTicket ticket = new ServiceTicket(customerId, device, issue, status, price);

        try {
            ticketRepo.insert(ticket);
            lblStatus.setText("Добавена е нова сервизна заявка.");
            clearTicketFields();
            loadTicketsTable(customerId);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Грешка при запис на заявка", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAddTicketActionPerformed

    private void tblTicketsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblTicketsMouseClicked
        int row = tblTickets.getSelectedRow();
        if (row == -1) {
            return;
        }
        selectedTicketId = Integer.parseInt(tblTickets.getValueAt(row, 0).toString());
        txtDevice.setText(String.valueOf(tblTickets.getValueAt(row, 1)));
        txtIssue.setText(String.valueOf(tblTickets.getValueAt(row, 2)));
        cmbStatus.setSelectedItem(String.valueOf(tblTickets.getValueAt(row, 3)));
        txtPrice.setText(String.valueOf(tblTickets.getValueAt(row, 4)));
    }//GEN-LAST:event_tblTicketsMouseClicked

    private void btnDeleteTicketActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteTicketActionPerformed
        int customerId = getSelectedCustomerId();
        if (selectedTicketId == -1 || customerId == -1) {
            JOptionPane.showMessageDialog(this, "Избери заявка от таблицата за изтриване.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Сигурен ли си, че искаш да изтриеш избраната сервизна заявка?",
                "Потвърждение",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            ticketRepo.delete(selectedTicketId);
            lblStatus.setText("Изтрита е сервизна заявка.");
            clearTicketFields();
            loadTicketsTable(customerId);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Грешка при изтриване на заявка", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnDeleteTicketActionPerformed

    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyReleased
        filterCustomersTable();
    }//GEN-LAST:event_txtSearchKeyReleased

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchActionPerformed

    private void txtEmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEmailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEmailActionPerformed

    private void txtPhoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPhoneActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPhoneActionPerformed

    private void tblCustomersMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblCustomersMouseClicked
        int row = tblCustomers.getSelectedRow();
        if (row == -1) {
            return;
        }
        txtFullName.setText(String.valueOf(tblCustomers.getValueAt(row, 1)));
        txtCompany.setText(String.valueOf(tblCustomers.getValueAt(row, 2)));
        txtPhone.setText(String.valueOf(tblCustomers.getValueAt(row, 3)));
        txtEmail.setText(String.valueOf(tblCustomers.getValueAt(row, 4)));
        clearTicketFields();
        loadTicketsTable(getSelectedCustomerId());
    }//GEN-LAST:event_tblCustomersMouseClicked

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        int id = getSelectedCustomerId();
        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Избери клиент от таблицата за редакция.");
            return;
        }
        if (!formIsValid()) {
            return;
        }

        Customer c = new Customer(
            id,
            txtFullName.getText().trim(),
            txtCompany.getText().trim(),
            txtPhone.getText().trim(),
            txtEmail.getText().trim()
        );

        try {
            int result = customerRepo.update(c);
            lblStatus.setText("Обновен запис (" + result + ").");
            clearFields();
            loadCustomersTable();
            updateStatusCount();
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Грешка при редакция", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        if (!formIsValid()) {
            return;
        }
        Customer c = new Customer(
            txtFullName.getText().trim(), txtCompany.getText().trim(), txtPhone.getText().trim(), txtEmail.getText().trim());

        try {
            int result = customerRepo.insert(c);
            lblStatus.setText("Добавен е " + result + "запис.");
            clearFields();
            loadCustomersTable();
            updateStatusCount();
            JOptionPane.showMessageDialog(this, "Добавен клиент: " + c);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Грешка в базата", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void txtFullNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFullNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtFullNameActionPerformed

    private void btnSampleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSampleActionPerformed
        try {
            if (customerRepo.count() == 0) {
                customerRepo.insert(new Customer("Иван Петров", "Делта Офис ООД", "0888123456", "i.petrov@deltaoffice.bg"));
                customerRepo.insert(new Customer("Мария Георгиева", "", "0899223344", "maria.g@mail.bg"));
                customerRepo.insert(new Customer("Георги Димитров", "Принт Техник ЕООД", "0877556677", ""));
                loadCustomersTable();
                updateStatusCount();
                lblStatus.setText("Добавени са 3 примерни клиента.");
            } else {
                JOptionPane.showMessageDialog(this, "В базата вече има клиенти.");
            }
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Грешка в базата", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnSampleActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        int id = getSelectedCustomerId();
        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Избери клиент от таблицата за изтриване.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Сигурен ли си, че искаш да изтриеш избрания клиент?",
            "Потвърждение",
            JOptionPane.YES_NO_OPTION
        );
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            int result = customerRepo.delete(id);
            lblStatus.setText("Изтрит запис (" + result + ").");
            clearFields();
            loadCustomersTable();
            updateStatusCount();
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Грешка при изтриване", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new MainFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnAddTicket;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnDeleteTicket;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnEditTicket;
    private javax.swing.JButton btnSample;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lblCompany;
    private javax.swing.JLabel lblDevice;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblFullName;
    private javax.swing.JLabel lblIssue;
    private javax.swing.JLabel lblPhone;
    private javax.swing.JLabel lblPrice;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblSelectedCustomer;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblStatus2;
    private javax.swing.JTable tblCustomers;
    private javax.swing.JTable tblTickets;
    private javax.swing.JTextField txtCompany;
    private javax.swing.JTextField txtDevice;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtFullName;
    private javax.swing.JTextField txtIssue;
    private javax.swing.JTextField txtPhone;
    private javax.swing.JTextField txtPrice;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables

    private void clearField() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void filterCustomerTable() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
