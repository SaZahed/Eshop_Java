package domain;

import exceptions.*;
import persistence.FilePersistenceManager;
import persistence.PersistenceManager;
import valueobjects.*;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class EShop implements IEShop {
    public ItemManager itemManager;
    public UserManager userManager;

    private PersistenceManager persistenceManager;
    private final String itemsFile = "e_items.txt";
    private final String customersFile = "e_customers.txt";
    private final String employeesFile = "e_employees.txt";
    private final String logFile = "e_logs.txt";
    private final String bulkItemsFile = "e_bulkItems.txt";
    User currentUser = null;

    // EShop lädt die Daten von verschiedenen Dateien und speichert sie auch zurück in die richtige!
    public EShop(String baseFilename) throws IOException {
        this.itemManager = new ItemManager();
        this.userManager = new UserManager(itemManager);
        this.persistenceManager = new FilePersistenceManager();

        loadData(baseFilename + "_items.txt", baseFilename + "_bulkItems.txt", baseFilename + "_employees.txt", baseFilename + "_customers.txt", baseFilename + "_logs.txt");
    }

    @Override
    public void loadAllData() throws IOException {
        // Aufruf der entsprechenden Methoden im EShop-Objekt auf, um die Daten zu laden
        loadData("e_items.txt", "e_bulkItems.txt", "e_employees.txt", "e_customers.txt", "e_logs.txt");
    }

    //BulkItems werden bei jedem run in txt gespeichert (Dopplung) --> jz net mehr, da einzelne Speicherung
    @Override
    public void loadData(String itemsFile, String bulkItemFile, String employeesFile, String customersFile, String logFile) {
        try {
            itemManager.itemList = new ArrayList<>();
            this.itemManager.setItems(persistenceManager.loadItems(itemsFile));
            this.itemManager.setItems(persistenceManager.loadItems(bulkItemFile));
            this.userManager.setEmployees(persistenceManager.loadEmployees(employeesFile));
            this.userManager.setCustomers(persistenceManager.loadCustomers(customersFile));
            this.itemManager.setLogs(persistenceManager.loadLogs(logFile));
        } catch (IOException e) {
            System.err.println("Fehler beim Laden der Daten: " + e.getMessage());
        }
    }

    @Override
    public void saveItem(Item item, String fileName) {
        if (item instanceof BulkItem) {
            saveBulkItem((BulkItem) item, bulkItemsFile);
            return;
        }

        try {
            persistenceManager.saveItem(item, fileName);
        } catch (IOException e) {
            System.err.println("Fehler beim Speichern des Items: " + e.getMessage());
        }
    }

    @Override
    public void saveBulkItem(BulkItem bulkItem, String fileName) {
        try {
            persistenceManager.saveBulkItem(bulkItem, fileName);
        } catch (IOException e) {
            System.err.println("Fehler beim Speichern des BulkItems: " + e.getMessage());
        }
    }

    @Override
    public void saveCustomer(Customer customer) {//exc. werfen hier aber in CUI fangen
        try {
            persistenceManager.saveCustomer(customer, customersFile);
        } catch (IOException e) {
            System.err.println("Fehler beim Speichern des Kunden: " + e.getMessage());
        }
    }

    @Override
    public void saveEmployee(Employee employee) {
        try {
            persistenceManager.saveEmployee(employee, employeesFile);
        } catch (IOException e) {
            System.err.println("Fehler beim Speichern des Mitarbeiter: " + e.getMessage());
        }
    }

    @Override
    public void saveLog(Log log) {
        try {
            persistenceManager.saveLog(log, logFile);
        } catch (IOException e) {
            System.err.println("Fehler beim Speichern der Ein/Auslagerung: " + e.getMessage());
        }
    }

    /**
     * Ermittelt die nächste freie ID für den angegebenen Typ.
     * Zunächst werden alle vorhandenen Objekte des jeweiligen Typs aus
     * der entsprechenden Liste geholt. Mithilfe von stream() und map()
     * werden daraus die IDs extrahiert und mit collect() in einer
     * neuen Liste (usedIDs) gesammelt.
     *
     * Anschließend wird mit contains() geprüft, ob die Start-ID bereits
     * vergeben ist. Solange dies der Fall ist, wird die ID um 1 erhöht.
     * Sobald eine freie ID gefunden wurde, wird diese zurückgegeben.
     *
     * Bei einem unbekannten Typ wird 0 zurückgegeben.
     * @param userType Typ des Objekts (Customer, Employee, Item, BulkItem)
     * @return nächste freie ID
     */
    @Override
    public int getAvailableID(String userType) {
        int newID;
        List<Integer> usedIDs;

        switch (userType) {
            case "Customer":
                newID = 10000;
                usedIDs = userManager.getCustomerFromArrayList().stream().map(Customer::getUserID).collect(Collectors.toList());
                break;
            case "Employee":
                newID = 20000;
                usedIDs = userManager.getEmployeeFromArrayList().stream().map(Employee::getUserID).collect(Collectors.toList());
                break;
            case "Item":
                newID = 1000;
                usedIDs = itemManager.getItems().stream().map(Item::getItemID).collect(Collectors.toList());
                break;
            case "BulkItem":
                newID = 2000;
                usedIDs = itemManager.getItems().stream().filter(item -> item instanceof BulkItem).map(item -> ((BulkItem) item).getItemID()).collect(Collectors.toList());
                break;
            default:
                return 0;
        }

        while (usedIDs.contains(newID)) {
            newID++;
        }
        return newID;
    }




    @Override
    public boolean checkRegister(String eingabeName) {
        return userManager.checkRegister(eingabeName);
    }

    @Override
    public void addNewItemToStock(String description, double price, int itemID, int stock, int quantity)throws ItemExistsAlreadyException {
        Item newItem = new Item(description, price, itemID, stock, quantity);
        storeItemAndCreateLog(itemID, stock, newItem);
        saveItem(newItem, itemsFile);
    }

    @Override
    public void addNewBulkItemToStock(String description, double price, int itemID, int stock, int quantity, int packSize) throws ItemExistsAlreadyException{
        BulkItem newBulkItem = new BulkItem(description, price, itemID, stock, quantity, packSize);
        storeItemAndCreateLog(itemID, stock, newBulkItem);
        saveBulkItem(newBulkItem, bulkItemsFile);
    }

    @Override
    public void storeItemAndCreateLog(int itemID, int stock, Item newItem) {
        itemManager.addItem(newItem);
        Date dateAddNewItem = Calendar.getInstance().getTime();
        Log logAddItem = new Log(currentUser.getUserID(), currentUser.getUserName(), dateAddNewItem, stock, itemID);
        addLog(logAddItem);
        saveLog(logAddItem);
    }

    @Override
    public void addCustomer(Customer customer) {
        userManager.getCustomerFromArrayList().add(customer);
    }

    @Override
    public void addEmployee(Employee employee) {
        List<Employee> employeeList = userManager.getEmployeeFromArrayList();
        if (!employeeList.contains(employee)) {
            employeeList.add(employee);
        }
    }

    @Override
    public void addUser(User user) {
        List<User> userList = userManager.getUserFromArrayList();
        if (!userList.contains(user)) {
            userList.add(user);
        }
    }


    @Override
    public boolean checkLoginCustomer(String name, String password) {
        if (userManager.checkLoginCustomer(name, password)) {
            currentUser = getUser(name);
            return true;
        }

        return false;
    }

    @Override
    public boolean checkLoginEmployee(String name, String password) {
        if (userManager.checkLoginEmployee(name, password)) {
            currentUser = getUser(name);
            return true;
        }

        return false;
    }

    @Override
    public Customer getCustomer(String eingabeName) {
        List<Customer> customerList = userManager.getCustomerFromArrayList();
        for (Customer customer : customerList) {
            if (customer.getUserName().equals(eingabeName)) {
                return customer;
            }
        }
        return null;
    }

    @Override
    public User getUser(String name) {
        for (Employee em : userManager.employeeList) {
            if (em.getUserName().equals(name)) {
                return em;
            }
        }
        for (Customer cu : userManager.customerList) {
            if (cu.getUserName().equals(name)) {
                return cu;
            }
        }
        return null;
    }

    @Override
    public Employee getEmployee(String eingabeName) {
        List<Employee> employeeList = userManager.getEmployeeFromArrayList();
        for (Employee employee : employeeList) {
            if (employee.getUserName().equals(eingabeName)) {
                return employee;
            }
        }
        return null;
    }

    @Override
    public List<Item> getItemArrayList() {
        return itemManager.getItems();
    }

    @Override
    public void addLog(Log log) {
        List<Log> logList = getLogArrayList();
        logList.add(log);
    }

    @Override
    public List<Log> getLogArrayList() {
        return itemManager.getLogs();
    }


    @Override
    public Item getItemByID(int itemID) {
        List<Item> itemList = getItemArrayList();

        for (Item item : itemList) {
            if (item.getItemID() == itemID) {
                return item;
            }
        }
        return null;
    }

    @Override
    public List<Log> getLogForItem(int itemID) throws ItemDoesNotExistException {
        List<Log> logList = getLogArrayList();
        List<Log> logs = logList.stream()
                .filter(logEntry -> logEntry.getLogItemID() == itemID)
                .collect(Collectors.toList());

        if (logs.isEmpty()) {
            throw new ItemDoesNotExistException(itemID);
        }

        // Sortiere die Ein- und Auslagerungen nach dem Datum aufsteigend
        logs.sort(Comparator.comparing(Log::getDate));

        return logs;
    }


    @Override
    public void registerEmployee(String name, String password) throws InvalidPasswordException, IOException {
        if (password.length() > 10) {
            throw new InvalidPasswordException();
        }

        int generatedUserID = getAvailableID("Employee");

        Employee newEmployee = new Employee(generatedUserID, name, password);
        User newUser = new User(generatedUserID, name, password);
        addUser(newUser);
        addEmployee(newEmployee);
        saveEmployee(newEmployee);
    }

    @Override
    public void checkItemExists(int itemID) throws ItemExistsAlreadyException {
        List<Item> itemList = getItemArrayList();
        for (Item item : itemList) {
            if (item.getItemID() == itemID) {
                throw new ItemExistsAlreadyException(itemID);
            }
        }
    }
    public void checkItemDoesNotExists(int itemID) throws ItemDoesNotExistException {
        List<Item> itemList = getItemArrayList();
        boolean itemExists = false;
        for (Item item : itemList) {
            if (item.getItemID() == itemID) {
                itemExists = true;
                break;
            }
        }
        if (!itemExists){
            throw new ItemDoesNotExistException(itemID);
        }
    }

    //extrahiert wie bei addNewItem (wie Last es gemacht hat) --> funktioniert 15.6
    @Override
    public void increaseStock(int itemID, int quantity)throws ItemDoesNotExistException,IllegalArgumentException  {
        Item item = getItemByID(itemID);
        if (item == null) {
            throw new ItemDoesNotExistException(itemID);
        } else if (quantity<0) {
            throw new IllegalArgumentException("Die Menge muss positiv sein.");

        }
        item.setStock(item.getStock() + quantity);
        changeStockAndCreateLog(itemID, quantity);
        saveItem(item, itemsFile);
    }

    @Override
    public void decreaseStock(int itemID, int quantity)throws ItemDoesNotExistException,IllegalArgumentException  {
        Item item = getItemByID(itemID);
        if (item == null) {
            throw new ItemDoesNotExistException(itemID);
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Die Menge muss positiv sein.");
        }
        if (item.getStock() < quantity) {
            throw new IllegalArgumentException("Nicht genügend Bestand.");
            //kann nicht sehen ob in GUI gefangen wird?
        }
        item.setStock(item.getStock() - quantity);
        changeStockAndCreateLog(itemID, quantity);
        saveItem(item, itemsFile);//Methode die File leert und dann gesamte ItemList  reinschreibt --> unterscheidung
    }

    @Override
    public void changeStockAndCreateLog(int itemID, int quantity) {
        Date dateChangeStock = Calendar.getInstance().getTime();
        Log logChange = new Log(currentUser.getUserID(), currentUser.getUserName(), dateChangeStock, quantity, itemID);
        addLog(logChange);
        saveLog(logChange);
    }

    @Override
    public User getLoggedInUser() {
        return currentUser;
    }
    /**
     * Sortiert die Artikelliste alphabetisch nach der Beschreibung der Artikel.
     * Dazu wird die Artikelliste zunächst abgerufen und anschließend mit
     * Collections.sort() sortiert. Comparator.comparing() legt fest, dass
     * die Methode getDescription() jedes Artikels als Vergleichskriterium
     * verwendet wird.
     */
    @Override
    public void sortByDescription() {
        List<Item> itemArrayList = getItemArrayList();
        Collections.sort(itemArrayList, Comparator.comparing(Item::getDescription));
    }
    /**
     * Sortiert die Artikelliste aufsteigend nach der Artikelnummer.
     * Dazu wird die Artikelliste zunächst abgerufen und anschließend mit
     * Collections.sort() sortiert. Comparator.comparing() legt fest, dass
     * die Methode getItemID() jedes Artikels als Vergleichskriterium
     * verwendet wird.
     */
    @Override
    public void sortById() {
        List<Item> itemArrayList = getItemArrayList();
        Collections.sort(itemArrayList, Comparator.comparing(Item::getItemID));

    }
    /**
     * Fügt einem Kunden einen ausgewählten Artikel in der gewünschten Menge
     * zum Warenkorb hinzu.
     *
     * Zunächst wird der Artikel anhand seiner ID gesucht und überprüft,
     * ob er existiert und die angegebene Menge gültig ist.
     *
     * Handelt es sich um ein BulkItem, wird zusätzlich geprüft, ob die
     * gewünschte Menge ein Vielfaches der Packungsgröße ist.
     *
     * Anschließend wird der Warenkorb des Kunden abgerufen und geprüft,
     * ob genügend Artikel auf Lager sind. Ist ausreichend Bestand vorhanden,
     * wird der Artikel mit der gewünschten Menge zum Warenkorb hinzugefügt
     * und der Lagerbestand entsprechend reduziert.
     *
     * Zum Schluss wird eine Erfolgsmeldung zurückgegeben.
     *
     * @param currentCustomer Kunde, dessen Warenkorb befüllt werden soll
     * @param itemId ID des gewünschten Artikels
     * @param quantity gewünschte Anzahl des Artikels
     * @return Erfolgsmeldung über das Hinzufügen des Artikels
     * @throws InsufficientStockException wenn nicht genügend Artikel auf Lager sind
     * @throws ItemDoesNotExistException wenn der Artikel nicht gefunden wird
     */
    @Override
    public String addItemToCart(Customer currentCustomer, int itemId, int quantity) throws InsufficientStockException, ItemDoesNotExistException{
        Item selectedItem = getItemByID(itemId);

        if (selectedItem == null) {
            throw new ItemDoesNotExistException(itemId);
        }else if (quantity<=0) {
        throw new IllegalArgumentException("Die Menge muss positiv sein.");
         }

        if (selectedItem instanceof BulkItem) {
            BulkItem bulkItem = (BulkItem) selectedItem; //casting, um Zugriff auf getPackSize() zu haben
            if (quantity % bulkItem.getPackSize() != 0) {
                throw new IllegalArgumentException("Die ausgewählte Menge von " + selectedItem.getDescription() + " muss ein Vielfaches der Packungsgröße sein.");
            }
        }

        ShoppingCart cart = currentCustomer.getShoppingCart();
        if (selectedItem.getStock() >= quantity) {
            cart.addItem(selectedItem, quantity);
            selectedItem.setQuantity(selectedItem.getQuantity() - quantity); // Adjust the stock correctly
            return quantity + "x " + selectedItem.getDescription() + " wurde zum Warenkorb von " + currentCustomer.getUserName() + "hinzugefügt.";
        } else {
            throw new InsufficientStockException("Nicht genügend Bestand für " + selectedItem.getDescription() + ".");
        }
    }


    @Override
    public String removeItemFromShoppingCart(Customer currentCustomer, int itemId, int quantity)throws ItemDoesNotExistException {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Die Menge muss positiv sein.");
        }
        Item selectedItem = getItemByID(itemId);
        if (selectedItem != null) {
            if (selectedItem instanceof BulkItem) {
                BulkItem bulkItem = (BulkItem) selectedItem;
                if (quantity % bulkItem.getPackSize() != 0) { //nur wenn die ausgewählte menge durch die Packsize teilbar ist erfolg
                    System.out.println("Die ausgewaehlte Menge von" + selectedItem.getDescription() + "muss ein Vielfaches der Packungsgröße sein.");
                }
                quantity *= bulkItem.getPackSize();
            }
            ShoppingCart cart = currentCustomer.getShoppingCart();
            cart.removeItem(selectedItem, quantity);
            //item.setStock(item.getStock() + quantity);
            selectedItem.setQuantity(selectedItem.getQuantity() - quantity);
            return "Der Artikel " + itemId + " wurde " + quantity + " mal aus dem Warenkorb von " + currentCustomer.getUserName() + " entfernt.";

        } else {
            return "Der Artikel " + itemId + " ist nicht im Warenkorb von " + currentCustomer.getUserName() + " vorhanden.";
        }
    }

    public void clearCart(Customer currentCustomer) throws ShoppingCartIsEmpty {
        ShoppingCart cart = currentCustomer.getShoppingCart();
        if (cart.getShoppingCartItems().isEmpty()) {
            throw new ShoppingCartIsEmpty();
        }

        List<Item> itemList = getItemArrayList();

        for (Item item : itemList) {
            int itemQuantity = cart.deleteItem(item);
            item.addQuantity(itemQuantity);
        }
    }


    @Override
    public Bill checkoutShoppingCart(Customer currentCustomer) throws ShoppingCartIsEmpty {
        Bill bill;
        ShoppingCart cart = currentCustomer.getShoppingCart();

        Map<Item, Integer> items = cart.getShoppingCartItems();

        if (items.isEmpty()) {
            throw new ShoppingCartIsEmpty();
        }

        try {

            bill = new Bill(currentCustomer, new Date());
            String paidItems = currentCustomer.getShoppingCart().getShoppingCartItems().toString();
            bill.setPaidItems(paidItems);
            bill.setTotalPrice((float) currentCustomer.getShoppingCart().getPrice());
            currentCustomer.getShoppingCart().getShoppingCartItems().forEach((item, quantity) ->

            {
                try {
                    decreaseStock(item.getItemID(), quantity);
                } catch (ItemDoesNotExistException ex) {
                    System.err.println(ex.getMessage());
                } catch (IllegalArgumentException exBestand){//Frage weil gelb
                    System.err.println(exBestand.getMessage());
                }
            });

            Date dateCheckout = Calendar.getInstance().getTime();

            for (Map.Entry<Item, Integer> entry : cart.getShoppingCartItems().entrySet()) {
                Item item = entry.getKey();
                int quantity = entry.getValue();
                Log logCheckout = new Log(currentUser.getUserID(), currentUser.getUserName(), dateCheckout, quantity, item.getItemID());
                addLog(logCheckout);
                saveLog(logCheckout);
                clearCart(currentCustomer);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return bill;
    }
}