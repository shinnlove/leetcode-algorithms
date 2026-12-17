package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.monotonic;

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
 * LeetCode 3542 · 将所有元素变为 0 的最少操作次数 / Minimum Operations to Convert All Elements to Zero · Medium
 * 配套笔记  ../LT_3542_栈与队列_将所有元素变为_0_的最少操作次数.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,2]] → 1
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #1028
 * https://leetcode.cn/problems/minimum-operations-to-convert-all-elements-to-zero/
 * 单调栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3542.Minimum%20Operations%20to%20Convert%20All%20Elements%20to%20Zero/README.md
 */
public class LT3542MinimumOperationsToConvertAllElementsToZero {
    public int minOperations(int[] nums) {
        return new Method1.Solution().minOperations(nums);
    }

    /**
     * 解法 1 · 单调栈
     * 操作总是把当前最小的正值整段清零；被更小值隔开的相同值不能一次消除。若对每个值扫描所在段，容易落到平方级。 维护单调递增栈：遇到更小的 $x$ 时，弹出的每个栈顶对应一次独立操作；相同值可并入栈顶而不增答案。扫完后栈中剩余元素各计一次。 根据题意，我们应该把数字中最小的数先变成 $0$，再把次小的数变成 $0$，依此类推。在这里过程中，如果两个数之间有更小的数隔开，那么它们需要额外的一次操作才能变成 $0$。 我们可以维护一个从栈底到栈顶单调递增的栈 $stk$，遍历数组 $nums$ 中的每个数 $x$： - 当栈顶元素大于 $x$ 时，说明 $x$ 将栈顶元素隔开了，我们需要把栈顶元素弹出，并将答案加 $1$，直到栈顶元素不大于 $x$ 为止。 - 如果 $x$ 不为 $0$，且栈为空或者栈顶元素不等于 $x$，则将 $x$ 入栈。 遍历结束后，栈中剩余的元素都需要额外的一次操作才能变成 $0$，因此我们将答案加上栈的大小即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3542.Minimum%20Operations%20to%20Convert%20All%20Elements%20to%20Zero/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minOperations(int[] nums) {
                // 操作总是把当前最小的正值整段清零；被更小值隔开的相同值不能一次消除。若对每个值扫描所在段，容易落到平方级。 维护单调递增栈：遇到更小的 x 时，弹出的每个栈顶对应一次独立操作；相同值可并入栈顶而不增答案。扫完后栈中剩余元素各计一次。
                Deque<Integer> stk = new ArrayDeque<>();
                int ans = 0;
                for (int x : nums) {
                    // 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                    while (!stk.isEmpty() && stk.peek() > x) {
                        ans++;
                        stk.pop();
                    }
                    if (x != 0 && (stk.isEmpty() || stk.peek() != x)) {
                        stk.push(x);
                    }
                }
                ans += stk.size();
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3542, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3542,\"name\":\"minOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,2]],\"expected\":1},{\"inputs\":[[3,1,2,1]],\"expected\":3},{\"inputs\":[[1,2,1,2,1,2]],\"expected\":4}]}";
}
