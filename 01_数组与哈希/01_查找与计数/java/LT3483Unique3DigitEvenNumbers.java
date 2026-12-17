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
 * LeetCode 3483 · 不同三位偶数的数目 / Unique 3-Digit Even Numbers · Easy
 * 配套笔记  ../LT_3483_数组与哈希_不同三位偶数的数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → 12
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #867
 * https://leetcode.cn/problems/unique-3-digit-even-numbers/
 * 哈希表 + 枚举、哈希集合、回溯、枚举个位数 + 组合数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3483.Unique%203-Digit%20Even%20Numbers/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3483.%20Unique%203-Digit%20Even%20Numbers
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/152/a/README.md
 */
public class LT3483Unique3DigitEvenNumbers {
    public int totalNumbers(int[] digits) {
        return new Method1.Solution().totalNumbers(digits);
    }

    public int totalNumbersV2(int[] digits) {
        return new Method2.Solution().totalNumbers(digits);
    }

    public int totalNumbersV3(int[] digits) {
        return new Method3.Solution().totalNumbers(digits);
    }

    /**
     * 解法 1 · 哈希表 + 枚举
     * 从至多 $10$ 个数字里组成互不相同下标的三位偶数，统计不同数值。 $n^3≤ 10^3$，三重枚举足够。 个位必须偶数，百位不能为 $0$，三个下标两两不同。集合去重避免同一数字多种下标组合被算多次。 最外层枚举个位偶数 $a$，再枚举十位 $b$、百位 $c$，加入 $100c+10b+a$。
     * 时间复杂度 O(n^3)，空间复杂度 O(n^3)。其中 n 为数组 digits 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3483.Unique%203-Digit%20Even%20Numbers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int totalNumbers(int[] digits) {
                Set<Integer> s = new HashSet<>();
                int n = digits.length;
                for (int i = 0; i < n; ++i) {
                    if (digits[i] % 2 == 1) {
                        continue;
                    }
                    for (int j = 0; j < n; ++j) {
                        if (i == j) {
                            continue;
                        }
                        for (int k = 0; k < n; ++k) {
                            if (digits[k] == 0 || k == i || k == j) {
                                continue;
                            }
                            // 样例 1 中，观察本行执行后 s 的变化（节选）  [312] → [312,412] → [132,312,412] → [432,132,312,412]。
                            s.add(digits[k] * 100 + digits[j] * 10 + digits[i]);
                        }
                    }
                }
                return s.size();
            }
        }
    }

    /**
     * 解法 2 · 哈希集合、回溯
     * 时间 O(n^3)，空间 O(n^3)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3483.%20Unique%203-Digit%20Even%20Numbers
     */
    public static class Method2 {
        public static class Solution {
          public int totalNumbers(int[] digits) {
            Set<Integer> nums = new HashSet<>();
            int[] perm = digits.clone();

            // 1. 直接重排 perm 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            Arrays.sort(perm);

            do {
              final int a = perm[0];
              final int b = perm[1];
              final int c = perm[2];
              if (a != 0 && c % 2 == 0) {
                // 2. 样例 1 中，观察本行执行后 nums 的变化（节选）  [124] → [132,124] → [132,134,124] → [132,134,124,142]。
                nums.add(a * 100 + b * 10 + c);
              }
            } while (nextPermutation(perm));

            return nums.size();
          }

          private boolean nextPermutation(int[] nums) {
            final int n = nums.length;

            // From the back to the front, find the first num < nums[i + 1].
            int i;
            for (i = n - 2; i >= 0; --i)
              if (nums[i] < nums[i + 1])
                break;

            if (i < 0)
              return false;

            // From the back to the front, find the first num > nums[i] and swap it with
            // nums[i].
            for (int j = n - 1; j > i; --j)
              if (nums[j] > nums[i]) {
                swap(nums, i, j);
                break;
              }

            // Reverse nums[i + 1..n - 1].
            reverse(nums, i + 1, n - 1);
            return true;
          }

          private void reverse(int[] nums, int l, int r) {
            while (l < r)
              swap(nums, l++, r--);
          }

          private void swap(int[] nums, int i, int j) {
            final int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
          }
        }
    }

    /**
     * 解法 3 · 枚举个位数 + 组合数学
     * - 时间复杂度：$O(n^3)$，其中 $n$ 是 $digits$ 的长度。 - 空间复杂度：$O(n^3)$。 偶数的个位数必须是偶数。 枚举个位数为 $d = 0,2,4,6,8$。 消耗一个 $d$ 后，在剩余数字中： - 设有 $kinds$ 种数字，那么十位有 $kinds$ 种填法。 - 设有 $nonZeros$ 种非零数字，那么百位有 $nonZeros$ 种填法。 - 设有 $singles$ 种恰好出现一次的非零数字，那么十位百位都填这种数字的方案是不合法的，要减去。 所以百位和十位有 $$ kinds· nonZeros - singles $$ 种填法。
     * 枚举三位偶数或三个数位；值域固定为 100…998。按输入频次验算时 O(n+1000·3)，辅助 O(10+结果数)；枚举输入下标的基线最多 O(n³)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/152/a/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int totalNumbers(int[] digits) {
                int[] cnt = new int[10];
                for (int d : digits) {
                    // 1. cnt 以 d 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    cnt[d]++;
                }

                int nonZeros = 0;
                int kinds = 0;
                int singles = 0;
                for (int d = 0; d < 10; d++) {
                    if (cnt[d] == 0) {
                        continue;
                    }
                    // 2. 样例 1 中，观察本行执行后 kinds 的变化（节选）  1 → 2 → 3 → 4。
                    kinds++;
                    if (d > 0) {
                        nonZeros++;
                        if (cnt[d] == 1) {
                            singles++;
                        }
                    }
                }

                int ans = 0;

                // 枚举个位填偶数 d
                for (int d = 0; d < 10; d += 2) {
                    int c = cnt[d];
                    if (c == 0) {
                        continue;
                    }

                    // 十位填任意数字
                    int k = kinds;
                    if (c == 1) {
                        k--;
                    }

                    // 百位填任意非零数字
                    int nz = nonZeros;
                    if (d > 0 && c == 1) {
                        nz--;
                    }

                    // 恰好出现一次的非零数字，不能同时填入十位和百位
                    int s = singles;
                    if (d > 0) {
                        if (c == 1) {
                            s--;
                        } else if (c == 2) {
                            s++; // 个位数填入 d 后，d 恰好出现一次
                        }
                    }

                    ans += k * nz - s;
                }

                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3483, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3483,\"name\":\"totalNumbers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4]],\"expected\":12},{\"inputs\":[[0,2,2]],\"expected\":2},{\"inputs\":[[6,6,6]],\"expected\":1},{\"inputs\":[[1,3,5]],\"expected\":0}]}";
}
