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

    public MainFrame() {
        initComponents();
    }

    public MainFrame(Connect db) {
        this.db = db;
        this.customerRepo = new CustomerRepository(db);
        initComponents();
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
                new Object[]{"ID", "Име", "Фирма", "Телефон", "Имейл"}, 0) {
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
                }
                );
            }
            tblCustomers.setModel(model);
        } catch (java.sql.SQLException ex) {
            lblStatus.setText("Грешка при зареждане на таблицата.");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Грешка при таблица", JOptionPane.ERROR_MESSAGE);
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

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblFullName = new javax.swing.JLabel();
        txtFullName = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        lblStatus = new javax.swing.JLabel();
        lblPhone = new javax.swing.JLabel();
        txtPhone = new javax.swing.JTextField();
        lblCompany = new javax.swing.JLabel();
        txtCompany = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCustomers = new javax.swing.JTable();
        btnEdit = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnSample = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("FixDesk - Сервиз за офис техника");
        setPreferredSize(new java.awt.Dimension(900, 700));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        lblFullName.setText("Име на клиент");

        txtFullName.setPreferredSize(new java.awt.Dimension(80, 20));
        txtFullName.addActionListener(this::txtFullNameActionPerformed);

        btnAdd.setText("Добави клиент");
        btnAdd.addActionListener(this::btnAddActionPerformed);

        lblStatus.setText("Готово");

        lblPhone.setText("Телефон");

        txtPhone.setPreferredSize(new java.awt.Dimension(80, 20));
        txtPhone.addActionListener(this::txtPhoneActionPerformed);

        lblCompany.setText("Фирма");

        txtCompany.setPreferredSize(new java.awt.Dimension(80, 20));

        lblEmail.setText("Имейл");

        txtEmail.setPreferredSize(new java.awt.Dimension(80, 20));
        txtEmail.addActionListener(this::txtEmailActionPerformed);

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

        btnEdit.setText("Обнови избрания");
        btnEdit.addActionListener(this::btnEditActionPerformed);

        btnDelete.setText("Изтрий избрания");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);

        btnSample.setText("Примерни клиенти");
        btnSample.addActionListener(this::btnSampleActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnAdd)
                        .addGap(18, 18, 18)
                        .addComponent(btnEdit)
                        .addGap(18, 18, 18)
                        .addComponent(btnDelete)
                        .addGap(18, 18, 18)
                        .addComponent(btnSample)
                        .addGap(29, 29, 29)
                        .addComponent(lblStatus))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblEmail)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                    .addComponent(lblCompany)
                                    .addGap(127, 127, 127)
                                    .addComponent(txtCompany, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                    .addComponent(lblPhone)
                                    .addGap(116, 116, 116)
                                    .addComponent(txtPhone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                    .addComponent(lblFullName)
                                    .addGap(84, 84, 84)
                                    .addComponent(txtFullName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(26, 26, 26)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(95, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addGap(18, 18, 18))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtFullName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblFullName))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblPhone)
                            .addComponent(txtPhone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblCompany)
                            .addComponent(txtCompany, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblEmail)
                            .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(87, 201, Short.MAX_VALUE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAdd)
                    .addComponent(btnDelete)
                    .addComponent(btnEdit)
                    .addComponent(btnSample)
                    .addComponent(lblStatus))
                .addGap(15, 15, 15))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        if (!formIsValid()) {
            return;
        }
        Customer c = new Customer(
                txtFullName.getText().trim(), txtCompany.getText().trim(), txtPhone.getText().trim(), txtEmail.getText().trim());

        try {
            int result = customerRepo.insert(c);
            lblStatus.setText(result + "ред е добавен.");
            clearFields();
            loadCustomersTable();
            updateStatusCount();
            JOptionPane.showMessageDialog(this, "Добавен клиент: " + c);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Грешка в базата", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        if (confirmExit()) {
            setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        } else {
            setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        }
    }//GEN-LAST:event_formWindowClosing

    private void txtFullNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFullNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtFullNameActionPerformed

    private void txtEmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEmailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEmailActionPerformed

    private void txtPhoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPhoneActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPhoneActionPerformed
    private int getSelectedCustomerId() {
        int row = tblCustomers.getSelectedRow();
        if (row == -1) {
            return -1;
        }
        return Integer.parseInt(tblCustomers.getValueAt(row, 0).toString());
    }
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

    private void tblCustomersMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblCustomersMouseClicked
        int row = tblCustomers.getSelectedRow();
        if (row == -1) {
            return;
        }
        txtFullName.setText(String.valueOf(tblCustomers.getValueAt(row, 1)));
        txtCompany.setText(String.valueOf(tblCustomers.getValueAt(row, 2)));
        txtPhone.setText(String.valueOf(tblCustomers.getValueAt(row, 3)));
        txtEmail.setText(String.valueOf(tblCustomers.getValueAt(row, 4)));
    }//GEN-LAST:event_tblCustomersMouseClicked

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
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnSample;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCompany;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblFullName;
    private javax.swing.JLabel lblPhone;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JTable tblCustomers;
    private javax.swing.JTextField txtCompany;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtFullName;
    private javax.swing.JTextField txtPhone;
    // End of variables declaration//GEN-END:variables

    private void clearField() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
