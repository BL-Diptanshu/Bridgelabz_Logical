public class FactorialRecursive {
    public static void main(String[] args) {
        int number = 5;
        System.out.println("Factorial of " + number + " is: " + factorial(number));
    }

    public static long factorial(int n) {
        if (n <= 1) { // Base case
            return 1;
        }
        return n * factorial(n - 1); // Recursive call
    }
}