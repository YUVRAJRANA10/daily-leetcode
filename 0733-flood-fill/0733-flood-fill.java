class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int startColor = image[sr][sc];
        
        if (startColor == color) {
            return image;
        }
        
        dfs(image, sr, sc, startColor, color);
        return image;
    }
private void dfs(int[][] image, int r, int c, int startColor, int newColor) {
        // Base case: check grid boundaries and whether the pixel matches startColor
        if (r < 0 || r >= image.length || c < 0 || c >= image[0].length || image[r][c] != startColor) {
            return;
        }
        
        // Paint the current pixel (this also acts as marking it visited)
        image[r][c] = newColor;
        
        // Explore all 4 adjacent directions
        dfs(image, r - 1, c, startColor, newColor); // Up
        dfs(image, r + 1, c, startColor, newColor); // Down
        dfs(image, r, c - 1, startColor, newColor); // Left
        dfs(image, r, c + 1, startColor, newColor); // Right
    }

}