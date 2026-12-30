import java.util.ArrayList;

class Route {
    // Πεδία (private final): ports (τα ονόματα των λιμανιών με τη σειρά, από την αφετηρία μέχρι τον προορισμό,
    // και τα δύο συμπεριλαμβάνονται), totalTime (συνολικός χρόνος σε ώρες)
    // Σημείωση: εδώ δηλώνονται χωρίς final για να κάνει compile το κενό σώμα. Στη δική σας λύση πρέπει να είναι final.
    // Δεν υπάρχουν setters.
    private final ArrayList<String> ports;
    private final int totalTime;

    public Route(ArrayList<String> ports, int totalTime) {
        // Κατασκευαστής
        this.ports = ports;
        this.totalTime = totalTime;
    }

    public ArrayList<String> getPorts() {
        // Επιστρέφει τη λίστα των λιμανιών της διαδρομής
        return ports;
    }

    public int getTotalTime() {
        // Επιστρέφει τον συνολικό χρόνο
        return totalTime;
    }
}