import com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup.LT1086HighFive;
import com.shinnlove.springall.algorithm.leetcode.heap_09.topk.LT0692TopKFrequentWords;
import com.shinnlove.springall.algorithm.leetcode.interval_12.merge.LT0056MergeIntervals;
import com.shinnlove.springall.algorithm.leetcode.prefix_13.difference.LT1094CarPooling;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;

/** 先用 run.py 编译全库，再执行 java -cp .build/java tests/GuidedExamples.java。 */
class GuidedExamples {
    private static int checks;

    private static void check(boolean condition, String context) {
        if (!condition) {
            throw new AssertionError(context);
        }
        ++checks;
    }

    public static void main(String[] args) {
        // 短区间被包含，第三段与首段相接。每种实现拿到独立的输入。
        List<Function<int[][], int[][]>> merge = List.of(
            new LT0056MergeIntervals.Method1.Solution()::merge,
            new LT0056MergeIntervals.Method2.Solution()::merge,
            new LT0056MergeIntervals.Method3.Solution()::merge);
        for (var fn : merge) {
            check(Arrays.deepEquals(fn.apply(new int[][]{{1,8},{2,6},{8,10},{13,14}}),
                                    new int[][]{{1,10},{13,14}}), "56: nested, touching and final");
        }

        List<BiFunction<int[][], Integer, Boolean>> trips = List.of(
            new LT1094CarPooling.Method1.Solution()::carPooling,
            new LT1094CarPooling.Method2.Solution()::carPooling,
            new LT1094CarPooling.Method3.Solution()::carPooling);
        for (var fn : trips) {
            check(fn.apply(new int[][]{{5,0,3},{5,3,1000}}, 5), "1094: same stop");
            check(!fn.apply(new int[][]{{5,0,4},{1,3,1000}}, 5), "1094: overlap");
        }

        List<BiFunction<String[], Integer, List<String>>> popular = List.of(
            new LT0692TopKFrequentWords.Method1.Solution()::topKFrequent,
            new LT0692TopKFrequentWords.Method2.Solution()::topKFrequent,
            new LT0692TopKFrequentWords.Method3.Solution()::topKFrequent);
        for (var fn : popular) {
            check(fn.apply(new String[]{"a","a"}, 1).equals(List.of("a")), "692: all same");
            check(fn.apply(new String[]{"z","a","a","z","m","m","m"}, 2)
                    .equals(List.of("m","a")), "692: tie for last place");
        }

        // 101 和 1000 都是合法学号。学生 1000 的最低分 5 不应计入均分。
        List<Function<int[][], int[][]>> averages = List.of(
            new LT1086HighFive.Method1.Solution()::highFive,
            new LT1086HighFive.Method2.Solution()::highFive,
            new LT1086HighFive.Method3.Solution()::highFive);
        for (var fn : averages) {
            var scores = new int[][]{{1000,5},{101,11},{1000,90},{101,11},{1000,95},
                {101,11},{1000,85},{101,11},{1000,80},{101,11},{1000,100}};
            check(Arrays.deepEquals(fn.apply(scores), new int[][]{{101,11},{1000,90}}),
                  "1086: maximum student id");
        }
        System.out.println("Java 边界检查通过 " + checks + " 项");
    }
}
