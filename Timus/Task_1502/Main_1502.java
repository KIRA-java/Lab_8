public class Main_1502 {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int n = scanner.nextInt();

        // Формула для суммы всех точек на всех костях домино от 0 до n
        // Сумма = (n+1)(n+2)(2n+3)/6

        long result = (long)(n + 1) * (n + 2) * (2L * n + 3) / 6;

        System.out.println(result);
    }
}
