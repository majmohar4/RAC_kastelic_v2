import java.util.*;

class Izjema03Liho extends Exception {
    public Izjema03Liho(String msg) {
        super(msg);
    }
}

class Izjema03Sodo extends RuntimeException {
    public Izjema03Sodo(String msg) {
        super(msg);
    }
}

class Naloga05 {

    public void izpisi100() throws Izjema03Liho {
        int start = 7 + (int)(Math.random() * (49 - 7 + 1));

        int current = start;
        for (int i = 0; i < 100; i++) {
            System.out.println(current);
            current++;
        }

        int last = current - 1;

        if (last % 2 != 0) {
            throw new Izjema03Liho("Zadnje število je liho: " + last);
        } else {
            throw new Izjema03Sodo("Zadnje število je sodo: " + last);
        }
    }
}

public class Naloga04 {
    public static void main(String[] args) {
        Naloga05 n = new Naloga05();

        try {
            n.izpisi100();
        } catch (Izjema03Liho e) {
            System.out.println("Ujeta managed izjema: " + e.getMessage());
        } 
    }
}
