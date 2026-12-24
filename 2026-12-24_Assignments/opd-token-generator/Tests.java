import service.TokenSequence;
import service.OpdDesk;

class Tests {
    static void run() {
        OpdDesk desk = new OpdDesk(new TokenSequence());
        check("first token is 1", desk.register("Asha").number() == 1);
        check("second token is 2", desk.register("Ravi").number() == 2);
        boolean rejected = false;
        try { desk.register(" "); } catch (IllegalArgumentException e) { rejected = true; }
        check("blank name rejected", rejected);
        check("rejected input uses no token", desk.register("Meena").number() == 3);
    }

    private static void check(String name, boolean passed) {
        System.out.println((passed ? "PASS " : "FAIL ") + name);
        if (!passed) System.exit(1);
    }
}
