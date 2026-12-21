import java.util.ArrayList;
import java.util.List;

/** Common algorithms for rectangular two-dimensional integer matrices. */
public final class TwoDArray {

    private TwoDArray() {
    }

    public static int[][] transpose(int[][] matrix) {
        int[] dimensions = dimensions(matrix);
        int rows = dimensions[0];
        int columns = dimensions[1];
        int[][] result = new int[columns][rows];

        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                result[column][row] = matrix[row][column];
            }
        }
        return result;
    }

    public static int[][] rotateClockwise(int[][] matrix) {
        int[] dimensions = dimensions(matrix);
        int rows = dimensions[0];
        int columns = dimensions[1];
        int[][] result = new int[columns][rows];

        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                result[column][rows - 1 - row] = matrix[row][column];
            }
        }
        return result;
    }

    public static List<Integer> spiralOrder(int[][] matrix) {
        int[] dimensions = dimensions(matrix);
        int rows = dimensions[0];
        int columns = dimensions[1];
        List<Integer> result = new ArrayList<>();
        int top = 0;
        int bottom = rows - 1;
        int left = 0;
        int right = columns - 1;

        while (top <= bottom && left <= right) {
            for (int column = left; column <= right; column++) {
                result.add(matrix[top][column]);
            }
            top++;

            for (int row = top; row <= bottom; row++) {
                result.add(matrix[row][right]);
            }
            right--;

            if (top <= bottom) {
                for (int column = right; column >= left; column--) {
                    result.add(matrix[bottom][column]);
                }
                bottom--;
            }

            if (left <= right) {
                for (int row = bottom; row >= top; row--) {
                    result.add(matrix[row][left]);
                }
                left++;
            }
        }
        return result;
    }

    public static boolean searchSortedMatrix(int[][] matrix, int target) {
        int[] dimensions = dimensions(matrix);
        int rows = dimensions[0];
        int columns = dimensions[1];
        int row = 0;
        int column = columns - 1;

        while (row < rows && column >= 0) {
            int value = matrix[row][column];
            if (value == target) {
                return true;
            }
            if (value > target) {
                column--;
            } else {
                row++;
            }
        }
        return false;
    }

    public static void setZeroes(int[][] matrix) {
        int[] dimensions = dimensions(matrix);
        int rows = dimensions[0];
        int columns = dimensions[1];
        if (rows == 0 || columns == 0) {
            return;
        }

        boolean firstRowHasZero = false;
        boolean firstColumnHasZero = false;
        for (int column = 0; column < columns; column++) {
            firstRowHasZero |= matrix[0][column] == 0;
        }
        for (int row = 0; row < rows; row++) {
            firstColumnHasZero |= matrix[row][0] == 0;
        }

        for (int row = 1; row < rows; row++) {
            for (int column = 1; column < columns; column++) {
                if (matrix[row][column] == 0) {
                    matrix[row][0] = 0;
                    matrix[0][column] = 0;
                }
            }
        }

        for (int row = 1; row < rows; row++) {
            for (int column = 1; column < columns; column++) {
                if (matrix[row][0] == 0 || matrix[0][column] == 0) {
                    matrix[row][column] = 0;
                }
            }
        }

        if (firstRowHasZero) {
            for (int column = 0; column < columns; column++) {
                matrix[0][column] = 0;
            }
        }
        if (firstColumnHasZero) {
            for (int row = 0; row < rows; row++) {
                matrix[row][0] = 0;
            }
        }
    }

    private static int[] dimensions(int[][] matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("matrix must not be null");
        }
        if (matrix.length == 0) {
            return new int[]{0, 0};
        }
        if (matrix[0] == null) {
            throw new IllegalArgumentException("matrix rows must not be null");
        }

        int columns = matrix[0].length;
        for (int[] row : matrix) {
            if (row == null || row.length != columns) {
                throw new IllegalArgumentException("matrix must be rectangular");
            }
        }
        return new int[]{matrix.length, columns};
    }
}
