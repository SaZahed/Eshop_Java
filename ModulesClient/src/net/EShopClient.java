package net;

import domain.IEShop;
import exceptions.InvalidPasswordException;
import exceptions.ItemExistsAlreadyException;
import exceptions.ShoppingCartIsEmpty;
import valueobjects.*;

import java.io.*;
import java.net.Socket;
import java.util.List;

public class EShopClient implements IEShop {
    private Socket socket;
    private  ObjectInputStream inputFromServer;
    private  ObjectOutputStream outputToServer;

    public EShopClient() throws IOException {
        socket = new Socket("127.0.0.1", 9999);
        System.out.println("Verbindung");
        socket.setSoTimeout(1000);

        outputToServer = new ObjectOutputStream(socket.getOutputStream());

        inputFromServer= new ObjectInputStream(socket.getInputStream());
        // Begrüßungsnachricht vom Server empfangen
        String serverMessage = inputFromServer.readLine();
        System.out.println("Nachricht vom Server: " + serverMessage);

        //  Nachricht an den Server senden
        String clientMessage = "Hallo Server!";
        //outputToServer.println(clientMessage);
        System.out.println("Nachricht an den Server gesendet: " + clientMessage);

    }

    @Override
    public void loadAllData() throws IOException {

    }

    @Override
    public void loadData(String itemsFile, String bulkItemFile, String employeesFile, String customersFile, String logFile) throws IOException {
        outputToServer.writeObject(Commands.CMD_LOAD_DATA);
        outputToServer.writeObject(itemsFile);
        outputToServer.writeObject(bulkItemFile);
        outputToServer.writeObject(employeesFile);
        outputToServer.writeObject(customersFile);
        outputToServer.writeObject(logFile);

    }

    @Override
    public void saveItem(Item item, String fileName) {

    }

    @Override
    public void saveBulkItem(BulkItem bulkItem, String fileName) {

    }

    @Override
    public void saveCustomer(Customer customer) {

    }

    @Override
    public void saveEmployee(Employee employee) {

    }

    @Override
    public void saveLog(Log log) {

    }

    @Override
    public int getAvailableID(String userType) {
        return 0;
    }


    @Override
    public boolean checkRegister(String eingabeName) {
        return false;
    }

    @Override
    public void addNewItemToStock(String description, double price, int itemID, int stock, int quantity) throws ItemExistsAlreadyException {
//        String cmd = Commands.CMD_ADD_NEW_ITEM_TO_STOCK.name();
//        socketOut.println(cmd);

    }

    @Override
    public void addNewBulkItemToStock(String description, double price, int itemID, int stock, int quantity, int packSize) {

    }

    @Override
    public void storeItemAndCreateLog(int itemID, int stock, Item newItem) {

    }

    @Override
    public void addCustomer(Customer customer) {

    }

    @Override
    public void addEmployee(Employee employee) {

    }

    @Override
    public void addUser(User user) {

    }

    @Override
    public boolean checkLoginCustomer(String eingabeName, String eingabePassword) {
        return false;
    }

    @Override
    public boolean checkLoginEmployee(String eingabeName, String eingabePassword) {
        return false;
    }

    @Override
    public Customer getCustomer(String eingabeName) {
        return null;
    }

    @Override
    public User getUser(String eingabeName) {
        return null;
    }

    @Override
    public Employee getEmployee(String eingabeName) {

        return null;
    }

    @Override
    public List<Item> getItemArrayList() {
        return null;
    }

    @Override
    public void addLog(Log log) {
    }

    @Override
    public List<Log> getLogArrayList() {
        return null;
    }

    @Override
    public Item getItemByID(int itemID) {
        return null;
    }

    @Override
    public List<Log> getLogForItem(int itemID) {
        return null;
    }

    @Override
    public void registerEmployee(String name, String password) throws InvalidPasswordException, IOException {

    }

    @Override
    public void checkItemExists(int itemID) throws ItemExistsAlreadyException {

    }

    @Override
    public void increaseStock(int itemID, int quantity) {

    }

    @Override
    public void decreaseStock(int itemID, int quantity) {


    }

    @Override
    public void changeStockAndCreateLog(int itemID, int quantity) {

    }

    @Override
    public User getLoggedInUser() {
        return null;
    }

    @Override
    public void sortByDescription() {

    }

    @Override
    public void sortById() {


    }

    @Override
    public String addItemToCart(Customer currentCustomer, int itemId, int inputQuantity) {
        return null;
    }

    @Override
    public String removeItemFromShoppingCart(Customer currentCustomer, int itemId, int inputQuantity) {
        return null;
    }

    @Override
    public void clearCart(Customer currentCustomer) throws ShoppingCartIsEmpty {

    }

    @Override
    public Bill checkoutShoppingCart(Customer currentCustomer) throws ShoppingCartIsEmpty {
        return null;
    }
}