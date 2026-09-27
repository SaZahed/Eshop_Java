package gui.EmployeeWindowActions;

import exceptions.ItemDoesNotExistException;
import gui.GUI;
import domain.EShop;
import exceptions.ItemExistsAlreadyException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddBulkItemWindow extends JFrame implements ActionListener {

    private JPanel addBulkItemWindow;
    private JTextField itemPriceField;
    private JTextField itemDescriptionField;
    private JTextField itemStockField;
    private JTextField itemPackSizeField;
    private JButton addItemButton;
    private GUI guiReference;
    private EShop eShop;

    public AddBulkItemWindow(GUI gui, EShop eShop) {
        this.guiReference = gui;
        this.eShop = eShop;
        addBulkItemWindow = new JPanel();
        this.setTitle("Artikel hinzufügen");
        this.setSize(300, 200);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Set the GridLayout with 5 rows and 2 columns
        addBulkItemWindow.setLayout(new GridLayout(5, 2, 10, 10));


        itemDescriptionField = new JTextField();
        itemPriceField = new JTextField();
        itemStockField = new JTextField();
        itemPackSizeField = new JTextField();
        addItemButton = new JButton("Hinzufügen");


        addBulkItemWindow.add(new JLabel("Beschreibung:"));
        addBulkItemWindow.add(itemDescriptionField);
        addBulkItemWindow.add(new JLabel("Preis:"));
        addBulkItemWindow.add(itemPriceField);
        addBulkItemWindow.add(new JLabel("Bestand:"));
        addBulkItemWindow.add(itemStockField);
        addBulkItemWindow.add(itemPackSizeField);
        addBulkItemWindow.add(new JLabel("Packungsgroesse"));


        addBulkItemWindow.add(new JLabel());
        addBulkItemWindow.add(addItemButton);


        this.add(addBulkItemWindow);


        addItemButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String description = itemDescriptionField.getText();
                double price = Double.parseDouble(itemPriceField.getText());
                int id = eShop.getAvailableID("BulkItem");
                int stock = Integer.parseInt(itemStockField.getText());
                int quantity = 0;
                int packSize = Integer.parseInt(itemPackSizeField.getText());
                try {
                    eShop.checkItemExists(id);//18.6 eingefügt, weil sonst kann die exception nie gefangen werden
                    eShop.addNewBulkItemToStock(description, price, id, stock, quantity,packSize);
                    clearFields();
                    guiReference.showHomePage();
                    guiReference.showEmployeeWindow();
                } catch (ItemExistsAlreadyException ex) {
                    JOptionPane.showMessageDialog(AddBulkItemWindow.this,ex.getMessage());
                }
            }
        });
    }

    public JPanel getPanel() {
        return addBulkItemWindow;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    }

    private void clearFields(){
        itemDescriptionField.setText("");
        itemPriceField.setText("");
        itemStockField.setText("");
        itemPackSizeField.setText("");
    }
}
