package assignment4;

class Item3 {
    int id;
    int quantity;
    Item3 next;

    Item3(int id, int quantity) {
        this.id = id;
        this.quantity = quantity;
    }
}

public class Q3_UpdateQuantity {

    Item3 head = null;

    void add(int id, int quantity) {
        Item3 newItem = new Item3(id, quantity);

        if (head == null) {
            head = newItem;
            return;
        }

        Item3 temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newItem;
    }

    void update(int id, int newQty) {
        Item3 temp = head;

        while (temp != null) {
            if (temp.id == id) {
                temp.quantity = newQty;
                return;
            }
            temp = temp.next;
        }
    }

    void display() {
        Item3 temp = head;
        while (temp != null) {
            System.out.println("ID: " + temp.id + " Qty: " + temp.quantity);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Q3_UpdateQuantity obj = new Q3_UpdateQuantity();

        obj.add(1, 10);
        obj.add(2, 5);

        obj.update(1, 20);

        obj.display();
    }
}