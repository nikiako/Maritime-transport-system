class Ship {
    // Πεδία (private): code, name, maxWeight, currentWeight (αρχικά 0), cargo (ContainerStack), location (Port)
    private String code;
    private String name;
    private int maxWeight;
    private int currentWeight;
    private ContainerStack cargo;
    private Port location;

    public Ship(String code, String name, int maxWeight, Port location) {
        // Constructor, με άδειο φορτίο
        this.code = code;
        this.name = name;
        this.maxWeight = maxWeight;
        this.location = location;
        
        this.currentWeight = 0;
        this.cargo = new ContainerStack();
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getMaxWeight() {
        return maxWeight;
    }

    public int getCurrentWeight() {
        return currentWeight;
    }

    public Port getLocation() {
        return location;
    }

    public void setLocation(Port location) {
        // Αλλαγή θέσης
        this.location = location;
    }

    public boolean loadContainer(int id) {
        // Αφαιρεί από την αποθήκη του λιμανιού το κοντέινερ με το δοσμένο id και το φορτώνει στη στοίβα cargo.
        // Επιστρέφει false και δεν αλλάζει τίποτα όταν: το λιμάνι είναι κλειστό,
        // το κοντέινερ δεν υπάρχει στο λιμάνι, ή το νέο βάρος θα ξεπερνούσε το maxWeight.
        Container find = location.findContainer(id);
        
        if(find == null || location.isClosed())
        {
            return false;
        }
        else
        {
            if(currentWeight + find.getWeight() <= maxWeight)
            {
                cargo.push(find);
                location.removeContainer(id);
                currentWeight += find.getWeight();
                return true;
            }
            else
            {
                return false;
            }
            
        }
    }

    public Container unloadContainer() {
        // Αφαιρεί από τη στοίβα cargo το κοντέινερ της κορυφής και το προσθέτει στην αποθήκη του λιμανιού.
        // Επιστρέφει το κοντέινερ ή null αν το φορτίο είναι άδειο ή αν είναι κλειστό το λιμάνι
        if(location.isClosed() || cargo.isEmpty())
        {
            return null;
        }
        else
        {
            location.addContainer(cargo.peek());
            currentWeight -= cargo.peek().getWeight();
            return cargo.pop();
        }
    }

    public int cargoCount() {
        // Πλήθος κοντέινερ στο πλοίο
        return cargo.size();
    }
}