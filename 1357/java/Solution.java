import java.util.Arrays;

class Solution {

    private static final String CTOR = "Cashier";
    private static final String GET_BILL = "getBill";

    public static void main(String[] args) {
        // @formatter:off
        record TestCase(String[] in1, Object[][] in2, Double[] expected) {}
        
        TestCase[] tests = {
                new TestCase(new String[] { CTOR, GET_BILL, GET_BILL, GET_BILL, GET_BILL, GET_BILL, GET_BILL, GET_BILL }, new Object[][] { new Object[] { 3, 50, new int[] { 1, 2, 3, 4, 5, 6, 7 }, new int[] { 100, 200, 300, 400, 300, 200, 100 } }, new Object[] { new int[] { 1, 2 }, new int[] { 1, 2 } }, new Object[] { new int[] { 3, 7 }, new int[] { 10, 10 } }, new Object[] { new int[] { 1, 2, 3, 4, 5, 6, 7 }, new int[] { 1, 1, 1, 1, 1, 1, 1 } }, new Object[] { new int[] { 4 }, new int[] { 10 } }, new Object[] { new int[] { 7, 3 }, new int[] { 10, 10 } }, new Object[] { new int[] { 7, 5, 3, 1, 6, 4, 2 }, new int[] { 10, 10, 10, 9, 9, 9, 7 } }, new Object[] { new int[] { 2, 3, 5 }, new int[] { 5, 3, 2 } } }, new Double[] { null, 500.0D, 4000.0D, 800.0D, 4000.0D, 4000.0D, 7350.0D, 2500.0D }),
                };
        // @formatter:on

        for (TestCase test : tests) {
            Cashier c = null;
            for (int i = 0; i < test.in1.length; i++) {
                if (CTOR.equals(test.in1[i])) {
                    Object[] arg = (Object[]) test.in2[i];
                    c = new Cashier((int) arg[0], (int) arg[1], (int[]) arg[2], (int[]) arg[3]);
                } else if (GET_BILL.equals(test.in1[i])) {
                    int[] arg1 = (int[]) ((Object[]) test.in2[i])[0];
                    int[] arg2 = (int[]) ((Object[]) test.in2[i])[1];
                    double actual = c.getBill(arg1, arg2);
                    assert test.expected[i] == actual : GET_BILL + "(%s, %s) == %s, want %s"
                            .formatted(Arrays.toString(arg1), Arrays.toString(arg2), actual, test.expected[i]);
                } else {
                    throw new IllegalArgumentException("Unexpected method '%s'".formatted(test.in1[i]));
                }
            }
        }
    }

}