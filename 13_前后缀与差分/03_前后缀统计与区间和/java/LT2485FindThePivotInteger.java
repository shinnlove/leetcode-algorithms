package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;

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
 * LeetCode 2485 · 找出中枢整数 / Find the Pivot Integer · Easy
 * 配套笔记  ../LT_2485_前后缀与差分_找出中枢整数.md
 * 手算样例 1（参数列表 → 参考结果）  [8] → 6
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #767
 * https://leetcode.cn/problems/find-the-pivot-integer/
 * 枚举、数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2485.Find%20the%20Pivot%20Integer/README.md
 */
public class LT2485FindThePivotInteger {
    public int pivotInteger(int n) {
        return new Method1.Solution().pivotInteger(n);
    }

    public int pivotIntegerV2(int n) {
        return new Method2.Solution().pivotInteger(n);
    }

    /**
     * 解法 1 · 枚举
     * $n ≤ 1000$，中枢 $x$ 满足 $1+…+x=x+…+n$。枚举 $x$ 比较两边乘积形式 $(1+x)x$ 与 $(x+n)(n-x+1)$ 即可。 我们可以直接在 $[1,..n]$ 的范围内枚举 $x$，判断以下等式是否成立。若成立，则 $x$ 为中枢整数，直接返回 $x$ 即可。 $$ (1 + x) × x = (x + n) × (n - x + 1) $$
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为给定的正整数 n。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2485.Find%20the%20Pivot%20Integer/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int pivotInteger(int n) {
                for (int x = 1; x <= n; ++x) {
                    if ((1 + x) * x == (x + n) * (n - x + 1)) {
                        return x;
                    }
                }
                return -1;
            }
        }
    }

    /**
     * 解法 2 · 数学
     * 方法一已线性枚举。等式化简为 $x^2=n(n+1)/2$，故检查该三角形数是否完全平方： $x=⌊\sqrt{y}⌋$ 且 $x^2=y$。常数时间。 我们可以将上述等式进行变形，得到： $$ n × (n + 1) = 2 × x^2 $$ 即： $$ x = \sqrt{\frac{n × (n + 1)}{2}} $$ 如果 $x$ 为整数，则 $x$ 为中枢整数，否则不存在中枢整数。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2485.Find%20the%20Pivot%20Integer/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int pivotInteger(int n) {
                int y = n * (n + 1) / 2;
                int x = (int) Math.sqrt(y);
                return x * x == y ? x : -1;
            }
        }
    }


    /**
     * 解法 3 · 散列表实现
     * - 时间复杂度：$O(1)$。计算平方根有专门的 CPU 指令，可以视作是 $O(1)$ 时间。Python 的 `math.isqrt` 用的牛顿迭代法，这里也视作 $O(1)$。 - 空间复杂度：$O(1)$。 注意到 $\dfrac{n(n+1)}{2}$ 同时也是完全平方数的情况应该是比较少的（见 OEIS A001108）。在本题数据范围下，$n$ 只有 $$ 1,8,49,288 $$ 这四个，对应的答案（见 OEIS A001109）为 $$ 1,6,35,204 $$
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/321/a/README.md
     */
    public static class Method3 {
        public static class Solution {
            private static final Map<Integer, Integer> m = Map.of(1, 1, 8, 6, 49, 35, 288, 204);

            public int pivotInteger(int n) {
                // 查 m 时，键 n 不存在就按 -1 处理。仅读取默认值不会向表里插入新键。
                return m.getOrDefault(n, -1);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2485, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2485,\"name\":\"pivotInteger\",\"systemdesign\":false,\"examples\":[{\"inputs\":[8],\"expected\":6},{\"inputs\":[1],\"expected\":1},{\"inputs\":[4],\"expected\":-1}]}";
}
