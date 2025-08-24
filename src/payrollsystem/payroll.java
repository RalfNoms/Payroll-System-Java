/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package payrollsystem;

import java.awt.Image;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.regex.Pattern;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

/**
 *
 * @author JOHN MICHAEL
 */
public class payroll extends javax.swing.JFrame {

    /**
     * Creates new form payroll
     */
    public payroll() {
        initComponents();
        show_user();
    }
    
    public ArrayList<PayrollSystem> userList() {
        ArrayList<PayrollSystem> userList = new ArrayList();
        try {
            Connection conn = DBconnection.connectDb();
            String query = "SELECT * FROM `employee` ";

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(query);

            PayrollSystem employee;
            while (rs.next()) {
                employee = new PayrollSystem(rs.getInt("id"), rs.getString("name"),rs.getString("department"), rs.getInt("days"), rs.getInt("rate"), rs.getInt("tax"), rs.getInt("salary"));
                userList.add(employee);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return userList;
    }

    public void show_user() {
        ArrayList<PayrollSystem> list = userList();
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        Object[] row = new Object[7];
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }
        for (int i = 0; i < list.size(); i++) {
            row[0] = list.get(i).getId();
            row[1] = list.get(i).getname();
            row[2] = list.get(i).getdepartment();
            row[3] = list.get(i).getday();
            row[4] = list.get(i).getrate();
            row[5] = list.get(i).gettax();
            row[6] = list.get(i).getsalary();
            model.addRow(row);
        }

    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtID = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        txtage = new javax.swing.JTextField();
        txtDays = new javax.swing.JTextField();
        txtRate = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        BtnCalculate = new javax.swing.JButton();
        BtnAdd = new javax.swing.JButton();
        BtnUpdate = new javax.swing.JButton();
        BtnDelete = new javax.swing.JButton();
        BtnClear = new javax.swing.JButton();
        txtpaid = new javax.swing.JButton();
        txtpayEmployee = new javax.swing.JButton();
        txtTax = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txtpaid1 = new javax.swing.JButton();
        txtSalary = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        area = new javax.swing.JTextArea();
        txtpayEmployee1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setText("PAYROLL SYSTEM PROTOTYPE");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("ID:");

        txtID.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel4.setText("Age:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setText("No. of Days:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setText("Rate Per Day:");

        txtName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNameActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setText("Salary:");

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Name", "Age", "Rate ", "Days", "Tax", "Salary"
            }
        ));
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(table);

