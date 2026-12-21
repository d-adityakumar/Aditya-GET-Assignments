public class TokenGenerator {
    // variable to track the current token number
    private int currentNumber = 0;

    // generates the next token in O(1) time
    public String getToken() {
        currentNumber++;
        return "Token-" + currentNumber;
    }

    // check the latest generated number without incrementing in O(1) time
    public int getCurrentCount() {
        return currentNumber;
    }

    public static void main(String[] args) {
        TokenGenerator generator = new TokenGenerator();
        // generating tokens
        System.out.println(generator.getToken()); // Token-1
        System.out.println(generator.getToken()); // Token-2
        System.out.println(generator.getToken()); // Token-3
    }
}
