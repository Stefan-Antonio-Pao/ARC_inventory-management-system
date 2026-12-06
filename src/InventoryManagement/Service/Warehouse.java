package InventoryManagement.Service;

import java.util.ArrayList;

public class Warehouse {
    protected long capacity;
    protected float occupancy;
    protected String id, name, location;
    protected ArrayList<Item> items = new ArrayList<>();

    private static long series_number = 0, count = 0;
    private static final ArrayList<Warehouse> warehouses = new ArrayList<>();

    public Warehouse(String name, String location, long capacity) {
        id = String.format("W%0"+(series_number>=100000000?16:8)+"d", series_number++);
        this.name = name;
        this.location = location;
        this.occupancy = 0;
        this.capacity = capacity;
        count++;
        warehouses.add(this);
    }

    public void printDetails() {
        System.out.printf("%-18s %16s\n", name, id);
        System.out.println("-".repeat(35));
        System.out.printf("Location: %s\n", location);
        System.out.printf("Storage: %.2f/%d\n", occupancy, capacity);
        System.out.println("Related Items (Display Latest 5 Items): ");
        for (int idx = items.size()-1; idx >= (items.size()<=5?0:items.size()-5) ; idx--)
            System.out.printf("%s (%s)\n", items.get(idx).name, items.get(idx).id);
    }

    public static long getCount() {
        return count;
    }
    public static ArrayList<Warehouse> getWarehouses() {
        return warehouses;
    }
}
