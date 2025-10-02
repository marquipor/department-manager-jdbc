
package com.github.marquipor.departmentmanagerjdbc;

import javax.swing.JOptionPane;


public class DepartmentWindow extends javax.swing.JFrame {

 
    public DepartmentWindow() {
        initComponents();
    }

  
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        deleteDepartment1 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jl_codigo = new javax.swing.JLabel();
        jl_nombre = new javax.swing.JLabel();
        jl_manager = new javax.swing.JLabel();
        jl_localizacion1 = new javax.swing.JLabel();
        txtCode = new javax.swing.JTextField();
        txtLocationId = new javax.swing.JTextField();
        txtName = new javax.swing.JTextField();
        txtManagerID = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        textArea = new javax.swing.JTextArea();
        showDepartments = new javax.swing.JButton();
        insertDepartment = new javax.swing.JButton();
        updateDepartment = new javax.swing.JButton();
        deleteDepartment = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        jl_cabecera = new javax.swing.JLabel();
        findByCode = new javax.swing.JButton();
        Clear = new javax.swing.JButton();

        deleteDepartment1.setText("Borrar");
        deleteDepartment1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteDepartment1ActionPerformed(evt);
            }
        });

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("BD Departamentos");

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));

        jl_codigo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jl_codigo.setText("CODE");

        jl_nombre.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jl_nombre.setText("NAME");

        jl_manager.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jl_manager.setText("MANAGER ID");

        jl_localizacion1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jl_localizacion1.setText("LOCATION ID");

        textArea.setEditable(false);
        textArea.setColumns(20);
        textArea.setRows(5);
        jScrollPane1.setViewportView(textArea);

        showDepartments.setText("Show all");
        showDepartments.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showDepartmentsActionPerformed(evt);
            }
        });

        insertDepartment.setText("Insert");
        insertDepartment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                insertDepartmentActionPerformed(evt);
            }
        });

        updateDepartment.setText("Update");
        updateDepartment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateDepartmentActionPerformed(evt);
            }
        });

        deleteDepartment.setText("Delete");
        deleteDepartment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteDepartmentActionPerformed(evt);
            }
        });

        jl_cabecera.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jl_cabecera.setText("Display departments information");

        findByCode.setText("Find by ID");
        findByCode.setActionCommand("Find by code");
        findByCode.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                findByCodeActionPerformed(evt);
            }
        });

        Clear.setText("Clear");
        Clear.setActionCommand("");
        Clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ClearActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 373, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(197, 515, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(insertDepartment)
                        .addGap(18, 18, 18)
                        .addComponent(updateDepartment)
                        .addGap(18, 18, 18)
                        .addComponent(deleteDepartment)
                        .addGap(18, 18, 18)
                        .addComponent(findByCode)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jl_localizacion1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jl_manager, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jl_nombre, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jl_codigo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(35, 35, 35)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtCode, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtLocationId, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtManagerID, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 110, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 418, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(jl_cabecera)
                                .addGap(121, 121, 121))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(showDepartments)
                                .addGap(18, 18, 18)
                                .addComponent(Clear)))
                        .addGap(26, 26, 26))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jl_cabecera)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane1)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jl_codigo)
                                    .addComponent(txtCode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jl_nombre)
                                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jl_localizacion1)
                                    .addComponent(txtLocationId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(24, 24, 24)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jl_manager)
                                    .addComponent(txtManagerID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(18, 18, 18)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(showDepartments)
                        .addComponent(Clear)))
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(insertDepartment)
                    .addComponent(findByCode)
                    .addComponent(updateDepartment)
                    .addComponent(deleteDepartment))
                .addContainerGap(47, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
// ================= Helper methods =================
    
      private  void clearFields(){
        txtCode.setText("");
        txtName.setText("");
        txtLocationId.setText("");
        txtManagerID.setText("");
            
    }

    
   // ================= Button Actions =================

    private void showDepartmentsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showDepartmentsActionPerformed
        
        DatabaseManager db = new DatabaseManager();
        try{
        String allDepartments = db.findAllDepartments();
        
        if(allDepartments.equals("")){
            textArea.setText("The database is empty");
        }else{
            textArea.setText( "Code\tName\tLocation ID\tManager ID\n" + allDepartments);
        }
      }catch(Exception e){
        JOptionPane.showMessageDialog(null, BASIC_ERROR_MSG);

      }
    }//GEN-LAST:event_showDepartmentsActionPerformed

    private void insertDepartmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_insertDepartmentActionPerformed

        if(txtCode.getText().trim().isEmpty() || txtName.getText().trim().isEmpty() || 
            txtLocationId.getText().trim().isEmpty()|| txtManagerID.getText().trim().isEmpty()){
           JOptionPane.showMessageDialog(null, "Please fill in all fields");
            return;
        }
  
        try{
            Department d = new Department();
            d.setCode(Integer.parseInt(txtCode.getText()));
            d.setName(txtName.getText());
            d.setLocationId(Integer.parseInt(txtLocationId.getText()));
            d.setManagerId(Integer.parseInt(txtManagerID.getText()));
            
            DatabaseManager db = new DatabaseManager();
            db.insertDepartment(d);
            textArea.setText(db.findAllDepartments());
            clearFields();

        }catch(Exception e){
            JOptionPane.showMessageDialog(null, BASIC_ERROR_MSG);
        }

    }//GEN-LAST:event_insertDepartmentActionPerformed

    private void updateDepartmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateDepartmentActionPerformed
   
        DatabaseManager db = new DatabaseManager();

        if(txtCode.getText().trim().isEmpty()){
           JOptionPane.showMessageDialog(this, "The 'Code' field cannot be empty.");
           return;
       }

       try {
           int code = Integer.parseInt(txtCode.getText());
           Department d = db.findDepartmentByCode(code);

           if(d == null){
               JOptionPane.showMessageDialog(this, "Department with this code does not exist.");
               return;
           }

           if(txtName.getText().trim().isEmpty() && txtLocationId.getText().trim().isEmpty() && 
              txtManagerID.getText().trim().isEmpty()){

               txtName.setText(d.getName());
               txtLocationId.setText(String.valueOf(d.getLocationId()));
               txtManagerID.setText(String.valueOf(d.getManagerId()));

               JOptionPane.showMessageDialog(this, "Modify the fields and press Update again.");
               return;
           }

           d.setName(txtName.getText());
           d.setLocationId(Integer.parseInt(txtLocationId.getText()));
           d.setManagerId(Integer.parseInt(txtManagerID.getText()));

           db.updateDepartment(d);
           JOptionPane.showMessageDialog(this, "Department updated successfully.");
           clearFields();
           textArea.setText(db.findAllDepartments());

       } catch(NumberFormatException e){
           JOptionPane.showMessageDialog(this, "Please enter valid numeric values for Code, Location ID, and Manager ID.");
       } catch(Exception e){
           JOptionPane.showMessageDialog(this, "An error occurred while updating the department.");
       }
   
    }//GEN-LAST:event_updateDepartmentActionPerformed

    private void deleteDepartmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteDepartmentActionPerformed
        DatabaseManager db = new DatabaseManager();
       
        if(txtCode.getText().trim().isEmpty()){
           JOptionPane.showMessageDialog(null, "The 'Code' field cannot be empty.");
            return;
        }
        
        try{
            int code = Integer.parseInt(txtCode.getText());
            Department d = db.findDepartmentByCode(code);
            
            if(d==null){
                JOptionPane.showMessageDialog(null, "The department does not exist");
            }else{
                txtName.setText(d.getName());
                txtLocationId.setText(String.valueOf(d.getLocationId()));
                txtManagerID.setText(String.valueOf(d.getManagerId()));
 
                int confirm = JOptionPane.showConfirmDialog(null, 
                    "Are you sure you want to delete this department?", 
                    "Confirm deletion", JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {

                    db.deleteDepartment(d);
                    textArea.setText(db.findAllDepartments());
                } else {
                    JOptionPane.showMessageDialog(null, "The department was not deleted.");
                }
            }    
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, BASIC_ERROR_MSG);
        }   
        
        clearFields();
    }//GEN-LAST:event_deleteDepartmentActionPerformed

    private void deleteDepartment1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteDepartment1ActionPerformed
    }//GEN-LAST:event_deleteDepartment1ActionPerformed

    private void findByCodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_findByCodeActionPerformed
        DatabaseManager db=new DatabaseManager();
        try{
            int code = Integer.parseInt(txtCode.getText());
            Department d = db.findDepartmentByCode(code);
            
            textArea.setText(d.toString());
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Insert a valid code");

        }
    }//GEN-LAST:event_findByCodeActionPerformed

    private void ClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ClearActionPerformed
        // TODO add your handling code here:
        clearFields();
        textArea.setText("");
    }//GEN-LAST:event_ClearActionPerformed

    
  

    public static void main(String args[]) {

        DatabaseManager db = new DatabaseManager();
        db.testConnection();

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DepartmentWindow().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Clear;
    private javax.swing.JButton deleteDepartment;
    private javax.swing.JButton deleteDepartment1;
    private javax.swing.JButton findByCode;
    private javax.swing.JButton insertDepartment;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel jl_cabecera;
    private javax.swing.JLabel jl_codigo;
    private javax.swing.JLabel jl_localizacion1;
    private javax.swing.JLabel jl_manager;
    private javax.swing.JLabel jl_nombre;
    private javax.swing.JButton showDepartments;
    private javax.swing.JTextArea textArea;
    private javax.swing.JTextField txtCode;
    private javax.swing.JTextField txtLocationId;
    private javax.swing.JTextField txtManagerID;
    private javax.swing.JTextField txtName;
    private javax.swing.JButton updateDepartment;
    // End of variables declaration//GEN-END:variables
    private static final String BASIC_ERROR_MSG =  "An unexpected error occurred. Please try again.";

}
