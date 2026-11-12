package gui;

import gui.CustomerWindowActions.CustomerWindow;
import gui.CustomerWindowActions.ShoppingCartWindow;

import domain.EShop;
import gui.EmployeeWindowActions.*;
import valueobjects.Item;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;

public class GUI extends JFrame {
    private final EShop e = new EShop("e");
    private JTable items;
    private ItemTableModel itemModel;
    private JPanel mainPanel;
    private CardLayout cardLayout;
    private EmployeeWindow employeeWindow;
    private CustomerWindow customerWindow;
    private RegisterPage registerPage;
    private LoginPageCustomer loginPageCustomer;
    private LoginPageEmployee loginPageEmployee;
    private AddItemWindow addItemWindow;
    private AddBulkItemWindow addBulkItemWindow;
    private ChangeStockWindow changeStockWindow;
    private RegisterEmployeeWindow registerEmployeeWindow;
    private ViewLogWindow viewLogWindow;

    public GUI() throws IOException {
        super("EShop");

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);


        //todo: Konstante Strings

        // Verschiedene Seiten und Fenster hinzufügen
        loginPageCustomer = new LoginPageCustomer(e,this);
        JPanel loginCustomerPanel = loginPageCustomer.getPanel();
        mainPanel.add(loginCustomerPanel,"LoginCustomer");

        loginPageEmployee = new LoginPageEmployee(e,this);
        JPanel loginEmployeePanel = loginPageEmployee.getPanel();
        mainPanel.add(loginEmployeePanel,"LoginEmployee");

        employeeWindow = new EmployeeWindow(this,e);
        JPanel employeeWindowPanel = employeeWindow.getPanel();
        mainPanel.add(employeeWindowPanel,"EmployeeWindow");

        addItemWindow = new AddItemWindow(this,e);
        JPanel addItemWindowPanel = addItemWindow.getPanel();
        mainPanel.add(addItemWindowPanel, "AddItem");

        addBulkItemWindow = new AddBulkItemWindow(this,e);
        JPanel addBulItemWindowPanel = addBulkItemWindow.getPanel();
        mainPanel.add(addBulItemWindowPanel,"AddBulkItem");

        changeStockWindow = new ChangeStockWindow(e,this);
        JPanel changeStockWindowPanel = changeStockWindow.getPanel();
        mainPanel.add(changeStockWindowPanel, "ChangeStock");

        registerEmployeeWindow = new RegisterEmployeeWindow(e,this);
        JPanel registerEmployeeWindowPanel = registerEmployeeWindow.getPanel();
        mainPanel.add(registerEmployeeWindowPanel,"RegisterEmployee" );

        viewLogWindow = new ViewLogWindow(e,this);
        JPanel viewLogWindowPanel = viewLogWindow.getPanel();
        mainPanel.add(viewLogWindowPanel,"ViewLog");

        customerWindow = new CustomerWindow(this,e);
        JPanel customerWindowPanel = customerWindow.getPanel();
        mainPanel.add(customerWindowPanel,"CustomerWindow");

        registerPage = new RegisterPage(e,this);
        JPanel registerPanel = registerPage.getPanel();
        mainPanel.add(registerPanel, "Register");

        JPanel homePanel = new JPanel(new BorderLayout());
        itemTable(homePanel);
        mainPanel.add(homePanel, "Home");

        initializeMenuBar();

