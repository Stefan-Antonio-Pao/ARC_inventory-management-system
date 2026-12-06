package InventoryManagement.Service;

public class Item {
    protected long quantity;
    protected float volume;
    protected String id, name, category, description;
    protected Supplier supplier;
    protected Warehouse warehouse;

    private static long series_number = 0, count = 0;

    public Item(String name, String category, String description,
                long quantity, float volume, Supplier supplier, Warehouse warehouse) {
        id = String.format("I%0"+(series_number>=100000000?16:8)+"d", series_number++);
        this.name = name;
        this.category = category;
        this.description = description;
        this.quantity = quantity;
        this.volume = volume;
        this.supplier = supplier;
        supplier.items.add(this);
        this.warehouse = warehouse;
        warehouse.items.add(this);
        warehouse.occupancy += quantity * volume;
        count++;
    }

    public void printDetails() {
        System.out.printf("%-18s %16s\n", name, id);
        System.out.println("-".repeat(35));
        System.out.printf("Category: %s\n", category);
        System.out.printf("Description: %s\n", description);
        System.out.printf("Storage: %.2f (%d)\n", volume, quantity);
        System.out.printf("Supplier: %s (%s)\n", supplier.name, supplier.id);
        System.out.printf("Warehouse: %s (%s)\n", warehouse.name, warehouse.id);
    }

    public static long getCount() {
        return count;
    }
}
