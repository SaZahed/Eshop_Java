package gui;

import gui.CustomerWindowActions.CustomerWindow;
import gui.CustomerWindowActions.ShoppingCartWindow;
import domain.EShop;
import valueobjects.Customer;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginPageCustomer extends JPanel implements ActionListener {
    private JButton loginButton;
    private JButton resetButton;
    private JTextField userNameField;//Textfield, damit die Daten verarbeitet werden können
    private JPasswordField userPasswordField;
    private JLabel messageLabel;
    private CustomerWindow customerWindow;
    private ShoppingCartWindow shoppingCartWindow;
    private EShop eShop;

    private GUI guiReference;

    public LoginPageCustomer(EShop eShop, GUI guiReference){
        this.eShop = eShop;
        this.guiReference = guiReference;
        // Frame Einstellungen
        this.setSize(640, 480);//Werte aus der Biblitothek

        // Layout-Manager setzen, sonst müssten wir feste werte haben
        this.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        // Komponenten initialisieren
        userNameField = new JTextField();
        userPasswordField = new JPasswordField();
        JLabel userNameLabel = new JLabel("Name:"); // Beschriftung für das Benutzernamenfeld
        JLabel userPasswordLabel = new JLabel("Passwort:");
        messageLabel = new JLabel(); // Label zur Anzeige von Nachrichten
        loginButton = new JButton("Login");
        loginButton.setFocusable(false);//Rand vom Title weg
        resetButton = new JButton("Reset");
        resetButton.setFocusable(false);

        // Hinzufügen der Komponenten zum Frame mit Positionierung wie in der Bib
        gbc.gridx = 0;
        gbc.gridy = 0;
        this.add(userNameLabel, gbc);

        gbc.gridx = 1;
        this.add(userNameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        this.add(userPasswordLabel, gbc);

        gbc.gridx = 1;
        this.add(userPasswordField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        this.add(loginButton, gbc);

        gbc.gridx = 1;
        this.add(resetButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        this.add(messageLabel, gbc);

        // ActionListener hinzufügen!
        loginButton.addActionListener(this);
        resetButton.addActionListener(this);

    }

    public  JPanel getPanel(){
        return this;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            System.out.println("Eingeloggt");
            messageLabel.setForeground(Color.green);
            messageLabel.setText("Login erfolgreich");
            String username = userNameField.getText();
            String password = String.valueOf(userPasswordField.getPassword());

            // Login-Logik Teil zum überprüfen der Benutzeranmeldeinformationen
            boolean loggedIn = eShop.checkLoginCustomer(username, password);

            if (loggedIn) {
                System.out.println("Eingeloggt");
                messageLabel.setForeground(Color.green);
                messageLabel.setText("Login successful");

                Customer currentCustomer = (Customer) eShop.getLoggedInUser();
                ShoppingCartWindow shoppingCartWindow = new ShoppingCartWindow(guiReference, eShop, currentCustomer.getShoppingCart());
                JPanel shoppingCartWindowPanel = shoppingCartWindow.getPanel();
                guiReference.addPanel(shoppingCartWindowPanel, "ShoppingCartWindow");
                clearFields();
                guiReference.showCustomerWindow();

            } else {
                // Login fehlgeschlagen
                messageLabel.setForeground(Color.red);
                messageLabel.setText("Falscher Benutzername oder Passwort");
            }

        } else if (e.getSource() == resetButton) {
            //leeren der Felder
            userNameField.setText("");
            userPasswordField.setText("");
            messageLabel.setText("");
        }
    }
    private void clearFields() {
        userNameField.setText("");
        userPasswordField.setText("");
        messageLabel.setText("");
    }
}