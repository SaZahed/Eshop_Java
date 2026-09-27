package gui.EmployeeWindowActions;

import gui.GUI;
import gui.ItemTableModel;
import domain.EShop;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class EmployeeWindow extends JFrame implements ActionListener {
    private JPanel employeewindow;
    private JLabel welcomeLabel;
    private JMenuBar menuBarEmployee;
    private JMenu logoutMenu;
    private JMenu registerEmployeeMenu;
    private JMenu addItemMenu;
    private JMenu changeStockMenu;
    private JMenu viewLogMenu;
    private JMenuItem logoutMenuItem;
    private JMenuItem registerEmployeeMenuItem;
    private JMenuItem addItemMenuItem;
    private JMenuItem addBulkItemMenuItem;
    private JMenuItem changeStockMenuItem;
    private JMenuItem decreaseStockMenuItem;
    private JMenuItem viewLogMenuItem;
    private GUI guiReference;
    private EShop eShop;
    private JTable itemsTable;
    private ItemTableModel itemTableModel;

    // Enum zur Definition der möglichen Aktionen für die Menues
    enum ActionEmployee {
        LOGOUT,
        REGISTER_EMPLOYEE,
        ADD_ITEM,
        ADD_BULKITEM,
        CHANGE_STOCK,
        VIEW_LOG
    }

    public EmployeeWindow(GUI guiReference, EShop eShop) {
        employeewindow = new JPanel(new BorderLayout());
        this.guiReference = guiReference;
        this.eShop = eShop;
        // Frame-Einstellungen
        this.setTitle("Employee Window");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setSize(640, 480);

        initializeMenubar();

        welcomeLabel = new JLabel("Moin Mitarbeiter!");
        employeewindow.add(welcomeLabel, BorderLayout.CENTER);

        itemTableModel = new ItemTableModel(eShop.getItemArrayList());
        itemsTable = new JTable(itemTableModel);
        JScrollPane scrollPane = new JScrollPane(itemsTable);
        employeewindow.add(scrollPane, BorderLayout.CENTER);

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

        JPanel sortPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        sortPanel.add(labelSort);
        sortPanel.add(chosenSort);
        employeewindow.add(sortPanel, BorderLayout.NORTH);

        this.add(employeewindow);
    }

    public void initializeMenubar() {
        menuBarEmployee = new JMenuBar();
        this.setJMenuBar(menuBarEmployee);

        // Logout Menu
        logoutMenu = new JMenu("Logout");
        logoutMenuItem = new JMenuItem("Logout");
        logoutMenu.add(logoutMenuItem);
        menuBarEmployee.add(logoutMenu);

        // Register Employee Menu
        registerEmployeeMenu = new JMenu("Mitarbeiter registrieren");
        registerEmployeeMenuItem = new JMenuItem("Mitarbeiter registrieren");
        registerEmployeeMenu.add(registerEmployeeMenuItem);
        menuBarEmployee.add(registerEmployeeMenu);

        // Add Item Menu
        addItemMenu = new JMenu("Artikel hinzufügen");
        addItemMenuItem = new JMenuItem("Einzelartikel hinzufügen");
        addItemMenu.add(addItemMenuItem);
        menuBarEmployee.add(addItemMenu);
        addBulkItemMenuItem = new JMenuItem("Massenartikel hinzufuegen");
        addItemMenu.add(addBulkItemMenuItem);
        menuBarEmployee.add(addItemMenu);

        // Change Stock Menu
        changeStockMenu = new JMenu("Bestand verändern");
        changeStockMenuItem = new JMenuItem("Bestand ändern");
        changeStockMenu.add(changeStockMenuItem);
        menuBarEmployee.add(changeStockMenu);

        // View Log Menu
        viewLogMenu = new JMenu("Log für Artikel anzeigen");
        viewLogMenuItem = new JMenuItem("Log für Artikel anzeigen");
        viewLogMenu.add(viewLogMenuItem);
        menuBarEmployee.add(viewLogMenu);

        // ActionListener hinzufügen
        logoutMenuItem.addActionListener(this);
        registerEmployeeMenuItem.addActionListener(this);
        addItemMenuItem.addActionListener(this);
        addBulkItemMenuItem.addActionListener(this);
        changeStockMenuItem.addActionListener(this);
        viewLogMenuItem.addActionListener(this);

        // ActionCommands setzen, damit wir in actionPerformed() die Aktionen zuordnen können
        logoutMenuItem.setActionCommand(ActionEmployee.LOGOUT.name());
        registerEmployeeMenuItem.setActionCommand(ActionEmployee.REGISTER_EMPLOYEE.name());
        addItemMenuItem.setActionCommand(ActionEmployee.ADD_ITEM.name());
        addBulkItemMenuItem.setActionCommand(ActionEmployee.ADD_BULKITEM.name());
        changeStockMenuItem.setActionCommand(ActionEmployee.CHANGE_STOCK.name());
        viewLogMenuItem.setActionCommand(ActionEmployee.VIEW_LOG.name());
    }

    public JPanel getPanel() {
        return employeewindow;
    }

    public void actionPerformed(ActionEvent e) {
        // Konvertiere das ActionCommand in das entsprechende Enum-Element
        ActionEmployee action = ActionEmployee.valueOf(e.getActionCommand());
        switch (action) {
            case LOGOUT:
                guiReference.showHomePage();
                break;
            case REGISTER_EMPLOYEE:
                guiReference.showRegisterEmployeeWindow();
                break;
            case ADD_ITEM:
                guiReference.showAddItemWindow();
                break;
            case ADD_BULKITEM:
                guiReference.showBulkItemWindow();
                break;
            case CHANGE_STOCK:
                guiReference.showChangeStockWindow();
                break;
            case VIEW_LOG:
              guiReference.showViewLogWindow();
                break;
            default:
                throw new IllegalArgumentException("Unbekannte Aktion: " + action);
        }
    }
}
