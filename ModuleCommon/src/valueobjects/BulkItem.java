package valueobjects;


public class BulkItem extends Item {
    private int packSize;

    public BulkItem(String description, double price, int itemID, int stock, int quantity, int packSize) {
        super(description, price, itemID, stock, quantity);
        this.packSize = packSize;
    }

    public int getPackSize() {
        return packSize;
    }
    @Override
    public String toString() {
        return super.toString() + "\nPack Size: " + packSize;
    }
}