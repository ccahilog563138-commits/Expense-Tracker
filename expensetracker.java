package cahilog2;

import javax.swing.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;


public class expensetracker {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JFrame frame = new JFrame("Expense Tracker");
        frame.setSize(350, 300);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblReceipt = new JLabel("Receipt Number:");
        lblReceipt.setBounds(20, 20, 120, 25);
        frame.add(lblReceipt);

        JLabel lblStore = new JLabel("Store Name:");
        lblStore.setBounds(20, 50, 120, 25);
        frame.add(lblStore);

        JLabel lblTotal = new JLabel("Total Cost:");
        lblTotal.setBounds(20, 80, 120, 25);
        frame.add(lblTotal);

        JLabel lblTax = new JLabel("Tax (12%):");
        lblTax.setBounds(20, 110, 120, 25);
        frame.add(lblTax);

        JLabel lblFinal = new JLabel("Final Amount:");
        lblFinal.setBounds(20, 140, 120, 25);
        frame.add(lblFinal);

        JTextField txtReceipt = new JTextField();
        txtReceipt.setBounds(150, 20, 150, 25);
        frame.add(txtReceipt);

        JTextField txtStore = new JTextField();
        txtStore.setBounds(150, 50, 150, 25);
        frame.add(txtStore);

        JTextField txtTotal = new JTextField();
        txtTotal.setBounds(150, 80, 150, 25);
        frame.add(txtTotal);

        JTextField txtTax = new JTextField();
        txtTax.setBounds(150, 110, 150, 25);
        txtTax.setEditable(false);
        frame.add(txtTax);

        JTextField txtFinal = new JTextField();
        txtFinal.setBounds(150, 140, 150, 25);
        txtFinal.setEditable(false);
        frame.add(txtFinal);

        JButton btnRecord = new JButton("Record");
        btnRecord.setBounds(50, 190, 100, 30);
        frame.add(btnRecord);

        JButton btnClear = new JButton("Clear");
        btnClear.setBounds(170, 190, 100, 30);
        frame.add(btnClear);

        btnRecord.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double total = Double.parseDouble(txtTotal.getText());

                    double tax = total * 0.12;
                    double finalAmount = total + tax;

                    txtTax.setText(String.format("%.2f", tax));
                    txtFinal.setText(String.format("%.2f", finalAmount));

                    FileWriter writer = new FileWriter("expenses.txt", true);
                    writer.write("Receipt: " + txtReceipt.getText() + "\n");
                    writer.write("Store: " + txtStore.getText() + "\n");
                    writer.write("Total Cost: " + total + "\n");
                    writer.write("Tax: " + tax + "\n");
                    writer.write("Final Amount: " + finalAmount + "\n");
                    writer.close();

                    JOptionPane.showMessageDialog(frame, "Saved successfully!");

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Enter valid number!");
                } catch (IOException x) {
                    JOptionPane.showMessageDialog(frame, "Error saving file!");
                }
            }
        }
        );

        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                txtReceipt.setText("");
                txtStore.setText("");
                txtTotal.setText("");
                txtTax.setText("");
                txtFinal.setText("");
            }
        });

        frame.setVisible(true);

	}

}
