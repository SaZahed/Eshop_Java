package net;

import domain.IEShop;
import exceptions.InvalidPasswordException;
import exceptions.ItemExistsAlreadyException;
import exceptions.ShoppingCartIsEmpty;
import valueobjects.*;


import java.io.*;
import java.net.Socket;
import java.util.List;

public class ClientRequestProcessor implements Runnable{
    ObjectInputStream inputFromClient;
    ObjectOutputStream outputToClient;

//    //ist aus der Bib
//    private BufferedReader socketIn;
//    private PrintStream socketOut;
//    final String separator = ",";

    IEShop eshop;
    public ClientRequestProcessor(Socket s, IEShop eshop) throws IOException {
        this.eshop = eshop;

        outputToClient = new ObjectOutputStream(s.getOutputStream());
        inputFromClient= new ObjectInputStream(s.getInputStream());

    }

//    public ClientRequestProcessor(Socket s, IEShop eshop) throws IOException {
//        this.eshop =eshop;
//
//        OutputStream outputStream = s.getOutputStream();
//        socketOut = new PrintStream(outputStream);
//
//        InputStream inputStream = s.getInputStream();
//        socketIn = new BufferedReader(new InputStreamReader(inputStream));
//    }

    public void run() {
        while (true) {
            try {
                Commands receivedData = (Commands) inputFromClient.readObject(); // BufferedReader bietet readLine()
                handleCommandRequest(receivedData);
            } catch (IOException | InvalidPasswordException | ItemExistsAlreadyException | ShoppingCartIsEmpty e) {
                System.err.println("Client hat Verbindung geschlossen");
                break;
            } catch (ClassNotFoundException e ) {
                e.printStackTrace();
            }
        }
    }

    private void handleCommandRequest(Commands receivedData) throws IOException, InvalidPasswordException, ItemExistsAlreadyException, ShoppingCartIsEmpty {

        switch (receivedData) {
            case CMD_AllLOAD_DATA -> handleoadAllData();
            case CMD_LOAD_DATA -> handleLoadData();
            case CMD_SAVE_ITEM -> handleSaveItem();
            case CMD_SAVE_BULKITEM ->  handleSaveBulkItem();
            case CMD_SAVE_CUSTOMER -> handleSaveCustomer();
            case CMD_SAVE_EMPLOYEE -> handleSaveEmployee();
            case CMD_SAVE_LOG -> handleSaveLog();
            case CMD_GET_AVAILABLEID -> handleGetAvailableId();
            case CMD_CHECK_REGISTER -> handleCheckRegister();
            case CMD_ADD_NEW_ITEM_TO_STOCK -> handleAddNewItemToStock();
            case CMD_ADD_NEW_BULKITEM_TO_STOCK -> handleAddNewBulkItemToStock();
            case CMD_STORE_ITEMS_AND_CREATE_LOG -> handleStoreItemsAndCreateLog();
            case CMD_ADD_CUSTOMER -> handleAddCustomer();
            case CMD_ADD_EMPLOYEE -> handleAddEmployee();
            case CMD_ADD_USER -> handleAddUser();
            case CMD_CHECK_LOGIN_CUSTOMER -> handleCheckLoginCustomer();
            case CMD_CHECK_LOGIN_EMPLOYEE -> handleCheckLoginEmployee();
            case CMD_GET_CUSTOMER -> handleGetCustomer();
            case CMD_GET_USER -> handleGetUser();
            case CMD_GET_EMPLOYEE -> handleGetEmployee();
            case CMD_GET_ITEM_ARRAY_LIST -> handleGetItemArrayList();
            case CMD_ADD_LOG -> handleGetLog();
            case CMD_GET_LOG_ARRAY_LIST -> handleGetLogArrayList();
            case CMD_GET_ITEM_BY_ID -> handleGetItemById();
            case CMD_GET_LOG_FOR_ITEM -> handleGetLogForItem();
            case CMD_REGISTER_EMPLOYEE -> handleRegisterEmployee();
            case CMD_CHECK_ITEM_EXISTS -> handleCheckItemExists();
            case CMD_INCREASE_STOCK -> handleIncreaseStock();
            case CMD_DECREASE_STOCK -> handleDecreaseStock();
            case CMD_CHANGE_STOCK_AND_CREATE_LOG -> handleChangeStockAndCreateLog();
            case CMD_GET_LOGGEDIN_USER -> handleGetLoggedInUser();
            case CMD_SORT_BY_ID -> handleSortById();
            case CMD_SORT_BY_DESCRIPTION -> handleSortByDescription();
            case CMD_ADD_ITEM_TO_CART -> handleAddItemToCart();
            case CMD_REMOVE_ITEM_FROM_SHOPPINGCART -> handleRemoveItemFromShoppingCart();
            case CMD_CHECKOUT_SHOPPINGCART -> handleCheckoutShoppingCart();
            default -> System.err.println("Ungültige Anfrage empfangen: Unbekannter Befehl");
        }

    }



