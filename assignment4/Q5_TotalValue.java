package assignment4;

class Item5 {
    int id;
    int quantity;
    double price;
    Item5 next;

    Item5(int id, int quantity, double price) {
        this.id = id;
        this.quantity = quantity;
        this.price = price;
    }
}

public class Q5_TotalValue {

    Item5 head = null;

    void add(int id, int quantity, double price) {
        Item5 newItem = new Item5(id, quantity, price);

        if (head == null) {
            head = newItem;
            return;
        }

        Item5 temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newItem;
    }

    void totalValue() {
        double total = 0;
        Item5 temp = head;

        while (temp != null) {
            total += temp.quantity * temp.price;
            temp = temp.next;
        }

        System.out.println("Total Value = " + total);
    }

    public static void main(String[] args) {
        Q5_TotalValue obj = new Q5_TotalValue();

        obj.add(1, 10, 5);
        obj.add(2, 5, 50);

        obj.totalValue();
    }
}