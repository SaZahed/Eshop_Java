package domain;

import valueobjects.Item;
import valueobjects.Log;

import java.util.ArrayList;
import java.util.List;

public class ItemManager {
    // Erstelle eine Liste von Artikelobjekten
    public List<Item> itemList = new ArrayList<>();//public wegen Zugriff
    private List<Log> logList = new ArrayList<>();

    public ItemManager() {
        //leerer Konstruktor
    }
    public void addItems(List<Item> items) {
     //   itemList = items;
        itemList.addAll(items);
    }
    public List<Item> getItems() {
        return itemList;
    }
    public List<Log> getLogs() {
        return logList;
    }

    public void setLogs(List<Log> logs) {
        logList = logs;
    }

    public void addItem(Item newItem) {
        itemList.add(newItem);
    }

    public void addBulkItem(Item newBulkItem) {
        itemList.add(newBulkItem);
    }

    public void setItems(List<Item> items) {
        itemList.addAll(items);
    }
}
