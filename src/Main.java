import java.util.Scanner;

public class Main {
    // 1
    public static int sumSquares(int n) {
        if (n == 1) return 1;
        return n * n + sumSquares(n - 1);
    }

    // 2
    public static int sumArray(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n - 1] + sumArray(arr, n - 1);
    }

    // 3
    public static int sumN(int n) {
        if (n == 1) return 1;
        return n + sumN(n - 1);
    }

    // 4
    public static int power(int b, int n) {
        if (n == 0) return 1;
        return b * power(b, n - 1);
    }

    public static int powerSum(int b, int n) {
        if (n == 0) return 1;
        return power(b, n) + powerSum(b, n - 1);
    }

    // 5
    public static void reverseNumbers(int n, Scanner sc) {
        if (n == 0) return;

        int x = sc.nextInt();
        reverseNumbers(n - 1, sc);
        System.out.print(x + " ");
    }

    // 6
    public static void reverseStrings(int n, Scanner sc) {
        if (n == 0) return;

        String s = sc.nextLine();
        reverseStrings(n - 1, sc);
        System.out.println(s);
    }

    // 7
    public static void fillTop(int[][] a, int row, int col, int right, int num) {
        if (col > right) return;
        a[row][col] = num;
        fillTop(a, row, col + 1, right, num + 1);
    }

    public static void fillRight(int[][] a, int row, int bottom, int col, int num) {
        if (row > bottom) return;
        a[row][col] = num;
        fillRight(a, row + 1, bottom, col, num + 1);
    }

    public static void fillBottom(int[][] a, int row, int col, int left, int num) {
        if (col < left) return;
        a[row][col] = num;
        fillBottom(a, row, col - 1, left, num + 1);
    }

    public static void fillLeft(int[][] a, int row, int top, int col, int num) {
        if (row < top) return;
        a[row][col] = num;
        fillLeft(a, row - 1, top, col, num + 1);
    }

    public static int spiral(int[][] a, int top, int bottom, int left, int right, int num) {
        if (top > bottom || left > right) return num;

        fillTop(a, top, left, right, num);
        num += (right - left + 1);

        fillRight(a, top + 1, bottom, right, num);
        num += (bottom - top);

        if (top < bottom) {
            fillBottom(a, bottom, right - 1, left, num);
            num += (right - left);
        }

        if (left < right) {
            fillLeft(a, bottom - 1, top + 1, left, num);
            num += (bottom - top - 1);
        }

        return spiral(a, top + 1, bottom - 1, left + 1, right - 1, num);
    }

    public static void printMatrix(int[][] a, int i, int j) {
        if (i == a.length) return;

        if (j == a[i].length) {
            System.out.println();
            printMatrix(a, i + 1, 0);
            return;
        }

        System.out.print(a[i][j] + " ");
        printMatrix(a, i, j + 1);
    }

    // 8
    public static void generate(int n, int k, int[] arr, int index, int value) {
        if (index == n) {
            printArray(arr, 0);
            System.out.println();
            return;
        }

        if (value > k) return;

        arr[index] = value;
        generate(n, k, arr, index + 1, 1);
        generate(n, k, arr, index, value + 1);
    }

    public static void printArray(int[] arr, int i) {
        if (i == arr.length) return;
        System.out.print(arr[i] + " ");
        printArray(arr, i + 1);
    }

    // 9
    public static void permute(String str, int l, int r, int i) {
        if (l == r) {
            System.out.println(str);
            return;
        }

        if (i > r) return;

        str = swap(str, l, i);
        permute(str, l + 1, r, l + 1);
        str = swap(str, l, i);

        permute(str, l, r, i + 1);
    }

    public static String swap(String s, int i, int j) {
        char[] ch = s.toCharArray();
        char temp = ch[i];
        ch[i] = ch[j];
        ch[j] = temp;
        return new String(ch);
    }

    // 10
    public static boolean isPowerOfTwo(int n) {
        if (n == 1) return true;
        if (n <= 0 || n % 2 != 0) return false;
        return isPowerOfTwo(n / 2);
    }

    public static void testPowerOfTwo(int current, int end) {
        if (current > end) return;

        if (isPowerOfTwo(current)) {
            System.out.println(current + " is a power of two");
        } else {
            System.out.println(current + " is not a power of two");
        }

        testPowerOfTwo(current + 1, end);
    }

    // MAIN
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //1
        System.out.println("Task 1:");
        System.out.println(sumSquares(4)); // 30
        System.out.println();

        //2
        System.out.println("Task 2:");
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(sumArray(arr, 5)); // 15
        System.out.println();

        //3
        System.out.println("Task 3:");
        System.out.println(sumN(5)); // 15
        System.out.println();

        //4
        System.out.println("Task 4:");
        System.out.println(powerSum(4, 3)); // 85
        System.out.println();

        //5
        System.out.println("Task 5:");
        System.out.println("Enter n and then n numbers:");
        int n1 = sc.nextInt();
        reverseNumbers(n1, sc);
        System.out.println();
        System.out.println();

        //6
        System.out.println("Task 6:");
        System.out.println("Enter n and then n strings:");
        sc.nextLine(); // clear buffer
        int n2 = Integer.parseInt(sc.nextLine());
        reverseStrings(n2, sc);
        System.out.println();

        //7
        System.out.println("Task 7:");
        int size = 4;
        int[][] matrix = new int[size][size];
        spiral(matrix, 0, size - 1, 0, size - 1, 1);
        printMatrix(matrix, 0, 0);
        System.out.println();

        //8
        System.out.println("Task 8:");
        int[] seq = new int[2];
        generate(2, 3, seq, 0, 1);
        System.out.println();

        //9
        System.out.println("Task 9:");
        permute("ABC", 0, 2, 0);
        System.out.println();

        //10
        System.out.println("Task 10:");
        testPowerOfTwo(0, 32);

        sc.close();
    }
}