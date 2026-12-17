package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;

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
 * LeetCode 2178 · 拆分成最多数目的正偶数之和 / Maximum Split of Positive Even Integers · Medium
 * 配套笔记  ../LT_2178_回溯_拆分成最多数目的正偶数之和.md
 * 手算样例 1（参数列表 → 参考结果）  [12] → [2,4,6]
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #1533
 * https://leetcode.cn/problems/maximum-split-of-positive-even-integers/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2178.Maximum%20Split%20of%20Positive%20Even%20Integers/README.md
 */
public class LT2178MaximumSplitOfPositiveEvenIntegers {
    public List<Long> maximumEvenSplit(long finalSum) {
        return new Method1.Solution().maximumEvenSplit(finalSum);
    }

    /**
     * 解法 1 · 贪心
     * 把偶数和拆成尽可能多的互异正偶数。奇数和无法拆。若预留较大的数，会减少个数。 从 $2,4,6,\ldots$ 依次取出，直到剩余不足下一个偶数，把余数加到最后一项。最后一项因此可能变大，但仍与前面互异，因为余数小于下一个未取偶数。 奇数直接返回空列表。
     * 时间复杂度 O(√{finalSum})，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2178.Maximum%20Split%20of%20Positive%20Even%20Integers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Long> maximumEvenSplit(long finalSum) {
                List<Long> ans = new ArrayList<>();
                if (finalSum % 2 == 1) {
                    return ans;
                }
                for (long i = 2; i <= finalSum; i += 2) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  [2] → [2,4] → [2,4,6]。
                    ans.add(i);
                    finalSum -= i;
                }
                ans.add(ans.remove(ans.size() - 1) + finalSum);
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2178, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2178,\"name\":\"maximumEvenSplit\",\"systemdesign\":false,\"examples\":[{\"inputs\":[12],\"expected\":[2,4,6]},{\"inputs\":[7],\"expected\":[]},{\"inputs\":[28],\"expected\":[6,8,2,12]}]}";
}
