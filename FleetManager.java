import java.util.HashMap;

class FleetManager {
    // Πεδία (private): graph (PortGraph), ships (HashMap<String, Ship> με κλειδί τον κωδικό του πλοίου)
    private PortGraph graph;
    private HashMap<String, Ship> ships;

    public FleetManager(PortGraph graph) {
        // Δημιουργεί διαχειριστή για το δοσμένο δίκτυο, με κενό μητρώο πλοίων
        this.graph = graph;
        ships = new HashMap<String, Ship>();
    }

    public boolean registerShip(Ship s) {
        // Καταχωρεί το πλοίο. Επιστρέφει false αν υπάρχει ήδη πλοίο με τον ίδιο κωδικό
        if(ships.containsKey(s.getCode()))
        {
            return false;
        }

        ships.put(s.getCode(),s);

        return true;
    }

    public Ship getShip(String code) {
        // Επιστρέφει το πλοίο με τον δοσμένο κωδικό ή null αν δεν υπάρχει
         return ships.get(code);
    }

    private void unloadAt(Ship ship) {
        // Εκφόρτωση στο λιμάνι όπου βρίσκεται το πλοίο: εκφορτώνει τα κοντέινερ που έχουν εκεί προορισμό.
        // Όσα κοντέινερ βρίσκονται από πάνω τους και έχουν άλλον προορισμό μετακινούνται προσωρινά
        // (unloadContainer) και ξαναφορτώνονται (loadContainer) με την ίδια σειρά που ήταν.
        // Εμφανίζει ποια κοντέινερ εκφορτώθηκαν και ποια μετακινήθηκαν προσωρινά.
        String currentPortName = ship.getLocation().getName();
        ArrayList<Container> tempList = new ArrayList<Container>();
        ArrayList<Container> unloadedList = new ArrayList<Container>();
    
        while (ship.cargoCount() > 0) 
        {
            Container c = ship.unloadContainer();
            
            if (c == null) 
            {
                break;
            }
            
            if (c.getDestination().equals(currentPortName)) 
            {
                unloadedList.add(c);
            } 
            else 
            {
                tempList.add(c);
            }
        }
    
        for (int i = tempList.size() - 1; i >= 0; i--) 
        {
            ship.loadContainer(tempList.get(i).getId());
        }
    
        System.out.println("" + currentPortName);
        
        if (unloadedList.isEmpty()) 
        {
            System.out.println("");
        } 
        else 
        {
            System.out.println("");
            
            for (int i = 0; i < unloadedList.size(); i++) 
            {
                System.out.println("" + unloadedList.get(i).toString());
            }
        }
    
        if (!tempList.isEmpty()) 
        {
            System.out.println("");
            
            for (int i = 0; i < tempList.size(); i++) 
            {
                System.out.println("" + tempList.get(i).toString());
            }
        }
    }

    public Route sail(String shipCode, String destination) {
        // 1. Αν δεν υπάρχει το πλοίο: μήνυμα και επιστροφή null.
        // 2. Συντομότερη διαδρομή από το τρέχον λιμάνι του πλοίου μέχρι τον προορισμό (graph.shortestPath).
        //    Αν δεν υπάρχει: μήνυμα, το πλοίο μένει στη θέση του και επιστρέφει null.
        // 3. Για κάθε επόμενο λιμάνι της διαδρομής, με τη σειρά: setLocation και unloadAt.
        // 4. Επιστρέφει τη διαδρομή (Route) που ακολουθήθηκε.
        Ship ship = ships.get(shipCode);
        
        if (ship == null) 
        {
            System.out.println("" + shipCode + "");
            return null;
        }
    
        String startPort = ship.getLocation().getName();
        Route route = graph.shortestPath(startPort, destination);
        
        if (route == null) 
        {
            System.out.println("" + startPort + "" + destination + "");
            return null;
        }
    
        ArrayList<String> routePorts = route.getPorts();
        
        for (int i = 1; i < routePorts.size(); i++) 
        {
            Port nextPort = graph.getPort(routePorts.get(i));
            ship.setLocation(nextPort);
            unloadAt(ship);
        }
    
        return route;
    }
}