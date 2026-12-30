class Container {
    // Πεδία (private): id, weight, destination
    private int id;
    private int weight;
    private String destination;

    public Container(int id, int weight, String destination) {
        this.id = id;
        this.weight = weight;
        this.destination = destination;
    }

    public int getId() {
        return id;
    }

    public int getWeight() {
         return weight;
    }

    public String getDestination() {
        return destination;
    }

    public String toString() {
        // Επιστρέφει ακριβώς: Container{id=7, weight=500, destination=Rhodes}
        
        return "Container{id=" + id + ", weight=" + weight + ", destination=" + destination + "}";
    }
}