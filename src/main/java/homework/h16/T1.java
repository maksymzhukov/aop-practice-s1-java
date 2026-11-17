package homework.h16;

// https://leetcode.com/problems/flood-fill/

public class T1 {
  public int[][] floodFill(int[][] image, int sr, int sc, int color) {
    int oldColor = image[sr][sc];
    if (oldColor == color) {
      return image;
    }
    int rows = image.length;
    int cols = image[0].length;
    int[] queueRows = new int[rows * cols];
    int[] queueCols = new int[rows * cols];
    int start = 0;
    int end = 0;
    queueRows[end] = sr;
    queueCols[end] = sc;
    end++;
    image[sr][sc] = color;
    int[] dr = {-1, 1, 0, 0};
    int[] dc = {0, 0, -1, 1};
    while (start < end) {
      int row = queueRows[start];
      int col = queueCols[start];
      start++;
      for (int i = 0; i < 4; i++) {
        int nextRow = row + dr[i];
        int nextCol = col + dc[i];
        if (nextRow >= 0
            && nextRow < rows
            && nextCol >= 0
            && nextCol < cols
            && image[nextRow][nextCol] == oldColor) {
          image[nextRow][nextCol] = color;
          queueRows[end] = nextRow;
          queueCols[end] = nextCol;
          end++;
        }
      }
    }
    return image;
  }
}
