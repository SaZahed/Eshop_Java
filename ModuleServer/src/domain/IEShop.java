package domain;

import exceptions.*;
import valueobjects.*;

import java.io.IOException;
import java.util.List;

public interface IEShop {
    void loadAllData() throws IOException;

    //BulkItems werden bei jedem run in txt gespeichert (Dopplung) --> jz net mehr, da einzelne Speicherung
    void loadData(String itemsFile, String bulkItemFile, String employeesFile, String customersFile, String logFile) throws IOException;

    void saveItem(Item item, String fileName);

    void saveBulkItem(BulkItem bulkItem, String fileName);

    void saveCustomer(Customer customer);

    void saveEmployee(Employee employee);

    void saveLog(Log log);

    int getAvailableID(String userType);

    boolean checkRegister(String eingabeName);

    void addNewItemToStock(String description, double price, int itemID, int stock, int quantity) throws ItemExistsAlreadyException;

    void addNewBulkItemToStock(String description, double price, int itemID, int stock, int quantity, int packSize)throws ItemExistsAlreadyException;

    void storeItemAndCreateLog(int itemID, int stock, Item newItem);

    void addCustomer(Customer customer);

    void addEmployee(Employee employee);

    void addUser(User user);

    boolean checkLoginCustomer(String eingabeName, String eingabePassword);

    boolean checkLoginEmployee(String eingabeName, String eingabePassword);

    Customer getCustomer(String eingabeName);

    User getUser(String eingabeName);

    Employee getEmployee(String eingabeName);

    List<Item> getItemArrayList();

    void addLog(Log log);

    List<Log> getLogArrayList();

    Item getItemByID(int itemID);

    List<Log> getLogForItem(int itemID) throws ItemDoesNotExistException;

    void registerEmployee(String name, String password) throws InvalidPasswordException, IOException;

    void checkItemExists(int itemID) throws ItemExistsAlreadyException;

    //extrahiert wie bei addNewItem (wie Last es gemacht hat) --> funktioniert 15.6
    void increaseStock(int itemID, int quantity)throws ItemDoesNotExistException,IllegalArgumentException ;

    void decreaseStock(int itemID, int quantity)throws ItemDoesNotExistException,IllegalArgumentException ;

    void changeStockAndCreateLog(int itemID, int quantity);

    User getLoggedInUser();

    void sortByDescription();

    void sortById();

    String addItemToCart(Customer currentCustomer, int itemId, int inputQuantity)throws InsufficientStockException,ItemDoesNotExistException;

    String removeItemFromShoppingCart(Customer currentCustomer, int itemId, int inputQuantity)throws ItemDoesNotExistException;

    void clearCart(Customer currentCustomer) throws ShoppingCartIsEmpty;

    Bill checkoutShoppingCart(Customer currentCustomer) throws ShoppingCartIsEmpty;
}
