package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;
import java.util.Arrays;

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
 * LeetCode 3354 · 使数组元素等于零 / Make Array Elements Equal to Zero · Easy
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #926
 * https://leetcode.cn/problems/make-array-elements-equal-to-zero/
 * 枚举 + 前缀和、$O(n)$ space
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3354.Make%20Array%20Elements%20Equal%20to%20Zero/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3354.%20Make%20Array%20Elements%20Equal%20to%20Zero
 */
public class LT3354MakeArrayElementsEqualToZero {
    public int countValidSelections(int[] nums) {
        return new Method1.Solution().countValidSelections(nums);
    }

    public int countValidSelectionsV2(int[] nums) {
        return new Method2.Solution().countValidSelections(nums);
    }

    /**
     * 解法 1 · 枚举 + 前缀和
     * 从某个 $0$ 出发，遇到正数则减一并转向，问有多少起点与初始方向能使数组归零。 $n$ 允许线性枚举每个 $0$。 过程等价于左右两侧的总和需要匹配：左右相等则可朝任一方向；相差 $1$ 时只能先走向较大的一侧。 用前缀和 $l$ 与总和 $s$ 在一次遍历中判断每个 $0$，避免模拟每次移动。 假设我们初始向左移动，遇到了一个非零元素，那么我们就需要将这个元素减一，然后改变移动方向，继续移动。 因此，我们可以维护每个零值元素左侧的元素和 $l$，右侧元素的和 $s - l$。如果 $l = s - l$，即左侧元素和等于右侧元素和，那么我们可以选择当前零值元素，向左或向右移动，答案加 $2$；如果 $|l - (s - l)| = 1$，此时如果左侧元素和更大，那么我们可以选择当前零值元素，向左移动，答案加 $1$，如果右侧元素和更大，那么我们可以选择当前零值元素，向右移动，答案加 $1$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3354.Make%20Array%20Elements%20Equal%20to%20Zero/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countValidSelections(int[] nums) {
                int s = Arrays.stream(nums).sum();
                int ans = 0, l = 0;
                for (int x : nums) {
                    if (x != 0) {
                        l += x;
                    } else if (l * 2 == s) {
                        ans += 2;
                    } else if (Math.abs(l * 2 - s) <= 1) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · $O(n)$ space
     * 完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3354.%20Make%20Array%20Elements%20Equal%20to%20Zero
     */
    public static class Method2 {
        public static class Solution {
          public int countValidSelections(int[] nums) {
            int ans = 0;
            int prefix = 0;
            int suffix = Arrays.stream(nums).sum();

            for (int i = 0; i < nums.length; ++i) {
              suffix -= nums[i];
              prefix += nums[i];
              if (nums[i] > 0)
                continue;
              if (prefix == suffix)
                ans += 2; // Go to either direction.
              if (Math.abs(prefix - suffix) == 1)
                ans += 1; // Go to the direction with the larger sum.
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 代码使用递归调用。 完整实现位于本题的 Java 文件。返回处 `return true` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3354.java
     */
    public static class Method3 {
        public static class Solution {
        public int countValidSelections(int[] nums) {
            int count = 0;
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] == 0) {
                    if (isValidWithMoveDirection(nums, i, true)) {
                        count++;
                    }
                    if (isValidWithMoveDirection(nums, i, false)) {
                        count++;
                    }
                }
            }
            return count;
        }

        private boolean isValidWithMoveDirection(int[] nums, int index, boolean moveLeft) {
            int[] copy = Arrays.copyOf(nums, nums.length);
            while (index >= 0 && index < nums.length) {
                if (moveLeft) {
                    if (copy[index] > 0) {
                        copy[index]--;
                        moveLeft = !moveLeft;
                        index++;
                    } else {
                        index--;
                    }
                } else {
                    if (copy[index] > 0) {
                        copy[index]--;
                        moveLeft = !moveLeft;
                        index--;
                    } else {
                        index++;
                    }
                }
            }
            for (int num : copy) {
                if (num != 0) {
                    return false;
                }
            }
            return true;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3354, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3354,\"name\":\"countValidSelections\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,0,2,0,3]],\"expected\":2},{\"inputs\":[[2,3,4,0,4,1,0]],\"expected\":0}]}";
}
