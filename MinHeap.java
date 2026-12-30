import java.util.ArrayList;

class MinHeap {
    // data: τα στοιχεία του σωρού κατά επίπεδα. Ο γονέας του στοιχείου i βρίσκεται στη θέση (i-1)/2
    // και τα παιδιά του στις 2i+1 και 2i+2. Ταξινόμηση με βάση το dist: στη ρίζα το μικρότερο.
    // Απαγορεύεται η java.util.PriorityQueue.
    private ArrayList<HeapEntry> data;

    public MinHeap() {
        // Δημιουργεί άδειο σωρό
        data = new ArrayList<HeapEntry>();
    }

    public void add(int node, int dist) {
        // Δημιουργεί HeapEntry με τα δοσμένα στοιχεία, το προσθέτει στον σωρό
        // και αποκαθιστά την ιδιότητα του σωρού ανεβάζοντάς το προς τη ρίζα
        HeapEntry newEntry = new HeapEntry(node, dist);

        int i = data.size();
        
        data.add(newEntry);

        while(true)
        {
            HeapEntry parent = data.get((i-1)/2);

            if(parent.getDist() < dist)
            {
                break;
            }
            else
            {
                //Swap
                HeapEntry temp = parent;
                data.set((i-1)/2, newEntry);
                data.set(i, temp);

                i = (i-1)/2;

                if(i <= 0)
                    break;
            }
        }
    }

    public HeapEntry remove() {
        // Αφαιρεί και επιστρέφει το στοιχείο με τη μικρότερη απόσταση, ή null αν ο σωρός είναι άδειος.
        // Μετά την αφαίρεση ο τελευταίος κόμβος μπαίνει στη ρίζα και κατεβαίνει στη σωστή θέση

        if (data.isEmpty()) {
            return null;
        }
    
        HeapEntry retu = data.get(0);
    
        HeapEntry last = data.remove(data.size() - 1);
    
        if (data.isEmpty()) {
            return retu;
        }
    
        data.set(0, last);
    
        int i = 0;
    
        while (true) {
    
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int smallest = i;
    
            if (left < data.size() &&
                data.get(left).getDist() < data.get(smallest).getDist()) {
                smallest = left;
            }
    
            if (right < data.size() &&
                data.get(right).getDist() < data.get(smallest).getDist()) {
                smallest = right;
            }
    
            if (smallest == i) {
                break;
            }
    
            HeapEntry temp = data.get(i);
            data.set(i, data.get(smallest));
            data.set(smallest, temp);
    
            i = smallest;
        }
    
        return retu;
    
        }

    public boolean isEmpty() {
        return data.isEmpty();
    }
}