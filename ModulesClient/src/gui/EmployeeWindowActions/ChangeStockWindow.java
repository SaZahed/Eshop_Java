package gui.EmployeeWindowActions;

import exceptions.ItemDoesNotExistException;
import gui.GUI;
import gui.ItemTableModel;
import domain.EShop;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChangeStockWindow extends JFrame implements ActionListener {

    private JPanel changeStockWindow;
    private EShop eShop;
    private GUI guiReference;
    private JTable itemsTable;
    private ItemTableModel itemTableModel;
    private JTextField iDTextfield;
    private JTextField anzahlTextField;
    private JButton erhoehen;
    private JButton senken;


    public ChangeStockWindow(EShop eShop, GUI guiReference) {
        this.eShop = eShop;
        this.guiReference = guiReference;
        changeStockWindow = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        iDTextfield = new JTextField(20);
        anzahlTextField = new JTextField(20);

        erhoehen = new JButton("Erhoehen");
        senken = new JButton("Senken");

        gbc.gridx = 0;
        gbc.gridy = 0;
        changeStockWindow.add(new JLabel("ID:"), gbc);
        gbc.gridx = 1;
        changeStockWindow.add(iDTextfield, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        changeStockWindow.add(new JLabel("Anzahl:"), gbc);
        gbc.gridx = 1;
        changeStockWindow.add(anzahlTextField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        changeStockWindow.add(erhoehen, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        changeStockWindow.add(senken, gbc);

        itemTableModel = new ItemTableModel(eShop.getItemArrayList());
        itemsTable = new JTable(itemTableModel);
        JScrollPane scrollPane = new JScrollPane(itemsTable);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        changeStockWindow.add(scrollPane, gbc);

        erhoehen.addActionListener(this);
        senken.addActionListener(this);
    }

    public JPanel getPanel() {
        return changeStockWindow;
    }
    @Override
    public void actionPerformed(ActionEvent event) {
        Object source = event.getSource();

        try {
            int id = Integer.parseInt(iDTextfield.getText());
            int anzahl = Integer.parseInt(anzahlTextField.getText());

            if (source == erhoehen) {
                eShop.increaseStock(id, anzahl);
                JOptionPane.showMessageDialog(ChangeStockWindow.this, "Bestand um " + anzahl + " erhöht.");
            } else if (source == senken) {
                eShop.decreaseStock(id, anzahl);
                JOptionPane.showMessageDialog(ChangeStockWindow.this, "Bestand um " + anzahl + " gesenkt.");
            }

            clearFields();
            guiReference.showEmployeeWindow();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(ChangeStockWindow.this, "Ungültige Eingabe! Bitte geben Sie gültige Zahlen ein.", "Fehler", JOptionPane.ERROR_MESSAGE);
        } catch (ItemDoesNotExistException ex) {
            JOptionPane.showMessageDialog(ChangeStockWindow.this, ex.getMessage());
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(ChangeStockWindow.this, ex.getMessage(), "Fehler", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(ChangeStockWindow.this, "Ein unerwarteter Fehler ist aufgetreten: " + ex.getMessage(), "Fehler", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields(){
        iDTextfield.setText("");
        anzahlTextField.setText("");
    }

}
