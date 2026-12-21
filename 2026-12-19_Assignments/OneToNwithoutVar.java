import java.util.stream.IntStream;

public class OneToNwithoutVar {
    static void main(String[] args) {
        int n = 20;
        IntStream.rangeClosed(1, n).forEach(System.out::println);
    }
}
