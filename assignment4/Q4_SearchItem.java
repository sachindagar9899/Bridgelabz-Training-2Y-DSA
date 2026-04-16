package assignment4;

class Item4 {
    int id;
    String name;
    Item4 next;

    Item4(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class Q4_SearchItem {

    Item4 head = null;

    void add(int id, String name) {
        Item4 newItem = new Item4(id, name);

        if (head == null) {
            head = newItem;
            return;
        }

        Item4 temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newItem;
    }

    void searchById(int id) {
        Item4 temp = head;

        while (temp != null) {
            if (temp.id == id) {
                System.out.println("Found by ID: " + temp.name);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Not Found");
    }

    void searchByName(String name) {
        Item4 temp = head;

        while (temp != null) {
            if (temp.name.equals(name)) {
                System.out.println("Found by Name: ID = " + temp.id);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Not Found");
    }

    public static void main(String[] args) {
        Q4_SearchItem obj = new Q4_SearchItem();

        obj.add(1, "Pen");
        obj.add(2, "Book");

        obj.searchById(1);
        obj.searchByName("Book");
    }
}