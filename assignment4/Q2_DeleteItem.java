package assignment4;

class Item2 {
    int id;
    String name;
    Item2 next;

    Item2(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class Q2_DeleteItem {

    Item2 head = null;

    void add(int id, String name) {
        Item2 newItem = new Item2(id, name);

        if (head == null) {
            head = newItem;
            return;
        }

        Item2 temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newItem;
    }

    void delete(int id) {
        if (head == null) return;

        if (head.id == id) {
            head = head.next;
            return;
        }

        Item2 temp = head;
        while (temp.next != null && temp.next.id != id) {
            temp = temp.next;
        }

        if (temp.next != null) {
            temp.next = temp.next.next;
        }
    }

    void display() {
        Item2 temp = head;
        while (temp != null) {
            System.out.println(temp.id + " " + temp.name);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Q2_DeleteItem obj = new Q2_DeleteItem();

        obj.add(1, "Pen");
        obj.add(2, "Book");
        obj.add(3, "Bag");

        obj.delete(2);

        obj.display();
    }
}