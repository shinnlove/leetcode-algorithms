package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 1726 · 同积元组 / Tuple with Same Product · Medium
 * 配套笔记  ../LT_1726_数组与哈希_同积元组.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,4,6]] → 8
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #878
 * https://leetcode.cn/problems/tuple-with-same-product/
 * 组合数 + 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1726.Tuple%20with%20Same%20Product/README.md
 */
public class LT1726TupleWithSameProduct {
    public int tupleSameProduct(int[] nums) {
        return new Method1.Solution().tupleSameProduct(nums);
    }

    /**
     * 解法 1 · 组合数 + 哈希表
     * 满足 $a· b=c· d$ 的互异四元组，每个乘积若对应 $v$ 对，则可组成 $\binom{v}{2}$ 组，每组对应 $8$ 个有序元组。 $n≤ 1000$，枚举所有无序对可行。 用哈希表统计每个乘积出现的对数，再把 $v(v-1)/2$ 左移三位累加。 假设存在 $n$ 组数，对于其中任意两组数 $a, b$ 和 $c, d$，均满足 $a × b = c × d$ 的条件，则这样的组合一共有 $C_n^2 = \frac{n × (n-1)}{2}$ 个。 根据题意每一组满足上述条件的组合可以构成 $8$ 个满足题意的元组，故将各个相同乘积的组合数乘以 $8$ 相加（等价于：左移 $3$ 位）即可得到结果。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1726.Tuple%20with%20Same%20Product/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int tupleSameProduct(int[] nums) {
                // 满足 a\cdot b=c\cdot d 的互异四元组，每个乘积若对应 v 对，则可组成 \binom{v}{2} 组，每组对应 8 个有序元组。 n\le 1000，枚举所有无序对可行。 用哈希表统计每个乘积出现的对数，再把 v(v-1)/2 左移三位累加。
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int i = 1; i < nums.length; ++i) {
                    for (int j = 0; j < i; ++j) {
                        int x = nums[i] * nums[j];
                        // 1. cnt 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                        cnt.merge(x, 1, Integer::sum);
                    }
                }
                int ans = 0;
                for (int v : cnt.values()) {
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 0 → 0 → 0。
                    ans += v * (v - 1) / 2;
                }
                return ans << 3;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1726, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1726,\"name\":\"tupleSameProduct\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,4,6]],\"expected\":8},{\"inputs\":[[1,2,4,5,10]],\"expected\":16}]}";
}
