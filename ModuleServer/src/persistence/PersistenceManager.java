package persistence;

import valueobjects.*;

import java.io.IOException;
import java.util.List;

public interface PersistenceManager {
    List<Item> loadItems(String fileName) throws IOException;

    List<Employee> loadEmployees(String fileName) throws IOException;

    List<Customer> loadCustomers(String fileName) throws IOException;

    List<Log> loadLogs(String fileName) throws IOException;
    void saveLog(Log log, String fileName) throws IOException ;
    //void saveAllItems(List<Item> listItems,String fileName) throws IOException;

    void saveItem(Item item, String fileName) throws IOException;
    void saveBulkItem(BulkItem bulkItem, String fileName) throws IOException;
    void saveCustomer(Customer customer, String fileName) throws IOException;
    void saveEmployee(Employee employee, String fileName) throws IOException;

}