        BtnCalculate.setText("Calculate");
        BtnCalculate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCalculateActionPerformed(evt);
            }
        });

        BtnAdd.setText("Add");
        BtnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAddActionPerformed(evt);
            }
        });

        BtnUpdate.setText("Update");
        BtnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnUpdateActionPerformed(evt);
            }
        });

        BtnDelete.setText("Delete");
        BtnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDeleteActionPerformed(evt);
            }
        });

        BtnClear.setText("Clear");
        BtnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnClearActionPerformed(evt);
            }
        });

        txtpaid.setText("Paid Details");
        txtpaid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtpaidActionPerformed(evt);
            }
        });

        txtpayEmployee.setText("Employee Paid");
        txtpayEmployee.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtpayEmployeeActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setText("Tax:");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel9.setText("Name:");

        txtpaid1.setText("Generate Receipt");
        txtpaid1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtpaid1ActionPerformed(evt);
            }
        });

        txtSalary.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        area.setColumns(20);
        area.setRows(5);
        jScrollPane2.setViewportView(area);

        txtpayEmployee1.setText("Print Receipt");
        txtpayEmployee1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtpayEmployee1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(jLabel4)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtage, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(txtDays, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(txtRate, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(7, 7, 7)
                                    .addComponent(txtTax, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(37, 37, 37)
                                .addComponent(txtSalary, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(13, 13, 13)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 422, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(1, 1, 1)
                                .addComponent(BtnAdd)
                                .addGap(49, 49, 49)
                                .addComponent(BtnUpdate)
                                .addGap(37, 37, 37)
                                .addComponent(BtnDelete))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(45, 45, 45)
                        .addComponent(BtnCalculate)
                        .addGap(31, 31, 31)
                        .addComponent(txtpayEmployee)
                        .addGap(18, 18, 18)
                        .addComponent(txtpaid, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtpaid1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(BtnClear)
                            .addComponent(txtpayEmployee1))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 17, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 284, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(200, 200, 200)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane2)
                        .addContainerGap())
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel2)
                                    .addComponent(txtID))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel9))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtage, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel4))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtDays, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel5))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtRate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel6))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 33, Short.MAX_VALUE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtTax, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel8)))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(BtnAdd)
                            .addComponent(BtnUpdate)
                            .addComponent(BtnDelete)
                            .addComponent(BtnClear)
                            .addComponent(jLabel7)
                            .addComponent(txtSalary))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtpaid)
                            .addComponent(txtpayEmployee)
                            .addComponent(BtnCalculate)
                            .addComponent(txtpaid1)
                            .addComponent(txtpayEmployee1))
                        .addGap(0, 23, Short.MAX_VALUE))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(257, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNameActionPerformed
               // TODO add your handling code here:
    }//GEN-LAST:event_txtNameActionPerformed

    private void BtnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnClearActionPerformed
        txtID.setText("");
        txtName.setText("");
        txtage.setText("");
        txtDays.setText("");
        txtRate.setText("");
        txtSalary.setText("");
        txtTax.setText("");
    }//GEN-LAST:event_BtnClearActionPerformed

    private void BtnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDeleteActionPerformed
        try {
            Connection conn = null;
            conn = DBconnection.connectDb();
            String query = "DELETE FROM `employee` WHERE id =" + txtID.getText();

            Statement st = conn.createStatement();
            st.executeUpdate(query);
            show_user();

            JOptionPane.showMessageDialog(null, "Data is Deleted successfully.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_BtnDeleteActionPerformed

    private void BtnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnUpdateActionPerformed
        try {
             if (txtName.getText().trim().isEmpty() ||
            txtage.getText().trim().isEmpty() ||
            txtDays.getText().trim().isEmpty() ||
            txtRate.getText().trim().isEmpty() ||
            txtTax.getText().trim().isEmpty() ||
            txtSalary.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(null, "All fields are required.");
            return;  // Exit the method if any field is empty
        }
            Connection conn = null;
            conn = DBconnection.connectDb();
            
            int row = table.getSelectedRow();
            String value = (table.getModel().getValueAt(row, 0).toString());
            
            String query = "UPDATE `employee` SET name=?, department= ?, days=?, rate=?, tax=?, salary=? WHERE id=" + value;
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, txtName.getText());
            pst.setString(2, txtage.getText());
            pst.setInt(3, Integer.parseInt(txtDays.getText()));  
            pst.setInt(4, Integer.parseInt(txtRate.getText())); 
            pst.setInt(5, Integer.parseInt(txtTax.getText())); 
            pst.setInt(6, Integer.parseInt(txtSalary.getText()));

            pst.executeUpdate();

            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.setRowCount(0);
            show_user();

            JOptionPane.showMessageDialog(null, "successful");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_BtnUpdateActionPerformed

    private void BtnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAddActionPerformed
        try {
           
            if (txtName.getText().trim().isEmpty() ||
            txtage.getText().trim().isEmpty() ||
            txtDays.getText().trim().isEmpty() ||
            txtRate.getText().trim().isEmpty() ||
            txtTax.getText().trim().isEmpty() ||
            txtSalary.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(null, "All fields are required.");
            return;  // Exit the method if any field is empty
        }
            
            Connection conn = null;
            conn = DBconnection.connectDb();

            String query = "INSERT INTO `employee` (`name`, `department`, `days`, `rate`, `tax`, `salary`) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, txtName.getText());
            pst.setString(2, txtage.getText());
            int day = Integer.parseInt(txtDays.getText());
            pst.setInt(3, day);
            int rate = Integer.parseInt(txtRate.getText());
            pst.setInt(4, rate);
            int tax = Integer.parseInt(txtTax.getText());
            pst.setInt(5, tax);
            int salary = Integer.parseInt(txtSalary.getText());
            pst.setInt(6, salary);
           

            pst.executeUpdate();
            
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.setRowCount(0);
            
          

            JOptionPane.showMessageDialog(null, "successful");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_BtnAddActionPerformed

    private void BtnCalculateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCalculateActionPerformed
        int DAYS = Integer.parseInt(txtDays.getText());
        int RATE = Integer.parseInt(txtRate.getText());
        int TAX = Integer.parseInt(txtTax.getText());
        int sum = DAYS * RATE;
        int Tax = sum - TAX;
        txtSalary.setText(Integer.toString(Tax));
    }//GEN-LAST:event_BtnCalculateActionPerformed

    private void tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableMouseClicked
        int i = table.getSelectedRow();
        TableModel model = table.getModel();
        txtID.setText(model.getValueAt(i, 0).toString());
        txtName.setText(model.getValueAt(i, 1).toString());
        txtage.setText(model.getValueAt(i, 2).toString());
        txtDays.setText(model.getValueAt(i, 3).toString());
        txtRate.setText(model.getValueAt(i, 4).toString());
        txtTax.setText(model.getValueAt(i, 5).toString());
        txtSalary.setText(model.getValueAt(i, 6).toString());
    }//GEN-LAST:event_tableMouseClicked

    private void txtpaidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtpaidActionPerformed
        paidEmployee employeeFrame = new paidEmployee();
        employeeFrame.setVisible(true);
    }//GEN-LAST:event_txtpaidActionPerformed

    private void txtpayEmployeeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtpayEmployeeActionPerformed
        try {
    Connection conn = null;
    conn = DBconnection.connectDb();

    // Fetch the selected employee's data before deletion
    String selectQuery = "SELECT * FROM `employee` WHERE id = " + txtID.getText();
    Statement selectStmt = conn.createStatement();
    ResultSet rs = selectStmt.executeQuery(selectQuery);

    if (rs.next()) {
        // Extract the data from the selected row
        String id = rs.getString("id");
        String name = rs.getString("name");
        String department = rs.getString("department");
        int days = rs.getInt("days");
        int rate = rs.getInt("rate");
        int tax = rs.getInt("tax");
        int salary = rs.getInt("salary");
        
        // Insert the selected row into the paidEmployee table
        String insertQuery = "INSERT INTO `paidEmployee` (ID, name, department, days, rate, tax, salary) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement insertStmt = conn.prepareStatement(insertQuery);
        insertStmt.setString(1, id);
        insertStmt.setString(2, name);
        insertStmt.setString(3, department);
        insertStmt.setInt(4, days);
        insertStmt.setInt(5, rate);
        insertStmt.setInt(6, tax);
        insertStmt.setInt(7, salary);
        insertStmt.executeUpdate();
    }

    // Now delete the row from the employee table
    String deleteQuery = "DELETE FROM `employee` WHERE id = " + txtID.getText();
    Statement deleteStmt = conn.createStatement();
    deleteStmt.executeUpdate(deleteQuery);

    show_user();  // Refresh the table to reflect changes

    JOptionPane.showMessageDialog(null, "Data is transferred and deleted successfully.");
        } 
        catch (Exception e) {
          JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_txtpayEmployeeActionPerformed

    private void txtpaid1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtpaid1ActionPerformed
             Date obj = new Date();
             Date ob1 = new Date();
             
    
    // Format the date as per your requirement
     SimpleDateFormat dateFormatter = new SimpleDateFormat("MM-dd-yyyy");  // Date Format
    SimpleDateFormat timeFormatter = new SimpleDateFormat("HH:mm:ss");   // Time Format

    // Format the current date and time
    String date = dateFormatter.format(obj);
    String time = timeFormatter.format(ob1);
          area.setText("********************************************************\n" +
                  "                    * Employee Payroll Receipt *" +
                  "\n********************************************************\n" + "Date: " + date  + "\n" + "Time: "+ time + "\n" +
                  "Employee ID:   " + txtID.getText()+ "\n" +
                  "Employee Name:   " + txtName.getText() + "\n" + 
                  "Employee Age:   " + txtage.getText()+ "\n" + 
                  "Employee Days:   " + txtDays.getText() + "\n" +
                  "Employee Day Rate:   " + txtRate.getText() + "\n" + 
                  "Employee Tax:   " + txtTax.getText() + "\n" +
                  "Employee Salary:   " + txtSalary.getText() + "\n" +
                  "********************************************************\n"+ 
                  "                    * Employee Payroll Receipt * \n" +
                  "********************************************************");
           
    }//GEN-LAST:event_txtpaid1ActionPerformed

    private void txtpayEmployee1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtpayEmployee1ActionPerformed
        try{
            area.print();
        }catch(Exception e){
            
        }
    }//GEN-LAST:event_txtpayEmployee1ActionPerformed

  
    
    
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
            java.util.logging.Logger.getLogger(payroll.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(payroll.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(payroll.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(payroll.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new payroll().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnAdd;
    private javax.swing.JButton BtnCalculate;
    private javax.swing.JButton BtnClear;
    private javax.swing.JButton BtnDelete;
    private javax.swing.JButton BtnUpdate;
    private javax.swing.JTextArea area;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable table;
    private javax.swing.JTextField txtDays;
    private javax.swing.JLabel txtID;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtRate;
    private javax.swing.JLabel txtSalary;
    private javax.swing.JTextField txtTax;
    private javax.swing.JTextField txtage;
    private javax.swing.JButton txtpaid;
    private javax.swing.JButton txtpaid1;
    private javax.swing.JButton txtpayEmployee;
    private javax.swing.JButton txtpayEmployee1;
    // End of variables declaration//GEN-END:variables
}
