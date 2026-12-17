package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
import java.util.Arrays;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 135 · 分发糖果 / Candy · Hard
 * 配套笔记  ../LT_0135_贪心_分发糖果.md
 * 左右相邻约束都必须满足，两遍扫描取较大值。
 * 手算样例 1（参数列表 → 参考结果）  [[1,0,2]] → 5
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #134
 * https://leetcode.cn/problems/candy/
 * 两次遍历、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0135.Candy/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/candy.md
 */
public class LT0135Candy {
    public int candy(int[] ratings) {
        return new Method1.Solution().candy(ratings);
    }

    public int candyV2(int[] ratings) {
        return new Method2.Solution().candy(ratings);
    }

    /**
     * 解法 1 · 两次遍历
     * 相邻评分更高的人必须拿更多糖，求最少总数。 $n≤ 5× 10^4$，按评分排序再分配可以，但要小心相等评分。左右约束互相独立：从左扫一遍满足「比左边高则多一颗」，从右再扫一遍满足右边，每人取两侧要求的较大值，两边的递增链都不会被破坏。 我们初始化两个数组 $left$ 和 $right$，其中 $left[i]$ 表示当前孩子比左边孩子评分高时，当前孩子至少应该获得的糖果数，而 $right[i]$ 表示当前孩子比右边孩子评分高时，当前孩子至少应该获得的糖果数。初始时 $left[i]=1$, $right[i]=1$。 我们从左到右遍历一遍，如果当前孩子比左边孩子评分高，则 $left[i]=left[i-1]+1$；同理，我们从右到左遍历一遍，如果当前孩子比右边孩子评分高，则 $right[i]=right[i+1]+1$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是评分数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0135.Candy/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int candy(int[] ratings) {
                // 相邻评分更高的人必须拿更多糖，求最少总数。 n\le 5\times 10^4，按评分排序再分配可以，但要小心相等评分。左右约束互相独立：从左扫一遍满足「比左边高则多一颗」，从右再扫一遍满足右边，每人取两侧要求的较大值，两边的递增链都不会被破坏。
                int n = ratings.length;
                int[] left = new int[n];
                int[] right = new int[n];
                Arrays.fill(left, 1);
                Arrays.fill(right, 1);
                for (int i = 1; i < n; ++i) {
                    if (ratings[i] > ratings[i - 1]) {
                        left[i] = left[i - 1] + 1;
                    }
                }
                for (int i = n - 2; i >= 0; --i) {
                    if (ratings[i] > ratings[i + 1]) {
                        right[i] = right[i + 1] + 1;
                    }
                }
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  2 → 3 → 5。
                    ans += Math.max(left[i], right[i]);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * We process children left to right, adjusting candies to satisfy the constraint that higher-rated children get more candy than their neighbors. When we increase a child's candy count, we may violate the constraint with a previous child, so we propagate updates backward as needed. This approach ensures correctness but may revisit the same positions multiple times.
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/candy.md
     */
    public static class Method2 {
        public static class Solution {
            public int candy(int[] ratings) {
                int n = ratings.length;
                int[] arr = new int[n];
                for (int i = 0; i < n; i++) {
                    arr[i] = 1;
                }

                for (int i = 0; i < n - 1; i++) {
                    if (ratings[i] == ratings[i + 1]) {
                        continue;
                    }
                    if (ratings[i + 1] > ratings[i]) {
                        arr[i + 1] = arr[i] + 1;
                    } else if (arr[i] == arr[i + 1]) {
                        arr[i + 1] = arr[i];
                        // 1. arr 以 i 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        arr[i]++;
                        for (int j = i - 1; j >= 0; j--) {
                            if (ratings[j] > ratings[j + 1]) {
                                if (arr[j + 1] < arr[j]) {
                                    break;
                                }
                                // 2. arr 以 j 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                                arr[j]++;
                            }
                        }
                    }
                }

                int sum = 0;
                for (int num : arr) {
                    // 3. 本轮对 sum 的贡献是 num。手推时保留累加前后的两个值，检查是否多算了一次。
                    sum += num;
                }
                return sum;
            }
        }
    }


    /**
     * 解法 3 · 动态规划
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/15-Greedy-Algorithm/0135-candy/src/Solution.java
     */
    public static class Method3 {
        public static class Solution {

            public int candy(int[] ratings) {
                int len = ratings.length;
                int[] dp = new int[len];
                // 注意：每个小朋友至少分到一个苹果
                Arrays.fill(dp, 1);

                // 第 1 步：正反各遍历一次
                // 0 号下标不考虑
                for (int i = 1; i < len; i++) {
                    if (ratings[i] > ratings[i - 1]) {
                        dp[i] = dp[i - 1] + 1;
                    }
                }
                // 下标 len - 1 不考虑
                for (int i = len - 2; i >= 0; i--) {
                    if (ratings[i] > ratings[i + 1]) {
                        // 1. 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        dp[i] = Math.max(dp[i], dp[i + 1] + 1);
                    }
                }

                // 第 2 步：把 dp 数组遍历一次
                int res = 0;
                for (int i = 0; i < len; i++) {
                    // 2. 本轮对 res 的贡献是 dp[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += dp[i];
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(135, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":135,\"name\":\"candy\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,0,2]],\"expected\":5},{\"inputs\":[[1,2,2]],\"expected\":4}]}";
}
