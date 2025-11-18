package _27896.q1;

public class stockItem extends Product{
    private int quantityAvailable;
    private int reorderLevel;

    public stockItem(int id, String warehouseName, String location, String contactNumber,
                     String categoryName, String categoryCode,
                     String supplierName, String supplierEmail, String supplierPhone,
                     String productName, double unitPrice, int stockLimit,
                     int quantityAvailable, int reorderLevel) {
        super(id, warehouseName, location, contactNumber, categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit);

        if (quantityAvailable < 0)
            throw new IllegalArgumentException("27896 | Quantity available cannot be negative");

        if (reorderLevel < 0)
            throw new IllegalArgumentException("27896 | Reorder level cannot be negative");

        this.quantityAvailable = quantityAvailable;
        this.reorderLevel = reorderLevel;
    }

    public int getQuantityAvailable() { return quantityAvailable; }
    public int getReorderLevel() { return reorderLevel; }
}
