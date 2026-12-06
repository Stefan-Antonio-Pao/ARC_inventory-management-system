package InventoryManagement.Service;

import java.io.*;
import java.util.ArrayList;

public class ToolBox {
    public static void separatorLines() {
        System.out.println();
        System.out.println("=".repeat(100));
        System.out.println();
    }

    public static void saveObjectInfo(Manager manager) {
        ArrayList<Warehouse> warehouses = manager.warehouses;
        ArrayList<Supplier> suppliers = manager.suppliers;
        ArrayList<Item> items = manager.items;


    }

    private static void saveWarehousesInfo (ArrayList<Warehouse> warehouses) {
        try {
            File file = new File("src/warehouses_record.txt");
            if (!file.exists()) file.createNewFile();
            FileWriter file_writer = new FileWriter("src/warehouses_record.txt");
            PrintWriter print_writer = getPrintWriter(file_writer);

            for (Warehouse warehouse : warehouses) {
                print_writer.println(warehouse.id);
                print_writer.println(warehouse.name);
                print_writer.println(warehouse.location);
                print_writer.println(warehouse.capacity);
                print_writer.println(warehouse.occupancy);
                print_writer.println();
            }

            print_writer.flush();
            print_writer.close();
            file_writer.close();
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    private static void saveItemsInfo (ArrayList<Item> items) {
        try {
            File file = new File("src/items_record.txt");
            if (!file.exists()) file.createNewFile();
            FileWriter file_writer = new FileWriter("src/items_record.txt");
            PrintWriter print_writer = getPrintWriter(file_writer);

            for (Item item : items) {
                print_writer.println(item.id);
                print_writer.println(item.name);
                print_writer.println(item.category);
                print_writer.println(item.description);
                print_writer.println(item.quantity);
                print_writer.println(item.volume);
                print_writer.println(item.supplier.id);
                print_writer.println(item.warehouse.id);
                print_writer.println();
            }

            print_writer.flush();
            print_writer.close();
            file_writer.close();
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    private static PrintWriter getPrintWriter(FileWriter file_writer) {
        PrintWriter print_writer = new PrintWriter(file_writer);
        return print_writer;
    }
}
