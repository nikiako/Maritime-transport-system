import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class test {

    private static void check(String testName, String expected, Runnable testCode) {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream tempOut = new PrintStream(baos);

        System.setOut(tempOut);
        try {
            testCode.run();
        } finally {
            System.out.flush();
            System.setOut(originalOut);
        }

        String got = baos.toString().replace("\r\n", "\n").trim();
        String exp = expected.replace("\r\n", "\n").trim();

        if (exp.equals(got)) {
            System.out.println("[PASS] " + testName);
        } else {
            System.out.println("[FAIL] " + testName);
            System.out.println("--- Expected ---");
            System.out.println(exp);
            System.out.println("--- Got ---");
            System.out.println(got);
            System.out.println("----------------");
        }
    }

    public static void testContainer() {
        String expected =
            "Container{id=7, weight=500, destination=Rhodes}\n" +
            "7 500 Rhodes";

        check("testContainer", expected, () -> {
            Container k = new Container(7, 500, "Rhodes");
            System.out.println(k);
            System.out.println(k.getId() + " " + k.getWeight() + " " + k.getDestination());
        });
    }

    public static void testStackBasic() {
        String expected =
            "true 0 null null\n" +
            "3 3 false\n" +
            "3 3";

        check("testStackBasic", expected, () -> {
            ContainerStack s = new ContainerStack();
            System.out.println(s.isEmpty() + " " + s.size() + " " + s.pop() + " " + s.peek());

            s.push(new Container(1, 10, "A"));
            s.push(new Container(2, 20, "B"));
            s.push(new Container(3, 30, "C"));
            System.out.println(s.peek().getId() + " " + s.size() + " " + s.isEmpty());
            System.out.println(s.peek().getId() + " " + s.size());
        });
    }

    public static void testStackPopAndPush() {
        String expected =
            "4 3 2 1\n" +
            "0 null\n" +
            "9 2\n" +
            "9 1 true";

        check("testStackPopAndPush", expected, () -> {
            ContainerStack s = new ContainerStack();
            for (int i = 1; i <= 4; i++) s.push(new Container(i, i * 10, "P"));
            StringBuilder sb = new StringBuilder();
            while (!s.isEmpty()) sb.append(s.pop().getId()).append(" ");
            System.out.println(sb.toString().trim());
            System.out.println(s.size() + " " + s.pop());
            s.push(new Container(1, 10, "A"));
            s.push(new Container(2, 20, "B"));
            s.pop();
            s.push(new Container(9, 90, "Z"));
            System.out.println(s.peek().getId() + " " + s.size());
            System.out.println(s.pop().getId() + " " + s.pop().getId() + " " + s.isEmpty());
        });
    }

    public static void testBSTEmpty() {
        String expected =
            "true 0 null null\n" +
            "0";

        check("testBSTEmpty", expected, () -> {
            ContainerBST t = new ContainerBST();
            System.out.println(t.isEmpty() + " " + t.size() + " " + t.find(5) + " " + t.remove(5));
            System.out.println(t.inOrder().size());
        });
    }

    public static void testBSTInsertAndInOrder() {
        String expected =
            "9 false\n" +
            "20 30 35 40 50 60 65 70 80";

        check("testBSTInsertAndInOrder", expected, () -> {
            int[] keys = {50, 30, 70, 20, 40, 60, 80, 35, 65};
            ContainerBST t = new ContainerBST();
            for (int k : keys) t.insert(new Container(k, k * 10, "P" + k));
            System.out.println(t.size() + " " + t.isEmpty());
            System.out.println(t.inOrder().stream().map(c -> String.valueOf(c.getId())).collect(Collectors.joining(" ")));
        });
    }

    public static void testBSTFind() {
        String expected =
            "Container{id=65, weight=650, destination=P65}\n" +
            "null\n" +
            "P50";

        check("testBSTFind", expected, () -> {
            int[] keys = {50, 30, 70, 20, 40, 60, 80, 35, 65};
            ContainerBST t = new ContainerBST();
            for (int k : keys) t.insert(new Container(k, k * 10, "P" + k));
            System.out.println(t.find(65));
            System.out.println(t.find(66));
            System.out.println(t.find(50).getDestination());
        });
    }

    public static void testBSTRemove() {
        String expected =
            "30\n" +
            "20 35 40 50 60 65 70 80\n" +
            "8\n" +
            "70\n" +
            "20 35 40 50 60 65 80\n" +
            "7";

        check("testBSTRemove", expected, () -> {
            int[] keys = {50, 30, 70, 20, 40, 60, 80, 35, 65};
            ContainerBST t = new ContainerBST();
            for (int k : keys) t.insert(new Container(k, k * 10, "P" + k));
            System.out.println(t.remove(30).getId());
            System.out.println(t.inOrder().stream().map(c -> String.valueOf(c.getId())).collect(Collectors.joining(" ")));
            System.out.println(t.size());
            System.out.println(t.remove(70).getId());
            System.out.println(t.inOrder().stream().map(c -> String.valueOf(c.getId())).collect(Collectors.joining(" ")));
            System.out.println(t.size());
        });
    }

    public static void testPortBasic() {
        String expected =
            "Rhodes false 0\n" +
            "true\n" +
            "false\n" +
            "true\n" +
            "false\n" +
            "1\n" +
            "Container{id=7, weight=500, destination=Kos}\n" +
            "null";

        check("testPortBasic", expected, () -> {
            Port p = new Port("Rhodes");
            System.out.println(p.getName() + " " + p.isClosed() + " " + p.containerCount());
            p.setClosed(true);
            System.out.println(p.isClosed());
            p.setClosed(false);
            System.out.println(p.isClosed());
            System.out.println(p.addContainer(new Container(7, 500, "Kos")));
            System.out.println(p.addContainer(new Container(7, 900, "Crete")));
            System.out.println(p.containerCount());
            System.out.println(p.findContainer(7));
            System.out.println(p.findContainer(8));
        });
    }

    public static void testPortRemove() {
        String expected =
            "Container{id=1, weight=10, destination=A}\n" +
            "null\n" +
            "1 null 2";

        check("testPortRemove", expected, () -> {
            Port p = new Port("Rhodes");
            p.addContainer(new Container(1, 10, "A"));
            p.addContainer(new Container(2, 20, "B"));
            System.out.println(p.removeContainer(1));
            System.out.println(p.removeContainer(1));
            System.out.println(p.containerCount() + " " + p.findContainer(1) + " " + p.findContainer(2).getId());
        });
    }

    public static void testPortListContainers() {
        String expected =
            "20 30 40 50 60 70 80\n" +
            "0";

        check("testPortListContainers", expected, () -> {
            Port p = new Port("Rhodes");
            int[] ids = {50, 30, 70, 20, 40, 60, 80};
            for (int id : ids) p.addContainer(new Container(id, id, "X"));
            StringBuilder sb = new StringBuilder();
            for (Container c : p.listContainers()) sb.append(c.getId()).append(" ");
            System.out.println(sb.toString().trim());
            System.out.println(new Port("Empty").listContainers().size());
        });
    }

    public static void testShipLoad() {
        String expected =
            "false\n" +
            "true\n" +
            "false\n" +
            "1 400 1\n" +
            "Container{id=2, weight=300, destination=B}\n" +
            "false\n" +
            "Container{id=2, weight=300, destination=B}\n" +
            "400\n" +
            "false\n" +
            "1 2";

        check("testShipLoad", expected, () -> {
            Port p = new Port("Rhodes");
            Ship s = new Ship("S1", "Aegean", 500, p);
            p.addContainer(new Container(1, 400, "A"));
            p.addContainer(new Container(2, 300, "B"));
            System.out.println(s.loadContainer(99));
            System.out.println(s.loadContainer(1));
            System.out.println(s.loadContainer(2));
            System.out.println(s.cargoCount() + " " + s.getCurrentWeight() + " " + p.containerCount());
            System.out.println(p.findContainer(2));
            p.setClosed(true);
            System.out.println(s.loadContainer(2));
            System.out.println(p.findContainer(2));

            p.addContainer(new Container(3, 1, "C"));
            System.out.println(s.getCurrentWeight());
            System.out.println(s.loadContainer(3));
            System.out.println(s.cargoCount() + " " + p.containerCount());
        });
    }

    public static void testShipUnload() {
        String expected =
            "null\n" +
            "Container{id=2, weight=200, destination=B}\n" +
            "1 100 1\n" +
            "Container{id=2, weight=200, destination=B}\n" +
            "Container{id=1, weight=100, destination=A}\n" +
            "null\n" +
            "0 2";

        check("testShipUnload", expected, () -> {
            Port p = new Port("Rhodes");
            Ship s = new Ship("S1", "Aegean", 1000, p);
            System.out.println(s.unloadContainer());
            p.addContainer(new Container(1, 100, "A"));
            p.addContainer(new Container(2, 200, "B"));
            s.loadContainer(1); s.loadContainer(2);
            System.out.println(s.unloadContainer());
            System.out.println(s.cargoCount() + " " + s.getCurrentWeight() + " " + p.containerCount());
            System.out.println(p.findContainer(2));
            System.out.println(s.unloadContainer());
            System.out.println(s.unloadContainer());
            System.out.println(s.getCurrentWeight() + " " + p.containerCount());
        });
    }

    public static void testShipSetLocation() {
        String expected =
            "B\n" +
            "Container{id=1, weight=100, destination=B}\n" +
            "0 1";

        check("testShipSetLocation", expected, () -> {
            Port a = new Port("A"), b = new Port("B");
            Ship s = new Ship("S1", "Aegean", 1000, a);
            a.addContainer(new Container(1, 100, "B"));
            s.loadContainer(1);
            s.setLocation(b);
            System.out.println(s.getLocation().getName());
            System.out.println(s.unloadContainer());
            System.out.println(a.containerCount() + " " + b.containerCount());
        });
    }

    public static void testMinHeap() {
        String expected = "10:3 20:1 30:5 40:6 50:0 60:4 70:7 80:2";

        check("testMinHeap", expected, () -> {
            MinHeap h = new MinHeap();
            int[] d = {50, 20, 80, 10, 60, 30, 40, 70};
            for (int i = 0; i < d.length; i++) h.add(i, d[i]);
            StringBuilder sb = new StringBuilder();
            while (!h.isEmpty()) {
                HeapEntry e = h.remove();
                sb.append(e.getDist()).append(":").append(e.getNode()).append(" ");
            }
            System.out.println(sb.toString().trim());
        });
    }

    public static void testEdgeAndRoute() {
        String expected =
            "Φολέγανδρος Σίφνος 3 false\n" +
            "true\n" +
            "false\n" +
            "[Φολέγανδρος, Κίμωλος, Σίφνος] 7";

        check("testEdgeAndRoute", expected, () -> {
            Port a = new Port("Φολέγανδρος"), b = new Port("Σίφνος");
            Edge e = new Edge(a, b, 3);
            System.out.println(e.getFrom().getName() + " " + e.getTo().getName() + " " + e.getTime() + " " + e.isClosed());
            e.setClosed(true);
            System.out.println(e.isClosed());
            e.setClosed(false);
            System.out.println(e.isClosed());
            ArrayList<String> p = new ArrayList<>();
            p.add("Φολέγανδρος"); p.add("Κίμωλος"); p.add("Σίφνος");
            Route r = new Route(p, 7);
            System.out.println(r.getPorts() + " " + r.getTotalTime());
        });
    }

    public static void testPortGraphBasic() {
        String expected =
            "true true false\n" +
            "2 Piraeus null\n" +
            "true\n" +
            "false false\n" +
            "false false false\n" +
            "1 1 null\n" +
            "4 Piraeus\n" +
            "null null\n" +
            "Piraeus Syros";

        check("testPortGraphBasic", expected, () -> {
            PortGraph g = new PortGraph();
            System.out.println(g.addPort(new Port("Piraeus")) + " " + g.addPort(new Port("Syros")) + " " + g.addPort(new Port("Piraeus")));
            System.out.println(g.portCount() + " " + g.getPort("Piraeus").getName() + " " + g.getPort("Chania"));
            System.out.println(g.addRoute("Piraeus", "Syros", 4));
            System.out.println(g.addRoute("Piraeus", "Syros", 9) + " " + g.addRoute("Syros", "Piraeus", 9));
            System.out.println(g.addRoute("Piraeus", "Piraeus", 3) + " " + g.addRoute("Piraeus", "Chania", 3) + " " + g.addRoute("Piraeus", "Syros", 0));
            System.out.println(g.getRoutes("Piraeus").size() + " " + g.getRoutes("Syros").size() + " " + g.getRoutes("Chania"));
            System.out.println(g.findEdge("Piraeus", "Syros").getTime() + " " + g.findEdge("Syros", "Piraeus").getTo().getName());
            System.out.println(g.findEdge("Piraeus", "Chania") + " " + g.findEdge("Chania", "Piraeus"));
            System.out.println(g.getRoutes("Piraeus").get(0).getFrom().getName() + " " + g.getRoutes("Piraeus").get(0).getTo().getName());
        });
    }

    public static void testPortGraphShortestPath() {
        String expected =
            "[Piraeus, Paros, Syros, Naxos, Heraklion] 10\n" +
            "true false\n" +
            "true true\n" +
            "4\n" +
            "[Piraeus, Syros, Naxos, Heraklion] 11\n" +
            "true false\n" +
            "[Piraeus, Paros, Syros, Naxos, Heraklion] 10\n" +
            "[Piraeus] 0";

        check("testPortGraphShortestPath", expected, () -> {
            PortGraph g = new PortGraph();
            for (String n : new String[]{"Piraeus", "Syros", "Paros", "Naxos", "Heraklion"}) g.addPort(new Port(n));
            g.addRoute("Piraeus", "Syros", 4); g.addRoute("Piraeus", "Paros", 2); g.addRoute("Paros", "Syros", 1);
            g.addRoute("Syros", "Naxos", 5); g.addRoute("Paros", "Naxos", 8); g.addRoute("Paros", "Heraklion", 10); g.addRoute("Naxos", "Heraklion", 2);
            Route r = g.shortestPath("Piraeus", "Heraklion");
            System.out.println(r.getPorts() + " " + r.getTotalTime());
            System.out.println(g.closeRoute("Paros", "Syros") + " " + g.closeRoute("Piraeus", "Heraklion"));
            System.out.println(g.findEdge("Paros", "Syros").isClosed() + " " + g.findEdge("Syros", "Paros").isClosed());
            System.out.println(g.getRoutes("Paros").size());
            r = g.shortestPath("Piraeus", "Heraklion");
            System.out.println(r.getPorts() + " " + r.getTotalTime());
            System.out.println(g.openRoute("Syros", "Paros") + " " + g.openRoute("Piraeus", "Heraklion"));
            r = g.shortestPath("Piraeus", "Heraklion");
            System.out.println(r.getPorts() + " " + r.getTotalTime());
            System.out.println(g.shortestPath("Piraeus", "Piraeus").getPorts() + " " + g.shortestPath("Piraeus", "Piraeus").getTotalTime());
        });
    }

    public static void testFleetManager() {
        String expected =
            "true false true null null\n" +
            "[Piraeus, Paros, Syros, Naxos, Heraklion] 10\n" +
            "Heraklion 0 0\n" +
            "0 1 1 1\n" +
            "null Heraklion\n" +
            "[Heraklion, Naxos, Syros, Paros, Piraeus] 10 Piraeus";

        check("testFleetManager", expected, () -> {
            PortGraph g = new PortGraph();
            for (String n : new String[]{"Piraeus", "Syros", "Paros", "Naxos", "Heraklion"}) g.addPort(new Port(n));
            g.addRoute("Piraeus", "Syros", 4); g.addRoute("Piraeus", "Paros", 2); g.addRoute("Paros", "Syros", 1);
            g.addRoute("Syros", "Naxos", 5); g.addRoute("Paros", "Naxos", 8); g.addRoute("Paros", "Heraklion", 10); g.addRoute("Naxos", "Heraklion", 2);
            PrintStream saved = System.out;
            System.setOut(new PrintStream(new ByteArrayOutputStream()));
            Port a = g.getPort("Piraeus");
            Ship s = new Ship("S1", "Aegean", 1000, a);
            a.addContainer(new Container(1, 100, "Heraklion"));
            a.addContainer(new Container(2, 100, "Syros"));
            a.addContainer(new Container(3, 100, "Naxos"));
            s.loadContainer(1); s.loadContainer(2); s.loadContainer(3);
            FleetManager fm = new FleetManager(g);
            boolean first = fm.registerShip(s);
            boolean second = fm.registerShip(s);
            Route none = fm.sail("ZZ", "Syros");
            Route r = fm.sail("S1", "Heraklion");
            System.setOut(saved);
            System.out.println(first + " " + second + " " + (fm.getShip("S1") == s) + " " + fm.getShip("ZZ") + " " + none);
            System.out.println(r.getPorts() + " " + r.getTotalTime());
            System.out.println(s.getLocation().getName() + " " + s.cargoCount() + " " + s.getCurrentWeight());
            System.out.println(g.getPort("Paros").containerCount() + " " + g.getPort("Syros").containerCount() + " " + g.getPort("Naxos").containerCount() + " " + g.getPort("Heraklion").containerCount());
            g.closeRoute("Naxos", "Heraklion"); g.closeRoute("Paros", "Heraklion");
            Route stuck = null, back = null;
            System.setOut(new PrintStream(new ByteArrayOutputStream()));
            stuck = fm.sail("S1", "Piraeus");
            System.setOut(saved);
            System.out.println(stuck + " " + s.getLocation().getName());
            g.openRoute("Naxos", "Heraklion");
            System.setOut(new PrintStream(new ByteArrayOutputStream()));
            back = fm.sail("S1", "Piraeus");
            System.setOut(saved);
            System.out.println(back.getPorts() + " " + back.getTotalTime() + " " + s.getLocation().getName());
        });
    }

    public static void main(String[] args) {
        testContainer();
        testStackBasic();
        testStackPopAndPush();
        testBSTEmpty();
        testBSTInsertAndInOrder();
        testBSTFind();
        testBSTRemove();
        testPortBasic();
        testPortRemove();
        testPortListContainers();
        testShipLoad();
        testShipUnload();
        testShipSetLocation();
        testMinHeap();
        testEdgeAndRoute();
        testPortGraphBasic();
        testPortGraphShortestPath();
        testFleetManager();
    }
}