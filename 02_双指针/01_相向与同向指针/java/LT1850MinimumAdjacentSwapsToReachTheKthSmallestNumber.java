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
 * LeetCode 1850 · 邻位交换的最小次数 / Minimum Adjacent Swaps to Reach the Kth Smallest Number · Medium
 * 配套笔记  ../LT_1850_双指针_邻位交换的最小次数.md
 * 手算样例 1（参数列表 → 参考结果）  ["5489355142",4] → 2
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1284
 * https://leetcode.cn/problems/minimum-adjacent-swaps-to-reach-the-kth-smallest-number/
 * 求下一个排列 + 逆序对、双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1850.Minimum%20Adjacent%20Swaps%20to%20Reach%20the%20Kth%20Smallest%20Number/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1850.%20Minimum%20Adjacent%20Swaps%20to%20Reach%20the%20Kth%20Smallest%20Number
 */
public class LT1850MinimumAdjacentSwapsToReachTheKthSmallestNumber {
    public int getMinSwaps(String num, int k) {
        return new Method1.Solution().getMinSwaps(num, k);
    }

    public int getMinSwapsV2(String num, int k) {
        return new Method2.Solution().getMinSwaps(num, k);
    }

    /**
     * 解法 1 · 求下一个排列 + 逆序对
     * 先得到第 $k$ 个下一排列，再问原串用相邻交换变成它的最少次数。数字可重复，不能把位置一一对应成置换后再随意交换。 调用 $k$ 次下一排列得到目标 $s$。把原串每个数字的出现下标按顺序记下来，再按 $s$ 从左到右贪心取同数字的下一个下标，得到一个排列。相邻交换次数等于该排列的逆序对数。
     * 时间复杂度 O(n(k + n))，空间复杂度 O(n)。其中 n 是 num 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1850.Minimum%20Adjacent%20Swaps%20to%20Reach%20the%20Kth%20Smallest%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int getMinSwaps(String num, int k) {
                char[] s = num.toCharArray();
                for (int i = 0; i < k; ++i) {
                    nextPermutation(s);
                }
                List<Integer>[] d = new List[10];
                Arrays.setAll(d, i -> new ArrayList<>());
                int n = s.length;
                for (int i = 0; i < n; ++i) {
                    d[num.charAt(i) - '0'].add(i);
                }
                int[] idx = new int[10];
                int[] arr = new int[n];
                for (int i = 0; i < n; ++i) {
                    arr[i] = d[s[i] - '0'].get(idx[s[i] - '0']++);
                }
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < i; ++j) {
                        if (arr[j] > arr[i]) {
                            ++ans;
                        }
                    }
                }
                return ans;
            }

            private boolean nextPermutation(char[] nums) {
                int n = nums.length;
                int i = n - 2;
                while (i >= 0 && nums[i] >= nums[i + 1]) {
                    --i;
                }
                // 边界自测  令 i 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (i < 0) {
                    return false;
                }
                int j = n - 1;
                while (j >= 0 && nums[i] >= nums[j]) {
                    --j;
                }
                swap(nums, i++, j);
                for (j = n - 1; i < j; ++i, --j) {
                    swap(nums, i, j);
                }
                return true;
            }

            private void swap(char[] nums, int i, int j) {
                char t = nums[i];
                nums[i] = nums[j];
                nums[j] = t;
            }
        }
    }

    /**
     * 解法 2 · 双指针
     * 长 n 的数串重复做 k 次 next_permutation 成本 O(kn)，再用邻接交换追齐时最坏 O(n²)，复制可变数字数组 O(n)。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1850.%20Minimum%20Adjacent%20Swaps%20to%20Reach%20the%20Kth%20Smallest%20Number
     */
    public static class Method2 {
        public static class Solution {
          public int getMinSwaps(String num, int k) {
            int[] original = new int[num.length()];

            for (int i = 0; i < original.length; ++i)
              original[i] = num.charAt(i) - '0';

            int[] permutated = original.clone();

            for (int i = 0; i < k; ++i)
              nextPermutation(permutated);

            return countSteps(original, permutated);
          }

          public void nextPermutation(int[] nums) {
            final int n = nums.length;

            // From the back to the front, find the first num < nums[i + 1].
            int i;
            for (i = n - 2; i >= 0; --i)
              if (nums[i] < nums[i + 1])
                break;

            // From the back to the front, find the first num > nums[i] and swap it with nums[i].
            // 边界自测  令 i 恰好等于 0，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if (i >= 0)
              for (int j = n - 1; j > i; --j)
                if (nums[j] > nums[i]) {
                  swap(nums, i, j);
                  break;
                }

            // Reverse nums[i + 1..n - 1].
            reverse(nums, i + 1, n - 1);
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

          private int countSteps(int[] A, int[] B) {
            int count = 0;

            for (int i = 0, j = 0; i < A.length; ++i) {
              j = i;
              while (A[i] != B[j])
                ++j;
              while (i < j) {
                swap(B, j, j - 1);
                --j;
                ++count;
              }
            }

            return count;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1850, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1850,\"name\":\"getMinSwaps\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"5489355142\",4],\"expected\":2},{\"inputs\":[\"11112\",4],\"expected\":4},{\"inputs\":[\"00123\",1],\"expected\":1}]}";
}
