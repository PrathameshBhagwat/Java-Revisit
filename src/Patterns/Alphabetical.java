package Patterns;

/**
 * Alphabet Pattern Collection
 *
 * This class contains various alphabet-based pattern programs
 * commonly asked in coding interviews, college practical exams,
 * and Java programming exercises.
 *
 * Concepts Covered:
 * - Nested Loops
 * - Character Arithmetic
 * - ASCII Values
 * - Pattern Recognition
 * - Symmetry
 *
 * Author: Prathamesh Bhagwat
 */
public class Alphabetical {

    /**
     * Pattern 1: Increasing Alphabet Triangle
     *
     * Example (N = 5):
     *
     * A
     * A B
     * A B C
     * A B C D
     * A B C D E
     */
    public void increasingAlphabetTriangle(int N) {

        for (int row = 0; row < N; row++) {

            for (char ch = 'A'; ch <= 'A' + row; ch++) {
                System.out.print(ch + " ");
            }

            System.out.println();
        }
    }

    /**
     * Pattern 2: Inverted Alphabet Triangle
     *
     * Example (N = 5):
     *
     * A B C D E
     * A B C D
     * A B C
     * A B
     * A
     */
    public void invertedAlphabetTriangle(int N) {

        for (int row = 0; row < N; row++) {

            for (char ch = 'A'; ch <= 'A' + (N - row - 1); ch++) {
                System.out.print(ch + " ");
            }

            System.out.println();
        }
    }

    /**
     * Pattern 3: Repeating Alphabet Triangle
     *
     * Example (N = 5):
     *
     * A
     * B B
     * C C C
     * D D D D
     * E E E E E
     */
    public void repeatingAlphabetTriangle(int N) {

        for (int row = 0; row < N; row++) {

            char currentCharacter = (char) ('A' + row);

            for (int col = 0; col <= row; col++) {
                System.out.print(currentCharacter + " ");
            }

            System.out.println();
        }
    }

    /**
     * Pattern 4: Alphabet Pyramid
     *
     * Example (N = 5):
     *
     *     A
     *    ABA
     *   ABCBA
     *  ABCDCBA
     * ABCDEDCBA
     */
    public void alphabetPyramid(int N) {

        for (int row = 0; row < N; row++) {

            // Print leading spaces
            for (int space = 0; space < N - row - 1; space++) {
                System.out.print(" ");
            }

            char currentCharacter = 'A';
            int breakpoint = (2 * row + 1) / 2;

            // Print pyramid characters
            for (int position = 1; position <= 2 * row + 1; position++) {

                System.out.print(currentCharacter);

                if (position <= breakpoint) {
                    currentCharacter++;
                } else {
                    currentCharacter--;
                }
            }

            System.out.println();
        }
    }

    /**
     * Pattern 5: Reverse Alphabet Triangle
     *
     * Example (N = 5):
     *
     * E
     * D E
     * C D E
     * B C D E
     * A B C D E
     */
    public void reverseAlphabetTriangle(int N) {

        for (int row = 0; row < N; row++) {

            for (char ch = (char) ('A' + N - 1 - row);
                 ch <= (char) ('A' + N - 1);
                 ch++) {

                System.out.print(ch + " ");
            }

            System.out.println();
        }
    }

    /**
     * Driver Method
     */
    public static void main(String[] args) {

        Alphabetical pattern = new Alphabetical();

        int N = 5;

        // Uncomment any pattern to run

        // pattern.increasingAlphabetTriangle(N);
        // pattern.invertedAlphabetTriangle(N);
        // pattern.repeatingAlphabetTriangle(N);
        // pattern.alphabetPyramid(N);
        pattern.reverseAlphabetTriangle(N);
    }
}