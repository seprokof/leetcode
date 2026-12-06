class NeighborSum {

    private final int[] adjacentSum;
    private final int[] diagonalSum;

    public NeighborSum(int[][] grid) {
        this.adjacentSum = new int[grid.length * grid[0].length];
        this.diagonalSum = new int[grid.length * grid[0].length];
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                int index = grid[row][col];
                if (row > 0) {
                    adjacentSum[index] += grid[row - 1][col];
                }
                if (row < grid.length - 1) {
                    adjacentSum[index] += grid[row + 1][col];
                }
                if (col > 0) {
                    adjacentSum[index] += grid[row][col - 1];
                }
                if (col < grid[0].length - 1) {
                    adjacentSum[index] += grid[row][col + 1];
                }

                if (row > 0 && col > 0) {
                    diagonalSum[index] += grid[row - 1][col - 1];
                }
                if (row < grid.length - 1 && col > 0) {
                    diagonalSum[index] += grid[row + 1][col - 1];
                }
                if (row > 0 && col < grid[0].length - 1) {
                    diagonalSum[index] += grid[row - 1][col + 1];
                }
                if (row < grid.length - 1 && col < grid.length - 1) {
                    diagonalSum[index] += grid[row + 1][col + 1];
                }
            }
        }
    }

    public int adjacentSum(int value) {
        return adjacentSum[value];
    }

    public int diagonalSum(int value) {
        return diagonalSum[value];
    }

}
