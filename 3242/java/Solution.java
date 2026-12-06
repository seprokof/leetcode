class Solution {

    private static final String CTOR = "NeighborSum";
    private static final String ADJACENT_SUM = "adjacentSum";
    private static final String DIAGONAL_SUM = "diagonalSum";

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(String[] in1, Object[] in2, Integer[] expected) {}
        
        TestCase[] tests = {
                new TestCase(new String[] { CTOR, ADJACENT_SUM, ADJACENT_SUM, DIAGONAL_SUM, DIAGONAL_SUM }, new Object[] { new int[][] { { 0, 1, 2 }, { 3, 4, 5 }, { 6, 7, 8 } }, 1, 4, 4, 8 }, new Integer[] { null, 6, 16, 16, 4 }),
                new TestCase(new String[] { CTOR, ADJACENT_SUM, DIAGONAL_SUM }, new Object[] { new int[][] { { 1, 2, 0, 3 }, { 4, 7, 15, 6 }, { 8, 9, 10, 11 }, { 12, 13, 14, 5 } }, 15, 9 }, new Integer[] { null, 23, 45 })
                };
        // @formatter:on

        for (TestCase test : tests) {
            NeighborSum ns = null;
            for (int i = 0; i < test.in1.length; i++) {
                if (CTOR.equals(test.in1[i])) {
                    int[][] arg = (int[][]) test.in2[i];
                    ns = new NeighborSum(arg);
                } else if (ADJACENT_SUM.equals(test.in1[i])) {
                    int arg = (int) test.in2[i];
                    int actual = ns.adjacentSum(arg);
                    assert test.expected[i] == actual : ADJACENT_SUM
                            + "(%s) == %s, want %s".formatted(arg, actual, test.expected[i]);
                } else if (DIAGONAL_SUM.equals(test.in1[i])) {
                    int arg = (int) test.in2[i];
                    int actual = ns.diagonalSum(arg);
                    assert test.expected[i] == actual : DIAGONAL_SUM
                            + "(%s) == %s, want %s".formatted(arg, actual, test.expected[i]);
                } else {
                    throw new IllegalArgumentException("Unexpected method '%s'".formatted(test.in1[i]));
                }
            }
        }
    }

}