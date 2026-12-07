package com.shinnlove.springall.algorithm.leetcode.prefix_13.difference;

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
 * LeetCode 2772 · 使数组中的所有元素都等于零 / Apply Operations to Make All Array Elements Equal to Zero · Medium
 * 13_前后缀与差分 / 04_差分与事件累加 · 全局 #1621
 * https://leetcode.cn/problems/apply-operations-to-make-all-array-elements-equal-to-zero/
 * 差分数组 + 前缀和、BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2772.Apply%20Operations%20to%20Make%20All%20Array%20Elements%20Equal%20to%20Zero/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2772.%20Apply%20Operations%20to%20Make%20All%20Array%20Elements%20Equal%20to%20Zero
 */
public class LT2772ApplyOperationsToMakeAllArrayElementsEqualToZero {
    public boolean checkArray(int[] nums, int k) {
        return new Method1.Solution().checkArray(nums, k);
    }

    public boolean checkArrayV2(int[] nums, int k) {
        return new Method2.Solution().checkArray(nums, k);
    }

    /**
     * 解法 1 · 差分数组 + 前缀和
     * 每次把长度为 $k$ 的窗口同时减 $1$，问能否把数组减成全零。模拟每次减一会超时，且必须从左到右确定每个位置被减的次数。 最左的非零位置 $i$ 只能靠覆盖 $i$ 的窗口来消掉，次数即为当前值。差分数组记录这段区间减操作，扫描时用前缀和还原实际值；若变负或窗口越界则失败。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2772.Apply%20Operations%20to%20Make%20All%20Array%20Elements%20Equal%20to%20Zero/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean checkArray(int[] nums, int k) {
                int n = nums.length;
                int[] d = new int[n + 1];
                int s = 0;
                for (int i = 0; i < n; ++i) {
                    s += d[i];
                    nums[i] += s;
                    if (nums[i] == 0) {
                        continue;
                    }
                    if (nums[i] < 0 || i + k > n) {
                        return false;
                    }
                    s -= nums[i];
                    d[i + k] += nums[i];
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · BFS
     * 完整实现位于本题的 Java 文件。返回处 `return dq.getLast() == 0` 给出了这一版最终取值的位置。
     * 时间 O(n)，空间 O(k)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2772.%20Apply%20Operations%20to%20Make%20All%20Array%20Elements%20Equal%20to%20Zero
     */
    public static class Method2 {
        public static class Solution {
          public boolean checkArray(int[] nums, int k) {
            if (k == 1)
              return true;

            int needDecrease = 0;
            // Store nums[i - k + 1..i] with decreasing nums[i - k + 1].
            Deque<Integer> dq = new ArrayDeque<>();

            for (int i = 0; i < nums.length; ++i) {
              if (i >= k)
                needDecrease -= dq.pollFirst();
              if (nums[i] < needDecrease)
                return false;
              final int decreasedNum = nums[i] - needDecrease;
              dq.offerLast(decreasedNum);
              needDecrease += decreasedNum;
            }

            return dq.getLast() == 0;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2772, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2772,\"name\":\"checkArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,2,3,1,1,0],3],\"expected\":true},{\"inputs\":[[1,3,1,1],2],\"expected\":false}]}";
}
