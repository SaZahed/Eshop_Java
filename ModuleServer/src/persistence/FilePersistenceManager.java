package persistence;

import valueobjects.*;


import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;


public class FilePersistenceManager implements PersistenceManager {

    private BufferedReader reader = null;
    private PrintWriter writer = null;
    public List<Item> loadItems(String fileName) throws IOException {
        reader = new BufferedReader(new FileReader(fileName));//öffnen der Datei
        List<Item> items = new ArrayList<>();
        String line;

//Jede Zeile wird gelesen und in ihre Bestandteile (Typ, Beschreibung, Preis...) aufgeteilt.
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            String type = parts[0];
            //Je nach Typ in  entsprechende Stelle in Liste hinzugefügt.
            if (type.equals("ITEM")) {
                String description = parts[1];
                double price = Double.parseDouble(parts[2]);
                int itemID = Integer.parseInt(parts[3]);
                int stock = Integer.parseInt(parts[4]);
                int quantity = Integer.parseInt(parts[5]);

                Item item = new Item(description, price, itemID, stock, quantity);
                if(items.contains(item)){
                    // Es gibt das Item bereits in der Liste
                    Collections.replaceAll(items, item, item);
                }else{
                    items.add(item);
                }
            } else if (type.equals("BULKITEM")) {
                String description = parts[1];
                double price = Double.parseDouble(parts[2]);
                int itemID = Integer.parseInt(parts[3]);
                int stock = Integer.parseInt(parts[4]);
                int quantity = Integer.parseInt(parts[5]);
                int packSize = Integer.parseInt(parts[6]);

                BulkItem bulkItem = new BulkItem(description, price, itemID, stock, quantity, packSize);
                if(items.contains(bulkItem)){
                    Collections.replaceAll(items, bulkItem, bulkItem);
                }else{
                    items.add(bulkItem);
                }
            }
        }

        reader.close();
        return items;
    }
