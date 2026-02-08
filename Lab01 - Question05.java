public class Calculator {

    // Adds two integers and returns the result
    public int add(int a, int b) {
        return a + b;
    }

    // Multiplies two integers and returns the result
    public int multiply(int a, int b) {
        return a * b;
    }

    // Squares an integer by multiplying it by itself
    public int square(int n) {
        return n * n;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // Expression 1: (3 * 4 + 5 * 7)^2
        int part1 = calc.multiply(3, 4);      // 12
        int part2 = calc.multiply(5, 7);      // 35
        int sum1 = calc.add(part1, part2);    // 47
        int result1 = calc.square(sum1);      // 2209

        // Expression 2: (4 + 7)^2 + (8 + 3)^2
        int term1 = calc.square(calc.add(4, 7)); // (11)^2 = 121
        int term2 = calc.square(calc.add(8, 3)); // (11)^2 = 121
        int result2 = calc.add(term1, term2);    // 242

        // Output Results
        System.out.println("Result of (3 * 4 + 5 * 7)^2: " + result1);
        System.out.println("Result of (4 + 7)^2 + (8 + 3)^2: " + result2);
    }
}