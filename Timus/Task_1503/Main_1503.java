import java.util.*;

public class Main_1503 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        double[] coefficients = new double[n + 1];
        for (int i = 0; i <= n; i++) {
            coefficients[i] = scanner.nextDouble();
        }

        List<Double> roots = new ArrayList<>();

        // Метод Ньютона для поиска корней
        for (double start = -100; start <= 100; start += 0.5) {
            double root = newtonMethod(coefficients, start);

            // Проверяем что это корень
            if (Math.abs(evaluatePolynomial(coefficients, root)) < 1e-6) {
                // Проверяем что это не дубликат
                boolean isDuplicate = false;
                for (Double r : roots) {
                    if (Math.abs(r - root) < 1e-4) {
                        isDuplicate = true;
                        break;
                    }
                }

                if (!isDuplicate) {
                    roots.add(root);
                }
            }
        }

        Collections.sort(roots);

        for (Double root : roots) {
            System.out.printf("%.6f\n", root);
        }
    }

    private static double evaluatePolynomial(double[] coefficients, double x) {
        double result = 0;
        double power = 1;

        for (int i = coefficients.length - 1; i >= 0; i--) {
            result += coefficients[i] * power;
            power *= x;
        }

        return result;
    }

    private static double evaluateDerivative(double[] coefficients, double x) {
        double result = 0;
        double power = 1;

        for (int i = coefficients.length - 2; i >= 0; i--) {
            result += (coefficients.length - 1 - i) * coefficients[i] * power;
            power *= x;
        }

        return result;
    }

    private static double newtonMethod(double[] coefficients, double x) {
        for (int i = 0; i < 100; i++) {
            double f = evaluatePolynomial(coefficients, x);
            double df = evaluateDerivative(coefficients, x);

            if (Math.abs(df) < 1e-10) break;

            double nextX = x - f / df;

            if (Math.abs(nextX - x) < 1e-9) {
                return nextX;
            }

            x = nextX;
        }

        return x;
    }
}
