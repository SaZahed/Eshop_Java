package gui.CustomerWindowActions;

import gui.GUI;
import gui.ItemTableModel;
import domain.EShop;
import valueobjects.Customer;
import valueobjects.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CustomerWindow extends JFrame implements ActionListener {

    private JPanel customerWindow;
    private JMenuBar menuBarCustomer;
    private JMenu logoutMenu;
    private JMenu shoppingCartMenu;
    private JMenuItem logout;
    private JMenu itemMenu;
    private JMenuItem itemsItem;
    private JMenuItem shoppingCart;
    private ItemTableModel itemTableModel;
    private JTable itemsTable;
    private GUI guiReference;
    private EShop eShop;

    enum ActionCustomer {
        LOGOUT,
        ITEMS,
        SHOPPINGCART,
    }

    public CustomerWindow(GUI guiReference, EShop eShop) {
        this.guiReference = guiReference;
        this.eShop = eShop;

        this.setTitle("Customer Window");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setSize(640, 480);

        initializeMenuBar();
        customerWindow = new JPanel(new BorderLayout());

        itemTableModel = new ItemTableModel(eShop.getItemArrayList());
        itemsTable = new JTable(itemTableModel);
        JScrollPane scrollPane = new JScrollPane(itemsTable);
        customerWindow.add(scrollPane, BorderLayout.CENTER);

        String[] sortOptions = {"Alphabetisch", "Nach ID"};
        JComboBox<String> chosenSort = new JComboBox<>(sortOptions);
        JLabel labelSort = new JLabel("Sortieren nach: ");
        chosenSort.addActionListener(event -> {
            JComboBox<String> comboBox = (JComboBox<String>) event.getSource();
            String selectedOption = (String) comboBox.getSelectedItem();

            if (selectedOption.equals("Alphabetisch")) {
                eShop.sortByDescription();
            } else if (selectedOption.equals("Nach ID")) {
                eShop.sortByID();
            }
            itemTableModel.setItemList(eShop.getItemArrayList());
        });

        JPanel northPanel = new JPanel();
        northPanel.add(labelSort);
        northPanel.add(chosenSort);

        customerWindow.add(northPanel, BorderLayout.NORTH);
        customerWindow.add(scrollPane, BorderLayout.CENTER);

        this.add(customerWindow);
        this.pack();
    }

    private void initializeMenuBar() {
        menuBarCustomer = new JMenuBar();
        this.setJMenuBar(menuBarCustomer);

        logoutMenu = new JMenu("Logout");
        logout = new JMenuItem("Logout");
        logoutMenu.add(logout);
        menuBarCustomer.add(logoutMenu);

        itemMenu = new JMenu("Artikel");
        itemsItem = new JMenuItem("Artikel");
        itemMenu.add(itemsItem);
        menuBarCustomer.add(itemMenu);

        shoppingCartMenu = new JMenu("Warenkorb");
        shoppingCart = new JMenuItem("Warenkorb");
        shoppingCartMenu.add(shoppingCart);
        menuBarCustomer.add(shoppingCartMenu);

        itemsItem.addActionListener(this);
        logout.addActionListener(this);
        shoppingCart.addActionListener(this);

        logout.setActionCommand(ActionCustomer.LOGOUT.name());
        shoppingCart.setActionCommand(ActionCustomer.SHOPPINGCART.name());
        itemsItem.setActionCommand(ActionCustomer.ITEMS.name());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ActionCustomer action = ActionCustomer.valueOf(e.getActionCommand());
        switch (action) {
            case LOGOUT:
                guiReference.showHomePage();
                break;
            case ITEMS:
                guiReference.showCustomerWindow();
                break;
            case SHOPPINGCART:
                guiReference.showShoppingCartWindow();
                break;
            default:
                throw new IllegalArgumentException("Unbekannte Aktion: " + action);
        }
    }

    public JPanel getPanel() {
        return customerWindow;
    }
}
