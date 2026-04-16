package assignment4;

class Item6 {
    int id;
    double price;
    Item6 next;

    Item6(int id, double price) {
        this.id = id;
        this.price = price;
    }
}

public class Q6_SortItems {

    Item6 head = null;

    void add(int id, double price) {
        Item6 newItem = new Item6(id, price);

        if (head == null) {
            head = newItem;
            return;
        }

        Item6 temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newItem;
    }

    void sortByPrice() {
        for (Item6 i = head; i != null; i = i.next) {
            for (Item6 j = i.next; j != null; j = j.next) {
                if (i.price > j.price) {

                    double temp = i.price;
                    i.price = j.price;
                    j.price = temp;
                }
            }
        }
    }

    void display() {
        Item6 temp = head;
        while (temp != null) {
            System.out.println("ID: " + temp.id + " Price: " + temp.price);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Q6_SortItems obj = new Q6_SortItems();

        obj.add(1, 50);
        obj.add(2, 10);
        obj.add(3, 30);

        obj.sortByPrice();

        obj.display();
    }
}