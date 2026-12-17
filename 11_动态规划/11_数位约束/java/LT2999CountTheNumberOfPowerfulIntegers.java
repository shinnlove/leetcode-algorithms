package com.shinnlove.springall.algorithm.leetcode.dp_11.digits;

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
 * LeetCode 2999 · 统计强大整数的数目 / Count the Number of Powerful Integers · Hard
 * 配套笔记  ../LT_2999_动态规划_统计强大整数的数目.md
 * 手算样例 1（参数列表 → 参考结果）  [1,6000,4,"124"] → 5
 * 自测  前缀一旦严格小于上界，后续数位的选择范围会变宽。另行检查前导零是否算有效数位。
 * 11_动态规划 / 11_数位约束 · 全局 #1746
 * https://leetcode.cn/problems/count-the-number-of-powerful-integers/
 * 数位 DP
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2999.Count%20the%20Number%20of%20Powerful%20Integers/README.md
 */
public class LT2999CountTheNumberOfPowerfulIntegers {
    public long numberOfPowerfulInt(long start, long finish, int limit, String s) {
        return new Method1.Solution().numberOfPowerfulInt(start, finish, limit, s);
    }

    /**
     * 解法 1 · 数位 DP
     * 统计 $[start,finish]$ 中、每位 $≤ limit$ 且以 $s$ 为后缀的个数。区间计数化为 $f(finish)-f(start-1)$。数位 DP 按位填写，高位受 $limit$ 与上界紧约束，低 $|s|$ 位必须匹配 $s$（紧约束时还须 $s ≤$ 上界剩余）。 $t$ 比 $s$ 短则方案为 $0$。记忆化 $(pos,lim)$ 即可，上界长度不超过 $16$。
     * 时间复杂度 O(D log M)，空间复杂度 O(log M)。其中 M 为数字的上限，而 D = 10。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2999.Count%20the%20Number%20of%20Powerful%20Integers/README.md
     */
    public static class Method1 {
        public static class Solution {
            private String s;
            private String t;
            private Long[] f;
            private int limit;

            public long numberOfPowerfulInt(long start, long finish, int limit, String s) {
                this.s = s;
                this.limit = limit;
                t = String.valueOf(start - 1);
                f = new Long[20];
                long a = dfs(0, true);
                t = String.valueOf(finish);
                f = new Long[20];
                long b = dfs(0, true);
                return b - a;
            }