        addWindowListener(new WindowCloser());
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(640, 480);
        setLocationRelativeTo(null);
        add(mainPanel);
        cardLayout.show(mainPanel, "Home");
        setVisible(true);
    }

    public void addPanel(JPanel panel, String name) {
        mainPanel.add(panel, name);
    }

    //todo: logTable im ViewLogWindow ??
    private void itemTable(JPanel panel) {
        itemModel = new ItemTableModel(e.getItemArrayList());
        items = new JTable(itemModel);

        JScrollPane scrollPane = new JScrollPane(items);
        panel.add(scrollPane, BorderLayout.CENTER);

        String[] sortOptions = {"Nach ID", "Alphabetisch"};
        JComboBox<String> chosenSort = new JComboBox<>(sortOptions);
        JLabel labelSort = new JLabel("Sortieren nach: ");
        chosenSort.addActionListener(event -> {
            JComboBox<String> comboBox = (JComboBox<String>) event.getSource();
            String selectedOption = (String) comboBox.getSelectedItem();

            if (selectedOption.equals("Alphabetisch")) {
                Collections.sort(this.e.getItemArrayList(), Comparator.comparing(Item::getDescription));
            } else if (selectedOption.equals("Nach ID")) {
                Collections.sort(this.e.getItemArrayList(), Comparator.comparing(Item::getItemID));
            }
            itemModel.setItemList(this.e.getItemArrayList());
        });

        JPanel sortPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        sortPanel.add(labelSort);
        sortPanel.add(chosenSort);

        panel.add(sortPanel, BorderLayout.NORTH);

    }

    private void initializeMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu loginMenu = new JMenu("Login");
        JMenuItem loginAsEmployee = new JMenuItem("Einloggen als Mitarbeiter");
        JMenuItem loginAsCustomer = new JMenuItem("Einloggen als Kunde");

        loginAsEmployee.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showLoginPageEmployee();
            }
        });

        loginAsCustomer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            showLoginPageCustomer();
            }
        });

        loginMenu.add(loginAsEmployee);
        loginMenu.add(loginAsCustomer);
        menuBar.add(loginMenu);


        JMenuItem registrierenMenu = new JMenu("Registrieren");
        JMenuItem registerMenuItem = new JMenuItem("Kunde registrieren");

        registerMenuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showRegisterPage();
            }
        });
        registrierenMenu.add(registerMenuItem);
        menuBar.add(registrierenMenu);


        JMenu aboutMenu = new JMenu("About");


        JMenuItem aboutMenuItem = new JMenuItem("Über"); // Hinzugefügt
        aboutMenuItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Dieser Shop wurde programmiert von: Nisreen, Sarah und Kim");
            }
        });
        aboutMenu.add(aboutMenuItem);
        menuBar.add(aboutMenu);

        setJMenuBar(menuBar);
    }

    private void showRegisterPage() {
        cardLayout.show(mainPanel, "Register");
    }

    public void showHomePage() {
        initializeMenuBar();
        cardLayout.show(mainPanel, "Home");
    }

    public void showLoginPageCustomer(){
        cardLayout.show(mainPanel, "LoginCustomer");
    }

    public void showCustomerWindow(){
        setJMenuBar(customerWindow.getJMenuBar());
        cardLayout.show(mainPanel,"CustomerWindow");
        revalidate();
        repaint();
    }

//    public void showViewCartWindow(){
//        cardLayout.show(mainPanel,"ViewCart");
//    }
//
    public void showShoppingCartWindow(){
        cardLayout.show(mainPanel,"ShoppingCartWindow");

    }
//
//    public void showRemoveItemFromCartWindow(){
//        cardLayout.show(mainPanel,"RemoveItemFromCart");
//    }
//
//    public void showClearCartWindow(){
//        cardLayout.show(mainPanel,"ClearCart");
//    }
//
//    public void showCheckoutWindow(){
//        cardLayout.show(mainPanel,"Checkout");
//    }

    public void showEmployeeWindow(){
        setJMenuBar(employeeWindow.getJMenuBar());
        cardLayout.show(mainPanel,"EmployeeWindow");

    }

    public void showAddItemWindow(){
        cardLayout.show(mainPanel,"AddItem");
    }

    public  void showBulkItemWindow(){
        cardLayout.show(mainPanel,"AddBulkItem");
    }

    public void showChangeStockWindow(){
        cardLayout.show(mainPanel,"ChangeStock");
    }

    public void showRegisterEmployeeWindow(){
        cardLayout.show(mainPanel,"RegisterEmployee");
    }

    public void showViewLogWindow(){
        cardLayout.show(mainPanel,"ViewLog");
    }

    public void showLoginPageEmployee(){
        cardLayout.show(mainPanel, "LoginEmployee");
    }

    public static void main(String[] args) throws IOException {
        GUI gui = new GUI();
    }
}