/*
    public void saveAllItems(List<Item> listItems,String fileName) throws IOException {
        // Create a PrintWriter object wrapped in a BufferedWriter to write to the file
        try (PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter(fileName)))) {

            for (Item item : listItems) {
                writer.println("ITEM," + item.getDescription() + "," + item.getPrice() + "," + item.getItemID() +
                        "," + item.getStock() + "," + item.getQuantity());
            }
        } // The PrintWriter and BufferedWriter are automatically closed here due to try-with-resources
    }

 */

    public void saveItem(Item item, String fileName) throws IOException {
        writer = new PrintWriter(new BufferedWriter(new FileWriter(fileName, true)));
        //Daten in Datei geschrieben
        writer.println("ITEM," + item.getDescription() + "," + item.getPrice() + "," + item.getItemID() +
                "," + item.getStock() + "," + item.getQuantity());

        writer.close();
    }
    public void saveBulkItem(BulkItem bulkItem, String fileName) throws IOException {
        writer = new PrintWriter(new BufferedWriter(new FileWriter(fileName, true)));

        writer.println("BULKITEM," + bulkItem.getDescription() + "," + bulkItem.getPrice() + "," + bulkItem.getItemID() +
                "," + bulkItem.getStock() + "," + bulkItem.getQuantity() + "," + bulkItem.getPackSize());

        writer.close();
    }
    @Override
    public List<Employee> loadEmployees(String fileName) throws IOException {
        reader = new BufferedReader(new FileReader(fileName));

        List<Employee> employees = new ArrayList<>();
        Employee employee;
        do {
            employee = loadEmployee();
            if (employee != null) {
                employees.add(employee);
            }
        } while (employee != null);

        reader.close();
        return employees;
    }
    public void saveEmployee(Employee employee, String fileName) throws IOException {
        writer = new PrintWriter(new BufferedWriter(new FileWriter(fileName,true)));//hier Änderung
        //Append Modus aktiviert, damit Dateien nicht überschrieben werden

        writer.println(employee.getUserID() + "," + employee.getUserName() + "," + employee.getUserPassword());

        writer.close();
    }
    private Employee loadEmployee() throws IOException {
        String line = reader.readLine();
        if (line == null) {
            return null;
        }

        String[] parts = line.split(",");
        int userID = Integer.parseInt(parts[0]);
        String name = parts[1];
        String password = parts[2];

        return new Employee(userID, name, password);
    }
    @Override
    public List<Customer> loadCustomers(String fileName) throws IOException {
        reader = new BufferedReader(new FileReader(fileName));

        List<Customer> customers = new ArrayList<>();
        Customer customer;
        do {
            customer = loadCustomer();
            if (customer != null) {
                customers.add(customer);
            }
        } while (customer != null);//Kunden werden solange gelesen und zur Liste hinzugefügt, bis keine weiteren Zeilen mehr vorhanden sind.

        reader.close();
        return customers;
    }
    @Override
    public void saveCustomer(Customer customer,String fileName) throws IOException {
        // Öffnen von Datei, um neue Kundendaten hinzuzufügen, ohne die bestehenden Daten zu ÜBERSCHREIBEN.
        writer = new PrintWriter(new BufferedWriter(new FileWriter(fileName,true)));
        //Append Modus aktiviert, damit Dateien nicht überschrieben werden (boolean) --> theoretisch auch via Liste

        Address address = customer.getAddress();
        String street = address.getStreet();
        int houseNumber = address.getHouseNumber();
        String city = address.getCity();
        int postalCode = address.getPostalCode();
        String country = address.getCountry();

        writer.println(customer.getUserID() + "," + customer.getUserName() + "," + customer.getUserPassword() +
                "," + street + "," + houseNumber + "," + city + "," + postalCode + "," + country );

        writer.close();
    }
    private Customer loadCustomer() throws IOException {//Methode lädt einen einzelnen Kunden aus einer bereits geöffneten Datei und gibt ihn zurück.
        String line = reader.readLine();
        if (line == null) {
            return null;
        }
        String[] parts = line.split(",");
        int userID = Integer.parseInt(parts[0]);
        String name = parts[1];
        String password = parts[2];
        String street = parts[3];
        int houseNumber = Integer.parseInt((parts[4]));
        String city = parts[5];
        int postalCode = Integer.parseInt(parts[6]);
        String country = parts[7];
        Address address = new Address(street, houseNumber, city, postalCode,country);

        Address adress;
        return new Customer(userID, name, password,null);
    }
    public List<Log> loadLogs(String fileName) throws IOException {
        reader = new BufferedReader(new FileReader(fileName));

        List<Log> logs = new ArrayList<>();
        Log log;
        do {
            log = loadLog();
            if (log != null) {
                logs.add(log);
            }
        } while (log != null);

        reader.close();
        return logs;
    }
    public void saveLog(Log log, String fileName) throws IOException {
        writer = new PrintWriter(new BufferedWriter(new FileWriter(fileName,true)));

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd"); // Annahme des Datumsformats
        String date = dateFormat.format(log.getDate());

        writer.println(log.getUserID() + "," + log.getUserName() + ","+ date +
                "," + log.getQuantity() + "," + log.getLogItemID());

        writer.flush();//sollen wir ihn immer benutzen
    }
    private Log loadLog() throws IOException {
        String line = reader.readLine();
        if (line == null) {
            return null;
        }

        String[] parts = line.split(",");

        int userID = Integer.parseInt(parts[0]);
        String userName = parts[1];
        String dateString = parts[2];// Das Datum wird als String gelesen
        int quantity = Integer.parseInt(parts[3]);
        int itemID = Integer.parseInt(parts[4]);
        // Hier das Datum in ein echtes Datum parsen
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd"); //Datumsformat
        Date date = null;
        try {
            date = dateFormat.parse(dateString);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        // Log erstellen und zurückgeben
        return new Log(userID,userName,date,quantity,itemID);//eigentlich date
    }
}