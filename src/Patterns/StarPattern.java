package Patterns;

/**
 * Star Pattern Collection
 *
 * This class contains different star pattern programs commonly
 * asked in programming interviews and beginner coding exercises.
 *
 * Author: Prathamesh Bhagwat
 */
public class StarPattern {

    /**
     * Pattern 1: Solid Square
     *
     * Example (N = 5):
     * * * * *
     * * * * *
     * * * * *
     * * * * *
     * * * * *
     */
    public void solidSquare(int N) {
        for (int row = 0; row < N; row++) {
            for (int col = 0; col < N; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    /**
     * Pattern 2: Left Half Pyramid
     *
     * Example (N = 5):
     * *
     * * *
     * * * *
     * * * * *
     */
    public void leftHalfPyramid(int N) {
        for (int row = 1; row <= N; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    /**
     * Pattern 3: Inverted Left Half Pyramid
     *
     * Example (N = 5):
     * * * * * *
     * * * * *
     * * * *
     * * *
     * *
     */
    public void invertedHalfPyramid(int N) {
        for (int row = N; row >= 1; row--) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    /**
     * Pattern 4: Full Pyramid
     *
     * Example (N = 5):
     *     *
     *    ***
     *   *****
     *  *******
     * *********
     */
    public void fullPyramid(int N) {
        for (int row = 0; row < N; row++) {

            // Print spaces
            for (int space = 0; space < N - row - 1; space++) {
                System.out.print(" ");
            }

            // Print stars
            for (int star = 0; star < 2 * row + 1; star++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }

    /**
     * Pattern 5: Inverted Full Pyramid
     *
     * Example (N = 5):
     * *********
     *  *******
     *   *****
     *    ***
     *     *
     */
    public void invertedFullPyramid(int N) {

        for (int row = 0; row < N; row++) {

            // Print leading spaces
            for (int space = 0; space < row; space++) {
                System.out.print(" ");
            }

            // Print stars
            for (int star = 0; star < (2 * N - (2 * row + 1)); star++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }

    /**
     * Pattern 6: Diamond Half Pattern
     *
     * Example (N = 5):
     * *
     * * *
     * * * *
     * * * * *
     * * * * * *
     * * * * *
     * * * *
     * * *
     * *
     */
    public void diamondHalfPattern(int N) {

        for (int row = 1; row <= 2 * N - 1; row++) {

            int stars;

            if (row <= N) {
                stars = row;
            } else {
                stars = 2 * N - row;
            }

            for (int col = 1; col <= stars; col++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }

    /**
     * Pattern 7: Hollow Square
     *
     * Example (N = 5):
     * * * * * *
     * *       *
     * *       *
     * *       *
     * * * * * *
     */
    public void hollowSquare(int N) {

        for (int row = 0; row < N; row++) {

            for (int col = 0; col < N; col++) {

                if (row == 0 ||
                        col == 0 ||
                        row == N - 1 ||
                        col == N - 1) {

                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }
    }

    /**
     * Driver Method
     */
    public static void main(String[] args) {

        StarPattern pattern = new StarPattern();

        int N = 5;

        // Uncomment any pattern to run

        // pattern.solidSquare(N);
        // pattern.leftHalfPyramid(N);
        // pattern.invertedHalfPyramid(N);
        // pattern.fullPyramid(N);
        // pattern.invertedFullPyramid(N);
        // pattern.diamondHalfPattern(N);
        pattern.hollowSquare(N);
    }
}