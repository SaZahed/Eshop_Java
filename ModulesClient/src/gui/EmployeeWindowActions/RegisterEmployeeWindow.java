package gui.EmployeeWindowActions;

import gui.GUI;
import domain.EShop;
import exceptions.InvalidPasswordException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class RegisterEmployeeWindow extends JFrame implements ActionListener {

    private JPanel registerEmployeeWindow;

    private JTextField nameField;
    private JPasswordField passwordField;

    private JButton registerButtonEmployee;
    private JButton backButton;
    private EShop eShop;
    private GUI guiReference;


    public RegisterEmployeeWindow(EShop eShop, GUI guiReference) {
        this.eShop = eShop;
        this.guiReference = guiReference;
        registerEmployeeWindow = new JPanel();

        this.setTitle("Registrieren");
        this.setSize(300, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new GridLayout(3, 2)); // erhöht, damit Zurueck Button gezeigt wird

        nameField = new JTextField();
        passwordField = new JPasswordField();

        registerButtonEmployee = new JButton("Registrieren");
        backButton = new JButton("Zurück");
        registerEmployeeWindow.setLayout(new GridLayout(3, 2));

        registerEmployeeWindow.add(new JLabel("Name:"));
        registerEmployeeWindow.add(nameField);
        registerEmployeeWindow.add(new JLabel("Passwort:"));
        registerEmployeeWindow.add(passwordField);
        registerEmployeeWindow.add(registerButtonEmployee);
        registerEmployeeWindow.add(backButton);

        registerButtonEmployee.addActionListener(this);
        backButton.addActionListener(this);

        this.add(registerEmployeeWindow);

    }

    public JPanel getPanel() {
        return registerEmployeeWindow;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
            String name = nameField.getText();
            String password = new String(passwordField.getPassword());
        try {
            eShop.registerEmployee(name,password);
            clearFields();
        } catch (InvalidPasswordException ex) {
            JOptionPane.showMessageDialog(this,ex.getMessage());
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
        guiReference.showEmployeeWindow();
    }
    private void clearFields() {
        nameField.setText("");
        passwordField.setText("");
    }

}
