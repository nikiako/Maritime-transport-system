import java.util.ArrayList;
import java.util.HashMap;

class PortGraph {
    // Δεν επιτρέπεται πίνακας γειτνίασης.
    // ports: τα λιμάνια με κλειδί το όνομά τους.
    // connections: για κάθε λιμάνι (κλειδί το όνομά του), η λίστα με τις άμεσες συνδέσεις που ξεκινούν από αυτό.
    // ΠΡΟΣΟΧΗ: τα ονόματα ports και connections πρέπει να μείνουν ακριβώς έτσι, γιατί τα χρησιμοποιεί η shortestPath.
    private HashMap<String, Port> ports;
    private HashMap<String, ArrayList<Edge>> connections;

    public PortGraph() {
        // Δημιουργεί άδειο δίκτυο
        ports = new HashMap<String, Port>();
        connections = new HashMap<String, ArrayList<Edge>>();
    }

    public boolean addPort(Port port) {
        // Προσθέτει λιμάνι με κενή λίστα συνδέσεων. Επιστρέφει false αν υπάρχει ήδη λιμάνι με το ίδιο όνομα
        if(ports.containsKey(port.getName()))
        {
            return false;
        }

        ports.put(port.getName(),port);
        connections.put(port.getName(), new ArrayList<Edge>());
        
        return true;
    }

    public Port getPort(String name) {
        // Επιστρέφει το λιμάνι ή null αν δεν υπάρχει
        return ports.get(name);
    }

    public int portCount() {
        // Πλήθος λιμανιών
        return ports.size();
    }

    public Edge findEdge(String a, String b) {
        // Επιστρέφει τη σύνδεση που ξεκινά από το λιμάνι με όνομα a και καταλήγει στο λιμάνι με όνομα b,
        // ή null αν δεν υπάρχει (ή αν λείπει το λιμάνι a). Την επιστρέφει ακόμα κι αν είναι κλειστή
        if (ports.containsKey(a) && ports.containsKey(b)) 
        {
            Port port_a = ports.get(a);
            Port port_b = ports.get(b);
    
            ArrayList<Edge> list = connections.get(a);
    
            for (int i = 0; i < list.size(); i++) 
            {
                if (list.get(i).getFrom() == port_a && list.get(i).getTo() == port_b) 
                {
                    return list.get(i);
                }
            }
        }
    
        return null;
    }

    public boolean addRoute(String a, String b, int time) {
        // Προσθέτει αμφίδρομη σύνδεση: δύο Edge (a→b στη λίστα του a και b→a στη λίστα του b) με τον ίδιο χρόνο.
        // Επιστρέφει false αν λείπει κάποιο λιμάνι, αν a και b είναι το ίδιο λιμάνι, αν time <= 0 ή αν η σύνδεση υπάρχει ήδη
        if(!ports.containsKey(a) || !ports.containsKey(b) || a.equals(b) || time <= 0 || findEdge(a,b) != null)
        {
            return false;
        }

        // 1o Edge
        Edge Ab = new Edge(ports.get(a), ports.get(b), time);
        connections.get(a).add(Ab);

        // 2o Edge
        Edge Ba = new Edge(ports.get(b), ports.get(a), time);
        connections.get(b).add(Ba);

        return true;
    }

    public boolean closeRoute(String a, String b) {
        // Κλείνει και τις δύο Edge της σύνδεσης. Επιστρέφει false αν η σύνδεση δεν υπάρχει
        if(findEdge(a, b) == null || findEdge(b, a) == null)
        {
            return false;
        }

        findEdge(a, b).setClosed(true);
        findEdge(b, a).setClosed(true);
    
        return true;
    }

    public boolean openRoute(String a, String b) {
        // Ανοίγει και τις δύο Edge. Επιστρέφει false αν η σύνδεση δεν υπάρχει
        if(findEdge(a, b) == null || findEdge(b, a) == null)
        {
            return false;
        }

        findEdge(a, b).setClosed(false);
        findEdge(b, a).setClosed(false);
    
        return true;
    }

    public ArrayList<Edge> getRoutes(String portName) {
        // Όλες οι συνδέσεις που ξεκινούν από το λιμάνι (και οι κλειστές), ή null αν το λιμάνι δεν υπάρχει
        return connections.get(portName);
    }

    // Η μέθοδος shortestPath(String from, String to) είναι έτοιμη: προστίθεται αυτόματα από το σύστημα.
    // ΜΗΝ τη γράψετε και μην σβήσετε την επόμενη γραμμή.
    //@@shortestPath@@
}