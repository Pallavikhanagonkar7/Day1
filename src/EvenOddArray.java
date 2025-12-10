public class EvenOddArray {

    public static void main(String[] args) {

        int[] arr = {10, 5, 8, 13, 20, 7, 6};

        System.out.println("Even Numbers:");
        for (int num : arr) {
            if (num % 2 == 0) {
                System.out.println(num);
            }
        }

        System.out.println("\nOdd Numbers:");
        for (int num : arr) {
            if (num % 2 != 0) {
                System.out.println(num);
            }
        }
    }
}
