package gui.CustomerWindowActions;

import exceptions.InsufficientStockException;
import exceptions.ItemDoesNotExistException;
import exceptions.ShoppingCartIsEmpty;
import gui.GUI;
import domain.EShop;
import valueobjects.Bill;
import valueobjects.Customer;
import valueobjects.Item;
import valueobjects.ShoppingCart;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ShoppingCartWindow extends JFrame implements ActionListener {

    private ShoppingCartTableModel cartTableModel;
    private JPanel shoppingCartWindow;
    private JButton checkoutButton;
    private JButton removeButton;
    private JButton clearCartButton;
    private JButton addButton;
    private JTable cartTable;
    private JTextField itemIdField;
    private JTextField quantityField;
    private ShoppingCart cart;
    private EShop eShop;
    private GUI guiReference;

    public ShoppingCartWindow(GUI guiReference, EShop eShop, ShoppingCart cart) {
        this.guiReference = guiReference;
        this.eShop = eShop;
        this.cart = cart;

        this.setTitle("Shopping Cart");
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setResizable(false);
        this.setSize(640, 480);

        cartTableModel = new ShoppingCartTableModel(cart);
        cartTable = new JTable(cartTableModel);

        shoppingCartWindow = new JPanel(new BorderLayout());

        JScrollPane scrollPane = new JScrollPane(cartTable);
        shoppingCartWindow.add(scrollPane, BorderLayout.CENTER);

        // Add item input panel (using layoutAddorRemoveItem() method)
        JPanel inputPanel = layoutAddorRemoveItem();
        shoppingCartWindow.add(inputPanel, BorderLayout.WEST);

        clearCartButton = new JButton("Warenkorb leeren");
        checkoutButton = new JButton("Checkout");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(clearCartButton);
        buttonPanel.add(checkoutButton);

        shoppingCartWindow.add(buttonPanel, BorderLayout.SOUTH);

        this.add(shoppingCartWindow);

        clearCartButton.addActionListener(this);
        checkoutButton.addActionListener(this);

        // Adding ActionListener for addButton and removeButton
        addButton.addActionListener(this);
        removeButton.addActionListener(this);

        this.pack();
    }

    private JPanel layoutAddorRemoveItem() {
        JPanel westPanel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        Dimension fieldSize = new Dimension(140, 30);

        c.anchor = GridBagConstraints.NORTH;

        JLabel labelID = new JLabel("Artikel ID:");
        c.gridx = 0;
        c.gridy = 0;
        westPanel.add(labelID, c);

        itemIdField = new JTextField();
        itemIdField.setPreferredSize(fieldSize);
        c.gridx = 0;
        c.gridy = 1;
        westPanel.add(itemIdField, c);

        JLabel labelQuantity = new JLabel("Menge:");
        c.gridx = 0;
        c.gridy = 2;
        westPanel.add(labelQuantity, c);

        quantityField = new JTextField();
        quantityField.setPreferredSize(fieldSize);
        c.gridx = 0;
        c.gridy = 3;
        westPanel.add(quantityField, c);

        addButton = new JButton("Hinzufügen");
        addButton.setPreferredSize(fieldSize);
        c.gridx = 0;
        c.gridy = 4;
        westPanel.add(addButton, c);

        removeButton = new JButton("Entfernen");
        removeButton.setPreferredSize(fieldSize);
        c.gridx = 0;
        c.gridy = 5;
        westPanel.add(removeButton, c);

        return westPanel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Customer currentCustomer = (Customer) eShop.getLoggedInUser();
        ShoppingCart cart = currentCustomer.getShoppingCart();

        if (e.getSource() == checkoutButton) {
            if (cart.getShoppingCartItems().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Warenkorb ist leer!");
                return;
            }
            try {
                Bill bill = eShop.checkoutShoppingCart(currentCustomer); // Return the bill
                cartTableModel.updateCart(cart);
                cartTableModel.fireTableDataChanged();
                JOptionPane.showMessageDialog(this, "Checkout erfolgreich!\n" + bill.toString());
            } catch (ShoppingCartIsEmpty ex) {
                JOptionPane.showMessageDialog(this, "Warenkorb ist leer!");
            }
            clearFields();

        } else if (e.getSource() == removeButton) {
            try {
                int itemId = Integer.parseInt(itemIdField.getText());
                int quantity = Integer.parseInt(quantityField.getText());
                Item item = eShop.getItemByID(itemId);

                if (item != null) {
                    eShop.removeItemFromShoppingCart(currentCustomer, itemId, quantity);
                    cartTableModel.updateCart(cart);
                    cartTableModel.fireTableDataChanged();
                    JOptionPane.showMessageDialog(this, "Artikel aus dem Warenkorb entfernt!");
                } else {
                    JOptionPane.showMessageDialog(this, "Artikel nicht gefunden!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ungültige Artikel-ID oder Menge.");
            } catch (ItemDoesNotExistException ex) {
                JOptionPane.showMessageDialog(this, "Artikel nicht gefunden!");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, "Fehler: " + ex.getMessage(), "Fehler", JOptionPane.ERROR_MESSAGE);
            }
            clearFields();

        } else if (e.getSource() == addButton) {
            try {
                int itemId = Integer.parseInt(itemIdField.getText());
                int quantity = Integer.parseInt(quantityField.getText());

                if (currentCustomer instanceof Customer) {
                    eShop.addItemToCart(currentCustomer, itemId, quantity);
                    cartTableModel.updateCart(cart);
                    cartTableModel.fireTableDataChanged();
                    JOptionPane.showMessageDialog(this, "Artikel zum Warenkorb hinzugefügt!");
                } else {
                    System.err.println("Nur Kunden können Artikel zum Warenkorb hinzufügen.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ungültige Eingabe! Bitte geben Sie eine gültige Zahl ein.");
            } catch (IllegalStateException ex) {
                JOptionPane.showMessageDialog(this, "Fehler: " + ex.getMessage());
            } catch (InsufficientStockException ex) {
                JOptionPane.showMessageDialog(this, "Nicht genug Lagerbestand für diesen Artikel!");
            } catch (ItemDoesNotExistException ex) {
                JOptionPane.showMessageDialog(this, "Artikel nicht gefunden!");
            }
            clearFields();

        } else if (e.getSource() == clearCartButton) {
            try {
                eShop.clearCart(currentCustomer);
            } catch (ShoppingCartIsEmpty ex) {
                throw new RuntimeException(ex);
            }
            cartTableModel.updateCart(cart);
            JOptionPane.showMessageDialog(this, "Warenkorb geleert!");
        }
    }

    public JPanel getPanel() {
        return shoppingCartWindow;
    }

    private void clearFields() {
        itemIdField.setText("");
        quantityField.setText("");
    }
}
