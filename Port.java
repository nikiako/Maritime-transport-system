import java.util.ArrayList;

class Port {
    // Πεδία (private): name, inventory (ContainerBST), closed
    private String name;
    private ContainerBST inventory;
    private boolean closed;

    public Port(String name) {
        // Δημιουργεί ανοιχτό λιμάνι με κενή αποθήκη
        this.name = name;
        this.closed = false;
        this.inventory = new ContainerBST();
    }

    public String getName() {
        return name;
    }

    public boolean addContainer(Container c) {
        // Προσθέτει το κοντέινερ. Επιστρέφει false αν υπάρχει ήδη κοντέινερ με το ίδιο id
        return inventory.insert(c);
    }

    public Container removeContainer(int id) {
        // Αφαιρεί και επιστρέφει το κοντέινερ, ή null αν δεν υπάρχει
        return inventory.remove(id);
    }

    public Container findContainer(int id) {
        // Επιστρέφει το κοντέινερ χωρίς να το αφαιρεί, ή null
        return inventory.find(id);
    }

    public int containerCount() {
        // Πλήθος κοντέινερ στην αποθήκη
        return inventory.size();
    }

    public ArrayList<Container> listContainers() {
        // Όλα τα κοντέινερ σε αύξουσα σειρά id
        return inventory.inOrder();
    }

    public boolean isClosed() {
        return closed;
    }

    public void setClosed(boolean closed) {
        // Ανοίγει ή κλείνει το λιμάνι
        this.closed = closed;
    }
}