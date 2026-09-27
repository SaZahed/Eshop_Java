package gui;


import valueobjects.Item;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class ItemTableModel extends AbstractTableModel {
    private List<Item> itemList;
    private String[] columnNames = {"ID", "Beschreibung", "Bestand"};

    public ItemTableModel(List<Item> allItems) {
        itemList = new ArrayList<>(allItems);
    }

    public void setItemList(List<Item> allItems) {
        itemList.clear();
        itemList.addAll(allItems);
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return itemList.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int columnIndex) {
        return columnNames[columnIndex];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Item item = itemList.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return item.getItemID();
            case 1:
                return item.getDescription();
            case 2:
                return item.getStock();
            default:
                return null;
        }
    }
}
