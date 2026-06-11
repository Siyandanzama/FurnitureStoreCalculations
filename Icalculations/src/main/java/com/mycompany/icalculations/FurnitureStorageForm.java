/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.icalculations;

/**
 *
 * @author Siyanda
 */import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class FurnitureStorageForm {
     private JTextField txtCustomerName;
    private JComboBox<Integer> cmbDuration;
    private JTextField txtPrice;
    private JButton btnProcess;
    private JButton btnSave;

    public FurnitureStorageForm() {
        // Window Configuration
        setTitle("Furniture Storage");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        // Initialize Menu Bar 
        setupMenuBar();

        // Layout UI Components 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0: Customer Name
        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("Customer Name:"), gbc);
        gbc.gridx = 1;
        txtCustomerName = new JTextField(15);
        add(txtCustomerName, gbc);

        // Row 1: Duration Choice
        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Duration:"), gbc);
        gbc.gridx = 1;
        Integer[] durations = {3, 6, 12};
        cmbDuration = new JComboBox<>(durations);
        add(cmbDuration, gbc);

        // Row 2: Base Price
        gbc.gridx = 0; gbc.gridy = 2;
        add(new JLabel("Price:"), gbc);
        gbc.gridx = 1;
        txtPrice = new JTextField(15);
        add(txtPrice, gbc);

        // Row 3: Command Buttons
        gbc.gridx = 0; gbc.gridy = 3;
        btnProcess = new JButton("PROCESS");
        add(btnProcess, gbc);

        gbc.gridx = 1;
        btnSave = new JButton("SAVE");
        add(btnSave, gbc);

        // Wire Event Triggers
        btnProcess.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                processData();
            }
        });

        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveData();
            }
        });
    }

    private void setupMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // File Menu Element
        JMenu menuFile = new JMenu("File");
        JMenuItem itemExit = new JMenuItem("Exit");
        itemExit.addActionListener(e -> System.exit(0));
        menuFile.add(itemExit);

        // Tools Menu Element
        JMenu menuTools = new JMenu("Tools");
        JMenuItem itemProcess = new JMenuItem("Process");
        JMenuItem itemSave = new JMenuItem("Save");

        itemProcess.addActionListener(e -> processData());
        itemSave.addActionListener(e -> saveData());

        menuTools.add(itemProcess);
        menuTools.add(itemSave);

        menuBar.add(menuFile);
        menuBar.add(menuTools);
        setJMenuBar(menuBar);
    }

    // Core Business Logic Execution Block
    private Calculations validateAndCalculate() {
        try {
            String name = txtCustomerName.getText().trim();
            String priceStr = txtPrice.getText().trim();

            if (name.isEmpty() || priceStr.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please populate all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                return null;
            }

            double price = Double.parseDouble(priceStr);
            int duration = (int) cmbDuration.getSelectedItem();

            return new Calculations(price, duration);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Please enter a valid decimal number for price.", "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    private void processData() {
        Calculations calc = validateAndCalculate();
        if (calc != null) {
            String message = String.format(
                    "Customer Name: %s\nStorage Duration: %d\nVAT: R %.1f\nTOTAL: R %.1f",
                    txtCustomerName.getText(),
                    cmbDuration.getSelectedItem(),
                    calc.GetVat(),
                    calc.GetTotal()
            );
            JOptionPane.showMessageDialog(null, message, "Message", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void saveData() {
        Calculations calc = validateAndCalculate();
        if (calc != null) {
            try (FileWriter fw = new FileWriter("data.txt", true);
                 PrintWriter pw = new PrintWriter(fw)) {

                pw.println("DATA LOG");
                pw.println("******************************************");
                pw.println("Customer Name: " + txtCustomerName.getText());
                pw.println("Storage Duration: " + cmbDuration.getSelectedItem());
                pw.println(String.format("VAT: R %.1f", calc.GetVat()));
                pw.println(String.format("TOTAL: R %.1f", calc.GetTotal()));
                pw.println("******************************************");

                JOptionPane.showMessageDialog(null, "Data successfully written to data.txt", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null, "Error saving to file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] anonymity) {
        SwingUtilities.invokeLater(() -> new FurnitureStorageForm().setVisible(true));
    }

    private void setTitle(String furniture_Storage) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void setSize(int i, int i0) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void setLayout(GridBagLayout gridBagLayout) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void add(JLabel jLabel, GridBagConstraints gbc) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void add(JTextField txtCustomerName, GridBagConstraints gbc) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void setJMenuBar(JMenuBar menuBar) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void setVisible(boolean b) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void setDefaultCloseOperation(int EXIT_ON_CLOSE) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void setLocationRelativeTo(Object object) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void add(JComboBox<Integer> cmbDuration, GridBagConstraints gbc) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void add(JButton btnProcess, GridBagConstraints gbc) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
    

