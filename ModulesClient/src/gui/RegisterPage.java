package gui;

import domain.EShop;
import valueobjects.Address;
import valueobjects.Customer;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegisterPage extends JFrame {
    private JPanel registerPanel;
    private JTextField nameField;
    private JPasswordField passwordField;
    private JTextField streetField;
    private JTextField houseNumberField;
    private JTextField cityField;
    private JTextField postalCodeField;
    private JTextField countryField;
    private JButton registerButton;
    private JButton backButton;
    private EShop eShop;
    private GUI guiReference;

    public RegisterPage(EShop eShop, GUI guiReference) {
        this.eShop = eShop;
        this.guiReference = guiReference;
        registerPanel = new JPanel();

        this.setTitle("Registrieren");
        this.setSize(300, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new GridLayout(9, 2));

        nameField = new JTextField();
        passwordField = new JPasswordField();
        streetField = new JTextField();
        houseNumberField = new JTextField();
        cityField = new JTextField();
        postalCodeField = new JTextField();
        countryField = new JTextField();
        registerButton = new JButton("Registrieren");
        backButton = new JButton("Zurück");
        registerPanel.setLayout(new GridLayout(9, 2));

        registerPanel.add(new JLabel("Name:"));
        registerPanel.add(nameField);
        registerPanel.add(new JLabel("Passwort:"));
        registerPanel.add(passwordField);
        registerPanel.add(new JLabel("Straße:"));
        registerPanel.add(streetField);
        registerPanel.add(new JLabel("Hausnummer:"));
        registerPanel.add(houseNumberField);
        registerPanel.add(new JLabel("Stadt:"));
        registerPanel.add(cityField);
        registerPanel.add(new JLabel("Postleitzahl:"));
        registerPanel.add(postalCodeField);
        registerPanel.add(new JLabel("Land:"));
        registerPanel.add(countryField);
        registerPanel.add(registerButton);
        registerPanel.add(backButton);

        registerButton.addActionListener(new RegisterButtonListener());
        backButton.addActionListener(new BackButtonListener());

        this.add(registerPanel); //
    }

    public JPanel getPanel() {
        return registerPanel;
    }
    private class RegisterButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                String name = nameField.getText();
                String password = new String(passwordField.getPassword());
                String street = streetField.getText();
                int houseNumber = Integer.parseInt(houseNumberField.getText());
                String city = cityField.getText();
                int postalCode = Integer.parseInt(postalCodeField.getText());
                String country = countryField.getText();

                int customerId = eShop.getAvailableID("Customer");


                if (eShop.checkRegister(name)) {
                    JOptionPane.showMessageDialog(RegisterPage.this, "Sie sind bereits registriert!", "Fehler", JOptionPane.ERROR_MESSAGE);
                    clearFields();
                } else {

                    Address address = new Address(street, houseNumber, city, postalCode, country);
                    Customer customer = new Customer(customerId, name, password, address);

                    eShop.addCustomer(customer);
                    eShop.saveCustomer(customer);
                    //todo: Homepage
                    clearFields();
                    guiReference.showHomePage();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(RegisterPage.this, "Bitte geben Sie gültige Zahlen für Hausnummer und Postleitzahl ein.", "Fehler", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private class BackButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            guiReference.showHomePage();
        }
    }
    private void clearFields() {
        nameField.setText("");
        passwordField.setText("");
        streetField.setText("");
        houseNumberField.setText("");
        postalCodeField.setText("");
        cityField.setText("");
        countryField.setText("");

    }
}
