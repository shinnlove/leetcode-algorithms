package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 922 · 按奇偶排序数组 II / Sort Array By Parity II · Easy
 * 配套笔记  ../LT_0922_双指针_按奇偶排序数组_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,2,5,7]] → [4,5,2,7]
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1021
 * https://leetcode.cn/problems/sort-array-by-parity-ii/
 * 双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0922.Sort%20Array%20By%20Parity%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/922.%20Sort%20Array%20By%20Parity%20II
 */
public class LT0922SortArrayByParityII {
    public int[] sortArrayByParityII(int[] nums) {
        return new Method1.Solution().sortArrayByParityII(nums);
    }

    public int[] sortArrayByParityIIV2(int[] nums) {
        return new Method2.Solution().sortArrayByParityII(nums);
    }

    /**
     * 解法 1 · 双指针
     * 偶数下标放偶数、奇数下标放奇数，且两种数各占一半。另开数组按奇偶分发即可，但可原地完成。 $i$ 只扫偶数下标，若该位为奇，则 $j$ 在奇数下标找一个偶数交换； $j$ 只增不减，线性完成。 我们用两个指针 $i$ 和 $j$ 分别指向偶数下标和奇数下标，初始时 $i = 0$, $j = 1$。 当 $i$ 指向偶数下标时，如果 $nums[i]$ 是奇数，那么我们需要找到一个奇数下标 $j$，使得 $nums[j]$ 是偶数，然后交换 $nums[i]$ 和 $nums[j]$。继续遍历，直到 $i$ 指向数组末尾。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums[i] 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0922.Sort%20Array%20By%20Parity%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] sortArrayByParityII(int[] nums) {
                for (int i = 0, j = 1; i < nums.length; i += 2) {
                    if (nums[i] % 2 == 1) {
                        while (nums[j] % 2 == 1) {
                            j += 2;
                        }
                        int t = nums[i];
                        nums[i] = nums[j];
                        nums[j] = t;
                    }
                }
                return nums;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 指针或累积值顺序推进，共 O(n) 时间、O(1) 辅助；若有两条输入则 n 取两者长度之和。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/922.%20Sort%20Array%20By%20Parity%20II
     */
    public static class Method2 {
        public static class Solution {
          public int[] sortArrayByParityII(int[] nums) {
            final int n = nums.length;

            for (int i = 0, j = 1; i < n; i += 2, j += 2) {
              while (i < n && nums[i] % 2 == 0)
                i += 2;
              while (j < n && nums[j] % 2 == 1)
                j += 2;
              // 边界自测  令 i 恰好等于 n，不会进入这一分支。若改变比较符号，最小反例是什么？
              if (i < n) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
              }
            }

            return nums;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(922, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":922,\"name\":\"sortArrayByParityII\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,2,5,7]],\"expected\":[4,5,2,7]},{\"inputs\":[[2,3]],\"expected\":[2,3]}]}";
}
