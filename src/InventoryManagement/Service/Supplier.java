package InventoryManagement.Service;

import java.util.ArrayList;

public class Supplier {
    protected String id, name, address;
    protected ArrayList<Item> items = new ArrayList<>();

    private static long series_number = 0, count = 0;

    public Supplier(String name, String address) {
        id = String.format("S%0"+(series_number>=100000000?16:8)+"d", series_number++);
        this.name = name;
        this.address = address;
        count++;
    }

    public void printDetails() {
        System.out.printf("%-18s %16s\n", name, id);
        System.out.println("-".repeat(35));
        System.out.printf("Address: %s\n", address);
        System.out.println("Related Items (Display Latest 5 Items): ");
        for (int idx = items.size()-1; idx >= (items.size()<=5?0:items.size()-5) ; idx--)
            System.out.printf("%s (%s)\n", items.get(idx).name, items.get(idx).id);
    }

    public static long getCount() {
        return count;
    }
}