    private void handleoadAllData() throws IOException {

    }

    private void handleLoadData() {
        try {
            String itemsFile = (String) inputFromClient.readObject();
            String bulkItemFile = (String) inputFromClient.readObject();
            String employeesFile = (String) inputFromClient.readObject();
            String customersFile = (String) inputFromClient.readObject();
            String logFile = (String) inputFromClient.readObject();
            eshop.loadData(itemsFile, bulkItemFile, employeesFile, customersFile, logFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }


    private void handleSaveItem() {
//        String itemsFile = (String) inputFromClient.readObject();
//        eshop.saveItem(itemsFile);

    }


    private void handleSaveBulkItem(){
    }


    private void handleSaveCustomer() {

    }


    private void handleSaveEmployee() {

    }


    private void handleSaveLog() {

    }

    private int handleGetAvailableId() {
        return 0;
    }

    private boolean handleCheckRegister() {
        return false;
    }

    private void handleAddNewItemToStock() throws ItemExistsAlreadyException {
//        String description;
//        double price = Double.parseDouble();
//        int itemID = Integer.parseInt();
//        int stock = Integer.parseInt();
//       int quantity = Integer.parseInt();
    }


    private void handleAddNewBulkItemToStock()  {
        try {
            // Lesen Daten vom Client
            String description = (String) inputFromClient.readObject();
            double price = (Double) inputFromClient.readObject();
            int itemID = (Integer) inputFromClient.readObject();
            int stock = (Integer) inputFromClient.readObject();
            int quantity = (Integer) inputFromClient.readObject();
            int packSize = (Integer) inputFromClient.readObject();

            // Methodenaufruf mit entsprechenden gelesenen Daten
            eshop.addNewBulkItemToStock(description, price, itemID, stock, quantity, packSize);

            // senden der Bestätigung  an  Client
            outputToClient.writeObject("BulkItem erfolgreich zum Lagerbestand hinzugefügt");
        } catch (ItemExistsAlreadyException e) {
            System.err.println(e.getMessage());
            try {
                outputToClient.writeObject("Fehler: BulkItem existiert bereits");
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        } catch (IOException | ClassNotFoundException e) {
            // Generische Fehlerbehandlung und Senden einer Fehlermeldung an den Client
            try {
                outputToClient.writeObject("Fehler beim Hinzufügen des BulkItems");
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
            e.printStackTrace();
        }
    }

    private void handleStoreItemsAndCreateLog() {

    }

    private void handleAddCustomer() {
        //kp wie mit Customer? Sp pliten wie bei persistence?
//        Customer newCustomer = (Customer) inputFromClient.readObject();
//        eshop.addCustomer(newCustomer);
    }

    private void handleAddEmployee() {


    }

    private void handleAddUser() {


    }

    private boolean handleCheckLoginCustomer() {
//        //müsste man Rückgabewert nicht auf void machen, weil es ja im Kontext vom Netzwerk ist?
//        String username = (String) inputFromClient.readObject();
//        String password = (String) inputFromClient.readObject();
//
//        boolean loginSuccessful = eshop.checkLoginCustomer(username, password);
        return false;
    }

    private boolean handleCheckLoginEmployee() {

        return false;
    }

    private Customer handleGetCustomer() {

        return null;
    }

    private User handleGetUser() {

        return null;
    }

    private Employee handleGetEmployee() {


        return null;
    }

    private List<Item> handleGetItemArrayList() {
        return null;
    }

    private void handleGetLog() {
    }

    private List<Log> handleGetLogArrayList() {
        return null;
    }

    private Item handleGetItemById() {
        return null;
    }


    private List<Log> handleGetLogForItem() {

        return null;
    }

    private void handleRegisterEmployee() throws InvalidPasswordException, IOException {


    }


    private void handleCheckItemExists() throws ItemExistsAlreadyException {


    }


    private void handleIncreaseStock() {


    }

    private void handleDecreaseStock() {



    }

    private void handleChangeStockAndCreateLog() {


    }

    private User handleGetLoggedInUser() {
        return null;
    }

    private void handleSortById() {

    }

    public void handleSortByDescription() {


    }

    private String handleAddItemToCart() {

        return null;
    }


    private String handleRemoveItemFromShoppingCart() {

        return null;
    }


    private void clearShoppingCart() throws ShoppingCartIsEmpty {

    }

    private Bill handleCheckoutShoppingCart() throws ShoppingCartIsEmpty {

        return null;
    }
}

