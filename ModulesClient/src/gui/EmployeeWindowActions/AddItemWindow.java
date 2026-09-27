package gui.EmployeeWindowActions;

import gui.GUI;
import domain.EShop;
import exceptions.ItemExistsAlreadyException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddItemWindow extends JFrame implements ActionListener {

    private JPanel addItemWindow;
    private JTextField itemPriceField;
    private JTextField itemDescriptionField;
    private JTextField itemStockField;
    private JButton addItemButton;
    private GUI guiReference;
    private EShop eShop;

    public AddItemWindow(GUI gui, EShop eShop) {
        this.guiReference = gui;
        this.eShop = eShop;
        addItemWindow = new JPanel();
        this.setTitle("Artikel hinzufügen");
        this.setSize(300, 200);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // GridLayout mit 5 Reihen + 2 Zeilen
        addItemWindow.setLayout(new GridLayout(4, 2, 10, 10));


        itemDescriptionField = new JTextField();
        itemPriceField = new JTextField();
        itemStockField = new JTextField();
        addItemButton = new JButton("Hinzufügen");


        addItemWindow.add(new JLabel("Beschreibung:"));
        addItemWindow.add(itemDescriptionField);
        addItemWindow.add(new JLabel("Preis:"));
        addItemWindow.add(itemPriceField);
        addItemWindow.add(new JLabel("Bestand:"));
        addItemWindow.add(itemStockField);


        addItemWindow.add(new JLabel());
        addItemWindow.add(addItemButton);


        this.add(addItemWindow);


        addItemButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String description = itemDescriptionField.getText();
                    double price = Double.parseDouble(itemPriceField.getText());
                    int id = eShop.getAvailableID("Item");
                    int stock = Integer.parseInt(itemStockField.getText());
                    int quantity = 0;
                    eShop.checkItemExists(id);//18.6 eingefügt, weil sonst kann die exception nie gefangen werden
                    eShop.addNewItemToStock(description, price, id, stock, quantity);
                    clearFields();
                    guiReference.showHomePage();
                    guiReference.showEmployeeWindow();
                } catch (ItemExistsAlreadyException ex) {
                    JOptionPane.showMessageDialog(AddItemWindow.this,ex.getMessage());
                }
            }
        });
    }

    public JPanel getPanel() {
        return addItemWindow;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    }
    private void clearFields(){
        itemDescriptionField.setText("");
        itemPriceField.setText("");
        itemStockField.setText("");
    }
}
