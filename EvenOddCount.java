public class EvenOddCount {
    public static void main(String[] args) {
        int[] numbers = {45, 67, 84, 72, 321, 45, 74};
        int even = 0, odd = 0;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        System.out.println("Even numbers = " + even);
        System.out.println("Odd numbers = " + odd);
    }
}