import java.util.ArrayList;

class ContainerStack {
    // Η κορυφή της στοίβας είναι το ΤΕΛΟΣ της λίστας
    private ArrayList<Container> items;

    public ContainerStack() {
        items = new ArrayList<Container>();
    }

    public void push(Container c) {
        items.add(c);
    }

    public Container pop() {
        if(items.size() == 0)
        {
            return null;
        }
        return items.remove(items.size() - 1);
    }

    public Container peek() {
        // Επιστρέφει την κορυφή χωρίς να την αφαιρεί, ή null αν η στοίβα είναι άδεια
        if(items.size() == 0)
        {
            return null;
        }
         return items.get(items.size() - 1);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int size() {
        return items.size();
    }
}