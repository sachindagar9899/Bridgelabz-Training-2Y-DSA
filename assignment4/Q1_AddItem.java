package assignment4;

class Item {
    int id;
    String name;
    int quantity;
    double price;
    Item next;

    Item(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }
}

public class Q1_AddItem {

    Item head = null;

    void addAtBeginning(int id, String name, int quantity, double price) {
        Item newItem = new Item(id, name, quantity, price);
        newItem.next = head;
        head = newItem;
    }

    void addAtEnd(int id, String name, int quantity, double price) {
        Item newItem = new Item(id, name, quantity, price);

        if (head == null) {
            head = newItem;
            return;
        }

        Item temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newItem;
    }

    void display() {
        Item temp = head;
        while (temp != null) {
            System.out.println(temp.id + " " + temp.name);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Q1_AddItem obj = new Q1_AddItem();

        obj.addAtBeginning(1, "Pen", 10, 5);
        obj.addAtEnd(2, "Book", 5, 50);

        obj.display();
    }
}