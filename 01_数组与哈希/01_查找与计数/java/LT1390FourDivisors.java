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
 * LeetCode 1390 · 四因数 / Four Divisors · Medium
 * 配套笔记  ../LT_1390_数组与哈希_四因数.md
 * 手算样例 1（参数列表 → 参考结果）  [[21,4,7]] → 32
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1144
 * https://leetcode.cn/problems/four-divisors/
 * 因数分解
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1390.Four%20Divisors/README.md
 */
public class LT1390FourDivisors {
    public int sumFourDivisors(int[] nums) {
        return new Method1.Solution().sumFourDivisors(nums);
    }

    /**
     * 解法 1 · 因数分解
     * 因数恰好四个的数，把其因数和加入答案。 $nums[i] ≤ 10^5$，对每个数试到 $\sqrt{x}$ 即可枚尽因数。计数与求和同步进行，个数恰为 $4$ 时返回该和，否则贡献 $0$。
     * 时间复杂度 O(n √{n})，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1390.Four%20Divisors/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int sumFourDivisors(int[] nums) {
                int ans = 0;
                for (int x : nums) {
                    // 1. 本轮对 ans 的贡献是 f(x)。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += f(x);
                }
                return ans;
            }

            private int f(int x) {
                int cnt = 2, s = x + 1;
                for (int i = 2; i <= x / i; ++i) {
                    if (x % i == 0) {
                        ++cnt;
                        // 2. 本轮对 s 的贡献是 i。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += i;
                        if (i * i != x) {
                            ++cnt;
                            s += x / i;
                        }
                    }
                }
                return cnt == 4 ? s : 0;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1390, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1390,\"name\":\"sumFourDivisors\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[21,4,7]],\"expected\":32},{\"inputs\":[[21,21]],\"expected\":64},{\"inputs\":[[1,2,3,4,5]],\"expected\":0}]}";
}
