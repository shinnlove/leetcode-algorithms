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
 * LeetCode 2698 · 求一个整数的惩罚数 / Find the Punishment Number of an Integer · Medium
 * 配套笔记  ../LT_2698_回溯_求一个整数的惩罚数.md
 * 手算样例 1（参数列表 → 参考结果）  [10] → 182
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #1435
 * https://leetcode.cn/problems/find-the-punishment-number-of-an-integer/
 * 枚举 + DFS、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2698.Find%20the%20Punishment%20Number%20of%20an%20Integer/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2698.%20Find%20the%20Punishment%20Number%20of%20an%20Integer
 */
public class LT2698FindThePunishmentNumberOfAnInteger {
    public int punishmentNumber(int n) {
        return new Method1.Solution().punishmentNumber(n);
    }

    public int punishmentNumberV2(int n) {
        return new Method2.Solution().punishmentNumber(n);
    }

    /**
     * 解法 1 · 枚举 + DFS
     * 判断 $i^2$ 的十进制能否分割成若干段其和为 $i$。 $n ≤ 1000$，平方至多 $7$ 位，分割方案有限，枚举 $i$ 再 DFS 切分即可。 从左累积当前段，超过剩余目标则剪枝；切完时目标和为 $0$ 则合法，累加该平方。
     * 时间复杂度 O(n^{1 + 2 log_{10}^2})，空间复杂度 O(log n)。其中 n 为给定的正整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2698.Find%20the%20Punishment%20Number%20of%20an%20Integer/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int punishmentNumber(int n) {
                int ans = 0;
                for (int i = 1; i <= n; ++i) {
                    int x = i * i;
                    if (check(x + "", 0, i)) {
                        // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 82 → 182。
                        ans += x;
                    }
                }
                return ans;
            }

            private boolean check(String s, int i, int x) {
                int m = s.length();
                // 2. 边界自测  令 i 恰好等于 m，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if (i >= m) {
                    return x == 0;
                }
                int y = 0;
                for (int j = i; j < m; ++j) {
                    y = y * 10 + (s.charAt(j) - '0');
                    if (y > x) {
                        break;
                    }
                    if (check(s, j + 1, x - y)) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n^2)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2698.%20Find%20the%20Punishment%20Number%20of%20an%20Integer
     */
    public static class Method2 {
        public static class Solution {
          public int punishmentNumber(int n) {
            int ans = 0;
            for (int i = 1; i <= n; ++i)
              if (isPossible(0, 0, String.valueOf(i * i), 0, i))
                ans += i * i;

            return ans;
          }

          // Returns true if the sum of any split of `numChars` equals to the target.
          private boolean isPossible(int accumulate, int running, String numChars, int s, int target) {
            if (s == numChars.length())
              return target == accumulate + running;
            final int d = numChars.charAt(s) - '0';
            return isPossible(accumulate, running * 10 + d, numChars, s + 1, target) ||
                isPossible(accumulate + running, d, numChars, s + 1, target);
          }
        }
    }


    /**
     * 解法 3 · 深度优先搜索
     * 以 dfs(s, i, 0, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 把 $i^2$ 转成字符串 $s$，然后写一个递归，枚举 $s$ 分割出的第一个子串、第二个子串、……，把每个子串对应的整数值 $x$ 加到 $sum$ 中。 递归到终点时，如果 $sum=i$，则说明 $i$ 符合要求。 如果你不清楚怎么写这个递归，请看 回溯算法套路①子集型回溯【基础算法精讲 14】。 代码实现时，可以预处理 $[1,1000]$ 内的所有数的惩罚数。
     * 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/346/c/README.md
     */
    public static class Method3 {
        public static class Solution {
            private static final int[] PRE_SUM = new int[1001];

            static {
                for (int i = 1; i <= 1000; i++) {
                    char[] s = Integer.toString(i * i).toCharArray();
                    PRE_SUM[i] = PRE_SUM[i - 1] + (dfs(s, i, 0, 0) ? i * i : 0);
                }
            }

            private static boolean dfs(char[] s, int i, int p, int sum) {
                if (p == s.length) { // 递归终点
                    return sum == i; // i 符合要求
                }
                int x = 0;
                for (int j = p; j < s.length; j++) { // 枚举分割出从 s[p] 到 s[j] 的子串
                    x = x * 10 + s[j] - '0'; // 子串对应的整数值
                    if (dfs(s, i, j + 1, sum + x)) {
                        return true;
                    }
                }
                return false;
            }

            public int punishmentNumber(int n) {
                return PRE_SUM[n];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2698, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2698,\"name\":\"punishmentNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[10],\"expected\":182},{\"inputs\":[37],\"expected\":1478}]}";
}
