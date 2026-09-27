package valueobjects;

import java.util.*;

public class ShoppingCart {
    private Map<Item, Integer> items;
    private double price;


    public ShoppingCart() {
        this.price = 0;
        this.items = new HashMap<>();
    }
    public Map<Item, Integer> getShoppingCartItems() {
        return items;
    }

    public void addItem(Item item, int quantity) {
        if (item instanceof BulkItem) {
            BulkItem bulkItem = (BulkItem) item;
            if (quantity % bulkItem.getPackSize() != 0) {
                throw new IllegalArgumentException("Die Menge muss ein Vielfaches der Packungsgroesse sein.");
            }
        }
        items.put(item, items.getOrDefault(item, 0) + quantity);
        price += (item.getPrice() * quantity);
    }
    public void removeItem(Item item, int quantity) {
        if (item instanceof BulkItem) {
            BulkItem bulkItem = (BulkItem) item;
            if (quantity % bulkItem.getPackSize() != 0) {
                throw new IllegalArgumentException("Die Menge muss ein Vielfaches der Packungsgroesse sein.");
            }
        }

        if (items.containsKey(item)) {
            int currentQuantity = items.get(item);
            int newQuantity = Math.max(currentQuantity - quantity, 0);
            items.put(item, newQuantity);
            price -= (item.getPrice() * quantity);

            if (newQuantity == 0) {
                items.remove(item);
            }
        }
    }
    public int deleteItem(Item item) {
        int res = 0;
        if (items.containsKey(item)) {
            res = items.get(item);
            items.remove(item);
            price -= item.getPrice() * res;
        }
        return res;
    }
    public String toString() {
        StringBuilder sb = new StringBuilder("Items in your cart: ");
        for (Map.Entry<Item, Integer> entry : items.entrySet()) {
            sb.append("Item: ").append(entry.getKey()).append(", Anzahl: ").append(entry.getValue()).append("\n");
        }
        return sb.toString();
    }

    public double getPrice() {
        return price;
    }
}

