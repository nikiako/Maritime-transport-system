import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.stream.Collectors;

public class test {

    // Βοηθητική μέθοδος για να καταγράφει την έξοδο (System.out) κάθε τεστ και να τη συγκρίνει με το Expected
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

        // Κανονικοποίηση αλλαγών γραμμής (\r\n -> \n) για να δουλεύει σε Windows/Linux/Mac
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

    public static void main(String[] args) {
        testContainer();
        testStackBasic();
        testStackPopAndPush();
        testBSTEmpty();
        testBSTInsertAndInOrder();
        testBSTFind();
        testBSTRemove();
    }
}