class Edge {
    // Πεδία (private): from, to, time (ώρες, θετικός ακέραιος), closed (false = ανοιχτή, αρχική τιμή)
    private Port from;
    private Port to;
    private int time;
    private boolean closed;

    public Edge(Port from, Port to, int time) {
        // Κατασκευαστής, η σύνδεση ξεκινά ανοιχτή
        this.from = from;
        this.to = to;
        this.time = time;
        closed = false;
    }

    public Port getFrom() {
        // Επιστρέφει το λιμάνι αφετηρίας
        return from;
    }

    public Port getTo() {
        // Επιστρέφει το λιμάνι προορισμού
         return to;
    }

    public int getTime() {
        // Επιστρέφει τον χρόνο ταξιδιού
        return time;
    }

    public boolean isClosed() {
        // Επιστρέφει την τιμή του closed
        return closed;
    }

    public void setClosed(boolean closed) {
        // Ανοίγει ή κλείνει τη σύνδεση
        this.closed = closed;
    }
}