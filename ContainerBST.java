import java.util.ArrayList;

class ContainerBST {
    private static class Node {
        private Container container;
        private Node left;
        private Node right;

        Node(Container c) {
            this.container = c;
        }
    }

    private Node root;   // null όταν το δέντρο είναι άδειο
    private int size;    // πλήθος κοντέινερ στο δέντρο

    public ContainerBST() {
        // Δημιουργεί άδειο δέντρο
        size = 0;
        root = null;
    }
    
    private Node s1(int id, Node parent)
    {
        if(parent == null)
        {
            return null;
        }
        
        if(parent.container.getId() > id)
        {
            if(parent.left == null)
            {
                return parent;
            }
            else
            {
                return s1(id, parent.left);
            }
        }
        else if(parent.container.getId() < id)
        {
            if(parent.right == null)
            {
                return parent;
            }
            else
            {
                return s1(id, parent.right);
            }
        }
        else
        {
            return parent;
        }
    }

    public boolean insert(Container c) {
        // Επιστρέφει false αν υπάρχει ήδη κοντέινερ με το ίδιο id (το δέντρο δεν αλλάζει)
        if(root == null)
        {
            root = new Node(c);
            root.left = null;
            root.right = null;
            size++;
            return true;
        }

        Node parent = s1(c.getId(),root);
        Node add = new Node(c);
        add.left = null;
        add.right = null;

        if(parent.container.getId() > c.getId())
        {
            parent.left = add;
            size++;

            return true;
        }
        if(parent.container.getId() < c.getId())
        {
            parent.right = add;
            size++;

            return true;
        }

        return false;
    }

    public Container find(int id) {
        // Επιστρέφει το κοντέινερ με το δοσμένο id, ή null
        Node filo = s1(id, root);
        
        if(filo == null)
        {
            return null;
        }

        if(filo.container.getId() == id)
        {
            return filo.container;
        }

        return null;
    }

    // ΕΤΟΙΜΗ: επιστρέφει τον γονέα του πιο αριστερού κόμβου του (υπο)δέντρου με ρίζα root.
    // Επιστρέφει null αν η ρίζα δεν έχει αριστερό παιδί.
    public Node parentSmallestLeftKey(Node root) {
       while(true)
        {
            if(root.left == null)
            {
                return root;
            }
            else
            {
                root = root.left;
            }
        }
    }

    // Η μέθοδος remove(int id) προστίθεται αυτόματα από το σύστημα: ΜΗΝ τη γράψετε και μην σβήσετε την επόμενη γραμμή.
    //@@remove@@

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
    
    private void s2(Node root, ArrayList<Container> order)
    {
        if(root == null)
        {
            return;
        }
        
        if(root.left != null)
        {
            s2(root.left, order);
        }
        
        order.add(root.container);
        
        if(root.right != null)
        {
            s2(root.right, order);
        }
    }

    public ArrayList<Container> inOrder() {
        // Όλα τα κοντέινερ σε αύξουσα σειρά id
        ArrayList<Container> order = new ArrayList<Container>();

        s2(root, order);

        return order;
    }
}