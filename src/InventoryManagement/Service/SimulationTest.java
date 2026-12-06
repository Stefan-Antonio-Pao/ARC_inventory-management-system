package InventoryManagement.Service;

import java.util.ArrayList;

public class SimulationTest {
    public static void main(String[] args) {
        Manager mg1 = new Manager();

        mg1.suppliers.add(new Supplier("Apple", "apple@apple.com"));
        mg1.suppliers.add(new Supplier("Banana", "banana@banana.com"));
        mg1.suppliers.add(new Supplier("Orange", "orange@orange.com"));

        mg1.warehouses.add(new Warehouse("Red", "red street", 100));
        mg1.warehouses.add(new Warehouse("Green", "green street", 10));
        mg1.warehouses.add(new Warehouse("Blue", "blue street", 400));

        mg1.items.add(new Item("iPhone 12 mini", "D.D.",
                "First small full-screen iPhone", 20, 1, mg1.suppliers.get(0), mg1.warehouses.get(0)));
        mg1.items.add(new Item("iPhone 13 mini", "D.D.",
                "12 mini refined edition", 40, 0.7f, mg1.suppliers.get(1), mg1.warehouses.get(0)));
        mg1.items.add(new Item("iPhone 14 mini", "D.D.",
                "Non-existing product", 0, 0.6f, mg1.suppliers.get(1), mg1.warehouses.get(1)));

        ToolBox.saveObjectInfo(mg1);
    }
}
