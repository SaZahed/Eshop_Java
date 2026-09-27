package domain;

import valueobjects.Address;
import valueobjects.Customer;
import valueobjects.Employee;
import valueobjects.User;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class UserManager {
    public List<Employee> employeeList = new ArrayList<>();
    public List<Customer> customerList = new ArrayList<>();
    private List<User> userList = new ArrayList<>();//Liste mit ALLEN user
    ItemManager itemManager = null;
    public UserManager(ItemManager iManager) {
        itemManager = iManager;

        Employee employeeTest = new Employee(10000, "Gululu", "Taste");
        Employee employee1 = new Employee(10001, "Günther", "Cashew");
        employeeList.add(employee1);
        Employee employee2 = new Employee(10002, "Carolina", "haustier3");
        employeeList.add(employee2);
        Employee employee3 = new Employee(10003, "Sabine", "Suppe");
        employeeList.add(employee3);
        Customer customer1 = new Customer(10000, "Olaf", "wolke3", new Address
                ("Schulstraße", 12, "Bremen", 28267, "Deutschland"));
        Customer customer2 = new Customer(10001, "Murat", "maus", new Address
                ("Mausstraße", 8, "Bremen", 28789, "Deutschland"));
        Customer customer3 = new Customer(10002, "Aylin", "katze9", new Address
                ("Katzestraße", 1, "Bremen", 286799, "Deutschland"));

        customerList.addAll(Arrays.asList(customer1, customer2, customer3));
       userList.addAll(Arrays.asList(employeeTest, employee1, employee2, employee3, customer1, customer2, customer3));
    }
    public boolean checkLoginCustomer(String name, String password) {
        for (Customer c : customerList) {
            if (c.getUserName().equals(name) && c.getUserPassword().equals(password)) {//wenn Daten übereinstimmen
                return true;
            }
        }
        return false;
    }
    public boolean checkLoginEmployee(String name, String password) {
        for (Employee employee : employeeList) {
            if (employee.getUserName().equals(name) && employee.getUserPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }
    public boolean checkRegister(String name) {
        for (Customer c : customerList) {
            if (c.getUserName().equals(name)) {
                return true; // Kunde bereits registriert
            }
        }
        return false; // nicht gefunden
    }
    public List<Customer> getCustomerFromArrayList() {
        return customerList;
    }

    public List<Employee> getEmployeeFromArrayList() {
        return employeeList;
    }

    public List<User> getUserFromArrayList() {
        return userList;
    }

    public List<User> getUserList() {
        return userList;
    }

    public void setEmployees(List<Employee> employees) {
        employeeList = employees;
    }

    public void setCustomers(List<Customer> customers) {
        customerList = customers;
    }

}