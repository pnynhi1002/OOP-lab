package Order;

import java.util.ArrayList;

public class Order {
    private int id;
    private ArrayList<Item> items;

    public Order(int id) {
        this.id = id;
        this.items = new ArrayList<>();
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public int numberItems() {
        return items.size();
    }

    public double calculateAverageCost() {
        if (items.isEmpty()) return 0.0;

        double total = 0;
        for (Item item : items) {
            total += item.getPrice();
        }
        return total / items.size();
    }

    public int getID() {
        return id;
    }

    public void setID(int id) {
        this.id = id;
    }
}
