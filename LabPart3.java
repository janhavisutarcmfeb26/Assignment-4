public class LabPart3 {
    public static void main(String[] args) {
        int n = 5; // Standard height for patterns

        // Q15: Left-Aligned Triangle (Star)
        System.out.println("Q15:");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print("* ");
            System.out.println();
        }

        // Q16: Left-Aligned Triangle (Numbers)
        System.out.println("\nQ16:");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print(j + " ");
            System.out.println();
        }

        // Q17: Left-Aligned Triangle (Repeating Numbers)
        System.out.println("\nQ17:");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print(i + " ");
            System.out.println();
        }

        // Q18: Inverted Left-Aligned Triangle
        System.out.println("\nQ18:");
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) System.out.print("* ");
            System.out.println();
        }

        // Q19: Right-Aligned Triangle
        System.out.println("\nQ19:");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) System.out.print("  ");
            for (int k = 1; k <= i; k++) System.out.print("* ");
            System.out.println();
        }

        // Q20: Pyramid Pattern
        System.out.println("\nQ20:");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) System.out.print(" ");
            for (int k = 1; k <= i; k++) System.out.print("* ");
            System.out.println();
        }

        // Q21: Floyd's Triangle (Continuous Numbers)
        System.out.println("\nQ21:");
        int num = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print(num++ + " ");
            System.out.println();
        }

        // Q22: Square Pattern
        System.out.println("\nQ22:");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) System.out.print("* ");
            System.out.println();
        }

        // Q23: Hollow Square
        System.out.println("\nQ23:");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i == 1 || i == n || j == 1 || j == n) System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }
    }
}
