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
 * LeetCode 1399 · 统计最大组的数目 / Count Largest Group · Easy
 * 配套笔记  ../LT_1399_数组与哈希_统计最大组的数目.md
 * 手算样例 1（参数列表 → 参考结果）  [13] → 4
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #838
 * https://leetcode.cn/problems/count-largest-group/
 * 哈希表或数组、逐项迭代、暴力枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1399.Count%20Largest%20Group/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1399.%20Count%20Largest%20Group
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/23/a/1399.md
 */
public class LT1399CountLargestGroup {
    public int countLargestGroup(int n) {
        return new Method1.Solution().countLargestGroup(n);
    }

    public int countLargestGroupV2(int n) {
        return new Method2.Solution().countLargestGroup(n);
    }

    public int countLargestGroupV3(int n) {
        return new Method3.Solution().countLargestGroup(n);
    }

    /**
     * 解法 1 · 哈希表或数组
     * $1$ 到 $n$ 按数位和分组，问最大组的组数。 $n ≤ 10^4$，数位和不超过 $36$。枚举每个数累加数位和，用计数表维护各组大小，同步更新当前最大组大小及其出现次数。 我们注意到数字范围不超过 $10^4$，因此数位和的范围也不超过 $9 × 4 = 36$，因此我们可以用哈希表或者一个长度为 $40$ 的数组 $cnt$ 来统计每个数位和的个数，用一个变量 $mx$ 表示最大的数位和个数。 我们在 $[1,..n]$ 中枚举每个数，计算其数位和 $s$，然后将 $cnt[s]$ 加 $1$，如果 $mx \lt cnt[s]$，则更新 $mx = cnt[s]$，并将 $ans$ 置为 $1$，如果 $mx = cnt[s]$，则将 $ans$ 加 $1$。 最后返回 $ans$ 即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为给定的数字。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1399.Count%20Largest%20Group/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countLargestGroup(int n) {
                int[] cnt = new int[40];
                int ans = 0, mx = 0;
                for (int i = 1; i <= n; ++i) {
                    int s = 0;
                    for (int x = i; x > 0; x /= 10) {
                        // 1. 样例 1 中，观察本行执行后 s 的变化（节选）  1 → 2 → 3 → 4。
                        s += x % 10;
                    }
                    // 2. cnt 以 s 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[s];
                    if (mx < cnt[s]) {
                        mx = cnt[s];
                        ans = 1;
                    } else if (mx == cnt[s]) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1399.%20Count%20Largest%20Group
     */
    public static class Method2 {
        public static class Solution {
          public int countLargestGroup(int n) {
            int[] count = new int[9 * 4 + 1];
            for (int i = 1; i <= n; ++i)
              // 1. count 以 getDigitSum(i) 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
              ++count[getDigitSum(i)];
            final int mx = Arrays.stream(count).max().getAsInt();
            return (int) Arrays.stream(count).filter(c -> c == mx).count();
          }

          private int getDigitSum(int num) {
            int digitSum = 0;
            while (num > 0) {
              // 2. 样例 1 中，观察本行执行后 digitSum 的变化（节选）  1 → 2 → 3 → 4。
              digitSum += num % 10;
              num /= 10;
            }
            return digitSum;
          }
        }
    }

    /**
     * 解法 3 · 暴力枚举
     * n 个整数逐位处理，设最大值 M。时间 O(n log₁₀(M+1))，散列表空间 O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/23/a/1399.md
     */
    public static class Method3 {
        public static class Solution {
            public int countLargestGroup(int n) {
                int m = String.valueOf(n).length();
                int[] cnt = new int[m * 9 + 1]; // 数位和 <= 9m
                int maxCnt = 0;
                int ans = 0;
                for (int i = 1; i <= n; i++) {
                    int ds = calcDigitSum(i);
                    // 1. cnt 以 ds 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    cnt[ds]++;
                    // 维护 maxCnt 以及 maxCnt 的出现次数
                    if (cnt[ds] > maxCnt) {
                        maxCnt = cnt[ds];
                        ans = 1;
                    } else if (cnt[ds] == maxCnt) {
                        ans++;
                    }
                }
                return ans;
            }

            private int calcDigitSum(int num) {
                int ds = 0;
                while (num > 0) {
                    // 2. 样例 1 中，观察本行执行后 ds 的变化（节选）  1 → 2 → 3 → 4。
                    ds += num % 10;
                    num /= 10;
                }
                return ds;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1399, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1399,\"name\":\"countLargestGroup\",\"systemdesign\":false,\"examples\":[{\"inputs\":[13],\"expected\":4},{\"inputs\":[2],\"expected\":2}]}";
}
