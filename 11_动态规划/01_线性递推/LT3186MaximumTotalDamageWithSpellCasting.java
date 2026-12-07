package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 3186 · 施咒的最大总伤害 / Maximum Total Damage With Spell Casting · Medium
 * 11_动态规划 / 01_线性递推 · 全局 #973
 * https://leetcode.cn/problems/maximum-total-damage-with-spell-casting/
 * 二分查找 + 记忆化搜索、二分查找 + 动态规划、动态规划、排序、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3186.Maximum%20Total%20Damage%20With%20Spell%20Casting/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3186.%20Maximum%20Total%20Damage%20With%20Spell%20Casting
 */
public class LT3186MaximumTotalDamageWithSpellCasting {
    public long maximumTotalDamage(int[] power) {
        return new Method1.Solution().maximumTotalDamage(power);
    }

    public long maximumTotalDamageV2(int[] power) {
        return new Method2.Solution().maximumTotalDamage(power);
    }

    public long maximumTotalDamageV3(int[] power) {
        return new Method3.Solution().maximumTotalDamage(power);
    }

    /**
     * 解法 1 · 二分查找 + 记忆化搜索
     * 选一个伤害 $x$ 就不能再选 $[x-2,x+2]$ 中的其他值，相同 $x$ 可全选。对每个互异伤害做子集枚举是指数的。 排序后决策变为：跳过当前值的全部副本，或收下它们并跳到第一个大于 $x+2$ 的位置。下一位置可用二分预计算。 记忆化 $dfs(i)=max(dfs(i+cnt[x]),\,x· cnt[x]+dfs(nxt[i]))$。每个互异伤害只展开一次。 我们可以先对数组 $power$ 进行排序，用一个哈希表 $cnt$ 来记录每个伤害值的出现次数，然后遍历数组 $power$，对于每个伤害值 $x$，我们可以得出使用伤害值为 $x$ 的咒语时，可以使用的下一个伤害值的索引，即第一个大于 $x + 2$ 的伤害值的索引，我们可以使用二分查找来找到这个索引，记录在数组 $nxt$ 中。 接下来，我们定义一个函数 $dfs$，用来计算从第 $i$ 个伤害值开始，可以获得的最大伤害值。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 power 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3186.Maximum%20Total%20Damage%20With%20Spell%20Casting/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Long[] f;
            private int[] power;
            private Map<Integer, Integer> cnt;
            private int[] nxt;
            private int n;

            public long maximumTotalDamage(int[] power) {
                // 选一个伤害 x 就不能再选 [x-2,x+2] 中的其他值，相同 x 可全选。对每个互异伤害做子集枚举是指数的。 排序后决策变为：跳过当前值的全部副本，或收下它们并跳到第一个大于 x+2 的位置。下一位置可用二分预计算。 记忆化 dfs(i)=\max(dfs(i+cnt[x]),\,x\cdot cnt[x]+dfs(nxt[i]))。每个互异伤害只展开一次。
                // 此处排序会修改被排序数组；若它直接引用入参，需留意调用方是否要求保留原顺序。
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(power);
                this.power = power;
                n = power.length;
                f = new Long[n];
                cnt = new HashMap<>(n);
                nxt = new int[n];
                for (int i = 0; i < n; ++i) {
                    cnt.merge(power[i], 1, Integer::sum);
                    int l = Arrays.binarySearch(power, power[i] + 3);
                    l = l < 0 ? -l - 1 : l;
                    nxt[i] = l;
                }
                return dfs(0);
            }

            private long dfs(int i) {
                if (i >= n) {
                    return 0;
                }
                if (f[i] != null) {
                    return f[i];
                }
                long a = dfs(i + cnt.get(power[i]));
                long b = 1L * power[i] * cnt.get(power[i]) + dfs(nxt[i]);
                return f[i] = Math.max(a, b);
            }
        }
    }

    /**
     * 解法 2 · 二分查找 + 动态规划
     * 选一个伤害 $x$ 就不能再选 $[x-2,x+2]$ 里的其他值，相同的 $x$ 可以全部收下。 $n$ 可达 $10^5$，按互异伤害做子集枚举是指数的。 排序后，跳过当前值总会先调用更靠后的下标。伤害互异且彼此相邻时，每次只前进 $1$，调用链长度为 $n$，栈会溢出。 更靠后的下标在从末尾往前走时已经就绪。令 $f[i]$ 为从下标 $i$ 起的最大伤害：跳过落到 $i+cnt[x]$，收下落到第一个大于 $x+2$ 的位置，该位置由二分预先算好。 先对数组 $power$ 排序，用哈希表 $cnt$ 记录每个伤害值的出现次数。对每个下标 $i$，二分找到第一个大于 $power[i] + 2$ 的位置，记为 $nxt[i]$。 令 $f[i]$ 表示从下标 $i$ 开始能够获得的最大伤害， $f[n] = 0$，答案为 $f[0]$。 从 $i = n - 1$ 填到 $0$。记 $x = power[i]$。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 power 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3186.Maximum%20Total%20Damage%20With%20Spell%20Casting/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long maximumTotalDamage(int[] power) {
                // 选一个伤害 x 就不能再选 [x-2,x+2] 里的其他值，相同的 x 可以全部收下。 n 可达 10^5，按互异伤害做子集枚举是指数的。 排序后，跳过当前值总会先调用更靠后的下标。伤害互异且彼此相邻时，每次只前进 1，调用链长度为 n，栈会溢出。 更靠后的下标在从末尾往前走时已经就绪。令 f[i] 为从下标 i 起的最大伤害：跳过落到 i+cnt[x]，收下落到第一个大于 x+2 的位置，该位置由二分预先算好。
                // 此处排序会修改被排序数组；若它直接引用入参，需留意调用方是否要求保留原顺序。
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(power);
                int n = power.length;
                Map<Integer, Integer> cnt = new HashMap<>(n);
                int[] nxt = new int[n];
                for (int i = 0; i < n; ++i) {
                    cnt.merge(power[i], 1, Integer::sum);
                    int l = Arrays.binarySearch(power, power[i] + 3);
                    l = l < 0 ? -l - 1 : l;
                    nxt[i] = l;
                }
                long[] f = new long[n + 1];
                for (int i = n - 1; i >= 0; --i) {
                    int j = i + cnt.get(power[i]);
                    long a = j <= n ? f[j] : 0;
                    long b = 1L * power[i] * cnt.get(power[i]) + f[nxt[i]];
                    f[i] = Math.max(a, b);
                }
                return f[0];
            }
        }
    }

    /**
     * 解法 3 · 动态规划、排序、哈希计数
     * 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 O(sort)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3186.%20Maximum%20Total%20Damage%20With%20Spell%20Casting
     */
    public static class Method3 {
        public static class Solution {
          public long maximumTotalDamage(int[] power) {
            Map<Integer, Integer> count = new HashMap<>();

            for (final int damage : power)
              count.merge(damage, 1, Integer::sum);

            List<Integer> uniqueDamages = getSortedUniqueDamages(count);
            final int n = uniqueDamages.size();
            // dp[i][k] := the maximum damage using uniqueDamages[0..i], where k
            // indicates if the i-th damage is used
            long[][] dp = new long[n][2];

            for (int i = 0; i < n; ++i) {
              final int damage = uniqueDamages.get(i);
              if (i == 0) {
                // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                dp[0][0] = 0;
                dp[0][1] = (long) damage * count.get(damage);
                continue;
              }
              dp[i][0] = Math.max(dp[i - 1][0], dp[i - 1][1]);
              dp[i][1] = (long) damage * count.get(damage);
              if (i >= 1 && uniqueDamages.get(i - 1) != damage - 1 &&
                  uniqueDamages.get(i - 1) != damage - 2) {
                dp[i][1] += Math.max(dp[i - 1][0], dp[i - 1][1]);
              } else if (i >= 2 && uniqueDamages.get(i - 2) != damage - 2) {
                dp[i][1] += Math.max(dp[i - 2][0], dp[i - 2][1]);
              } else if (i >= 3) {
                dp[i][1] += Math.max(dp[i - 3][0], dp[i - 3][1]);
              }
            }

            return Math.max(dp[n - 1][0], dp[n - 1][1]);
          }

          private List<Integer> getSortedUniqueDamages(Map<Integer, Integer> count) {
            List<Integer> uniqueDamages = new ArrayList<>(count.keySet());
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            Collections.sort(uniqueDamages);
            return uniqueDamages;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3186, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3186,\"name\":\"maximumTotalDamage\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,3,4]],\"expected\":6},{\"inputs\":[[7,1,6,6]],\"expected\":13}]}";
}
