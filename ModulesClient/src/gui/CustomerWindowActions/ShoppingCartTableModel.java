package gui.CustomerWindowActions;

import valueobjects.Item;
import valueobjects.ShoppingCart;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ShoppingCartTableModel extends AbstractTableModel {

    private ShoppingCart cart;
    private List<Map.Entry<Item, Integer>> items;

    private final String[] columnNames = new String[] {
            "ID", "Beschreibung", "Menge im Warenkorb", "Preis"
    };

    public ShoppingCartTableModel(ShoppingCart cart) {
        this.cart = cart;
        this.items = new ArrayList<>(cart.getShoppingCartItems().entrySet());
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return items.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Map.Entry<Item, Integer> entry = items.get(rowIndex);
        Item item = entry.getKey();
        int quantity = entry.getValue();
        switch (columnIndex) {
            case 0:
                return item.getItemID();
            case 1:
                return item.getDescription();
            case 2:
                return quantity;
            case 3:
                return item.getPrice() * quantity;
            default:
                return null;
        }
    }

    public void updateCart(ShoppingCart cart) {
        this.cart = cart;
        this.items = new ArrayList<>(cart.getShoppingCartItems().entrySet());
        fireTableDataChanged();
    }
}
