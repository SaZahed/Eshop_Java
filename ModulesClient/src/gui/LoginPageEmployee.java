package gui;

import domain.EShop;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginPageEmployee extends JPanel implements ActionListener {
    private JButton loginButton;
    private JButton resetButton;
    private JTextField userNameField;//Textfield, damit die Daten verarbeitet werden können
    private JPasswordField userPasswordField;
    private JLabel messageLabel;
    private EShop eShop;
    private GUI guiReference;

    //todo: final Eshop uebergeben und nicht GUI

    public LoginPageEmployee(EShop eshop, GUI guiReference) {
        this.eShop = eshop;
        this.guiReference=guiReference;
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
        JLabel userNameLabel = new JLabel("Name:");
        JLabel userPasswordLabel = new JLabel("Passwort:");
        messageLabel = new JLabel();
        loginButton = new JButton("Login");
        loginButton.setFocusable(false);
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

        // ActionListener hinzufügen
        loginButton.addActionListener(this);
        resetButton.addActionListener(this);

    }

    public JPanel getPanel() {
        return this;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            System.out.println("Eingeloggt als Mitarbeiter");
            messageLabel.setForeground(Color.green);
            messageLabel.setText("Login erfolgreich");
            String username = userNameField.getText();
            String password = String.valueOf(userPasswordField.getPassword());

            boolean loggedIn = eShop.checkLoginEmployee(username, password);

            if (loggedIn) {
                System.out.println("Eingeloggt");
                messageLabel.setForeground(Color.green);
                messageLabel.setText("Login erfolgreich");
                clearFields();
                guiReference.showEmployeeWindow();
            } else {
                messageLabel.setForeground(Color.red);
                messageLabel.setText("Falscher Benutzername oder Passwort");
            }

        } else if (e.getSource() == resetButton) {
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