            private long dfs(int pos, boolean lim) {
                if (t.length() < s.length()) {
                    return 0;
                }
                if (!lim && f[pos] != null) {
                    // 1. 需要交出的状态是 f[pos]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[pos];
                }
                if (t.length() - pos == s.length()) {
                    return lim ? (s.compareTo(t.substring(pos)) <= 0 ? 1 : 0) : 1;
                }
                int up = lim ? t.charAt(pos) - '0' : 9;
                // 2. up 是滚动维护的历史最小值。新候选 limit 不能改进时保留原值。
                up = Math.min(up, limit);
                long ans = 0;
                for (int i = 0; i <= up; ++i) {
                    // 3. 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2 → 3 → 4。
                    ans += dfs(pos + 1, lim && i == (t.charAt(pos) - '0'));
                }
                if (!lim) {
                    f[pos] = ans;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 深度优先搜索、记忆化
     * 推演 memo[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 定义 $dfs(i,limitLow,limitHigh)$ 表示构造第 $i$ 位及其之后数位的合法方案数，其余参数的含义为： - $limitHigh$ 表示当前是否受到了 $finish$ 的约束（我们要构造的数字不能超过 $finish$）。若为真，则第 $i$ 位填入的数字至多为 $finish[i]$，否则至多为 $9$，这个数记作 $hi$。如果在受到约束的情况下填了 $finish[i]$，那么后续填入的数字仍会受到 $finish$ 的约束。例如 $finish=123$，那么 $i=0$ 填的是 $1$ 的话，$i=1$ 的这一位至多填 $2$。 - $limitLow$ 表示当前是否受到了 $start$ 的约束（我们要构造的数字不能低于 $start$）。若为真，则第 $i$ 位填入的数字至少为 $start[i]$，否则至少为 $0$，这个数记作 $lo$。
     * 时间复杂度：O(nD)，其中 n=O(log finish)，D=10。由于每个状态只会计算一次，动态规划的时间复杂度 = 状态个数 × 单个状态的计算时间。本题状态个数等于 O(n)，单个状态的计算时间为 O(D)，所以动态规划的时间复杂度为 O(nD)。 空间复杂度：O(n)。即状态个数。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/121/d/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long numberOfPowerfulInt(long start, long finish, int limit, String s) {
                String low = Long.toString(start);
                String high = Long.toString(finish);
                int n = high.length();
                low = "0".repeat(n - low.length()) + low; // 补前导零，和 high 对齐
                long[] memo = new long[n];
                Arrays.fill(memo, -1);
                return dfs(0, true, true, low.toCharArray(), high.toCharArray(), limit, s.toCharArray(), memo);
            }

            private long dfs(int i, boolean limitLow, boolean limitHigh, char[] low, char[] high, int limit, char[] s, long[] memo) {
                if (i == high.length) {
                    return 1;
                }

                if (!limitLow && !limitHigh && memo[i] != -1) {
                    return memo[i]; // 之前计算过
                }

                // 第 i 个数位可以从 lo 枚举到 hi
                // 如果对数位还有其它约束，应当只在下面的 for 循环做限制，不应修改 lo 或 hi
                int lo = limitLow ? low[i] - '0' : 0;
                // 样例 1 中，观察本行执行后 hi 的变化（节选）  6 → 9 → 9 → 9。
                int hi = limitHigh ? high[i] - '0' : 9;

                long res = 0;
                if (i < high.length - s.length) { // 枚举这个数位填什么
                    for (int d = lo; d <= Math.min(hi, limit); d++) {
                        res += dfs(i + 1, limitLow && d == lo, limitHigh && d == hi, low, high, limit, s, memo);
                    }
                } else { // 这个数位只能填 s[i-diff]
                    int x = s[i - (high.length - s.length)] - '0';
                    if (lo <= x && x <= hi) { // 题目保证 x <= limit，无需判断
                        res = dfs(i + 1, limitLow && x == lo, limitHigh && x == hi, low, high, limit, s, memo);
                    }
                }

                if (!limitLow && !limitHigh) {
                    memo[i] = res; // 记忆化 (i,false,false)
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 状态递推
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2901_3000/s2999_count_the_number_of_powerful_integers/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public long numberOfPowerfulInt(long start, long finish, int limit, String s) {
                long sn = Long.parseLong(s);
                if (finish < sn) {
                    return 0;
                }
                // 1. start 是滚动维护的历史最大值。新候选 sn 不能改进时保留原值。
                start = Math.max(start, sn);
                long originalL = s.length();
                long factor = 1;
                for (long i = 1; i <= originalL; i++) {
                    // 2. 样例 1 中，观察本行执行后 factor 的变化（节选）  10 → 100 → 1000。
                    factor *= 10;
                }
                long sx = (start - sn) % factor == 0 ? (start - sn) / factor : (start - sn) / factor + 1;
                long lx = (finish - sn) / factor;

                return sx == 0
                        ? indexOfLimitIntSmallerThanOrEqual(lx, limit) + 1
                        : indexOfLimitIntSmallerThanOrEqual(lx, limit)
                                - indexOfLimitIntSmallerThanOrEqual(sx - 1, limit);
            }

            private long indexOfLimitIntSmallerThanOrEqual(long target, int limit) {
                String s = Long.toString(target);
                long index = 0;
                boolean limitViolated = false;
                for (int i = 0; i < s.length(); i++) {
                    index *= limit + 1;
                    if (!limitViolated) {
                        if (s.charAt(i) - '0' > limit) {
                            limitViolated = true;
                            index += limit;
                        } else {
                            index += (s.charAt(i) - '0');
                        }
                    } else {
                        index += limit;
                    }
                }
                return index;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2999, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2999,\"name\":\"numberOfPowerfulInt\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1,6000,4,\"124\"],\"expected\":5},{\"inputs\":[15,215,6,\"10\"],\"expected\":2},{\"inputs\":[1000,2000,4,\"3000\"],\"expected\":0}]}";
}
