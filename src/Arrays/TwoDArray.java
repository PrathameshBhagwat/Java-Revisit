package Arrays;

public class TwoDArray {
    public static void main(String[] args) {
        // 2D Array ची निर्मिती (3 Rows, 4 Columns)
        int[][] matrix = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 0, 1, 2}
        };

        // matrix.length म्हणजे एकूण Rows (इथे ३ आहे)
        for (int i = 0; i < matrix.length; i++) {

            // matrix[i].length म्हणजे i क्रमांकाच्या Row मधील एकूण Columns (इथे ४ आहे)
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " "); // एका ओळीत घटक प्रिंट करा
            }
            System.out.println(); // एक Row संपल्यावर नवीन ओळीवर जाण्यासाठी
        }
        //Sum of the 2d array
        int sum = 0;
        for(int[] row: matrix){
            for(int value: row){
                sum = sum + value;
            }
        }
        System.out.println("Sum of the 2d array is : "+ sum);

    }
}
