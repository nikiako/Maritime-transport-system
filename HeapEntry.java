class HeapEntry {
    // Πεδία (private final): node (αριθμός του λιμανιού), dist (χρόνος από την αφετηρία, όπως τον γνωρίζουμε εκείνη τη στιγμή)
    // Σημείωση: εδώ δηλώνονται χωρίς final για να κάνει compile το κενό σώμα. Στη δική σας λύση πρέπει να είναι final.
    private int node;
    private int dist;

    public HeapEntry(int node, int dist) {
        this.node = node;
        this.dist = dist;
    }

    public int getNode() {
        // Επιστρέφει το node
        return node;
    }

    public int getDist() {
        // Επιστρέφει το dist
        return dist;
    }
}