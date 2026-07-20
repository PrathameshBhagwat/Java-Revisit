package Patterns;

/**
 * Numeric Pattern Collection
 *
 * This class contains commonly asked number pattern programs
 * used in Java fundamentals, coding interviews, and placement preparation.
 *
 * Concepts Covered:
 * - Nested Loops
 * - Number Manipulation
 * - Pattern Recognition
 * - Conditional Logic
 *
 * Author: Prathamesh Bhagwat
 */
public class Numeric {

    /**
     * Pattern 1: Increasing Number Triangle
     *
     * Example (N = 5):
     * 1
     * 1 2
     * 1 2 3
     * 1 2 3 4
     * 1 2 3 4 5
     */
    public void increasingNumberTriangle(int N) {

        for (int row = 1; row <= N; row++) {

            for (int col = 1; col <= row; col++) {
                System.out.print(col + " ");
            }

            System.out.println();
        }
    }

    /**
     * Pattern 2: Repeating Row Number Triangle
     *
     * Example (N = 5):
     * 1
     * 2 2
     * 3 3 3
     * 4 4 4 4
     * 5 5 5 5 5
     */
    public void repeatingRowNumberTriangle(int N) {

        for (int row = 1; row <= N; row++) {

            for (int col = 1; col <= row; col++) {
                System.out.print(row + " ");
            }

            System.out.println();
        }
    }

    /**
     * Pattern 3: Inverted Number Triangle
     *
     * Example (N = 5):
     * 12345
     * 1234
     * 123
     * 12
     * 1
     */
    public void invertedNumberTriangle(int N) {

        for (int row = N; row >= 1; row--) {

            for (int col = 1; col <= row; col++) {
                System.out.print(col);
            }

            System.out.println();
        }
    }

    /**
     * Pattern 4: Binary Triangle Pattern
     *
     * Example (N = 5):
     * 1
     * 0 1
     * 1 0 1
     * 0 1 0 1
     * 1 0 1 0 1
     */
    public void binaryTrianglePattern(int N) {

        for (int row = 0; row < N; row++) {

            int value;

            if (row % 2 == 0) {
                value = 1;
            } else {
                value = 0;
            }

            for (int col = 0; col <= row; col++) {

                System.out.print(value + " ");

                value = 1 - value;
            }

            System.out.println();
        }
    }

    /**
     * Pattern 5: Number Crown Pattern
     *
     * Example (N = 4):
     *
     * 1             1
     * 1 2         2 1
     * 1 2 3     3 2 1
     * 1 2 3 4 4 3 2 1
     */
    public void numberCrownPattern(int N) {

        int spaces = 2 * (N - 1);

        for (int row = 1; row <= N; row++) {

            // Left Numbers
            for (int col = 1; col <= row; col++) {
                System.out.print(col + " ");
            }

            // Middle Spaces
            for (int space = 1; space <= spaces; space++) {
                System.out.print("  ");
            }

            // Right Numbers
            for (int col = row; col >= 1; col--) {
                System.out.print(col + " ");
            }

            System.out.println();

            spaces -= 2;
        }
    }

    /**
     * Pattern 6: Floyd's Triangle
     *
     * Example (N = 5):
     *
     * 1
     * 2 3
     * 4 5 6
     * 7 8 9 10
     * 11 12 13 14 15
     */
    public void floydsTriangle(int N) {

        int number = 1;

        for (int row = 1; row <= N; row++) {

            for (int col = 1; col <= row; col++) {

                System.out.print(number + " ");
                number++;
            }

            System.out.println();
        }
    }

    /**
     * Pattern 7: Concentric Square Pattern
     *
     * Example (N = 4):
     *
     * 4 4 4 4 4 4 4
     * 4 3 3 3 3 3 4
     * 4 3 2 2 2 3 4
     * 4 3 2 1 2 3 4
     * 4 3 2 2 2 3 4
     * 4 3 3 3 3 3 4
     * 4 4 4 4 4 4 4
     */
    public void concentricSquarePattern(int N) {

        for (int row = 0; row < 2 * N - 1; row++) {

            for (int col = 0; col < 2 * N - 1; col++) {

                int top = row;
                int left = col;
                int right = (2 * N - 2) - col;
                int bottom = (2 * N - 2) - row;

                int minDistance = Math.min(
                        Math.min(top, bottom),
                        Math.min(left, right)
                );

                System.out.print((N - minDistance) + " ");
            }

            System.out.println();
        }
    }

    /**
     * Driver Method
     */
    public static void main(String[] args) {

        Numeric pattern = new Numeric();

        int N = 5;

        // Uncomment any pattern to run

        // pattern.increasingNumberTriangle(N);
        // pattern.repeatingRowNumberTriangle(N);
        // pattern.invertedNumberTriangle(N);
        // pattern.binaryTrianglePattern(N);
        // pattern.numberCrownPattern(N);
        // pattern.floydsTriangle(N);
         pattern.concentricSquarePattern(4);
    }
}