import java.util.Scanner;
import model.OpdToken;
import service.TokenSequence;
import service.OpdDesk;

/** Entry point: assigns a sequential token to each patient. */
public class OpdTokenGenerator {
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--test")) { Tests.run(); return; }
        OpdDesk desk = new OpdDesk(new TokenSequence());
        Scanner in = new Scanner(System.in);
        System.out.println("Enter patient names, blank line to stop.");
        while (in.hasNextLine()) {
            String name = in.nextLine();
            if (name.isBlank()) break;
            OpdToken token = desk.register(name);
            System.out.println("Token " + token.number() + " -> " + token.patientName());
        }
    }
}
