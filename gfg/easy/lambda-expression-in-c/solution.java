import java.util.function.IntUnaryOperator;

class Solution {
    public static int square(int n) {
        IntUnaryOperator sq = x -> x * x;
        return sq.applyAsInt(n);
    }
}