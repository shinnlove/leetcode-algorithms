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
 * LeetCode 189 · 轮转数组 / Rotate Array · Medium
 * 配套笔记  ../LT_0189_双指针_轮转数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6,7],3] → [5,6,7,1,2,3,4]
 * 自测  向右移动 k 步等价于移动 k 对 n 取余后的步数。先用 k=n 验证原序列不变。
 * 02_双指针 / 01_相向与同向指针 · 全局 #34
 * https://leetcode.cn/problems/rotate-array/
 * 三次翻转、按置换环搬移、辅助数组按目标下标放置
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0189.Rotate%20Array/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rotate-array.md
 */
public class LT0189RotateArray {
    public void rotate(int[] nums, int k) {
        new Method1.Solution().rotate(nums, k);
    }

    public void rotateV2(int[] nums, int k) {
        new Method2.Solution().rotate(nums, k);
    }

    public void rotateV3(int[] nums, int k) {
        new Method3.Solution().rotate(nums, k);
    }

    /**
     * 解法 1 · 三次翻转
     * 右旋 $k$ 步。开新数组再拷回是 $O(n)$ 空间； $n≤ 10^5$，进阶要原地。右旋 $k$ 位等于「后 $k$ 个移到前面」。整体反转后，前 $k$ 与后 $n-k$ 再各自反转，三段翻转完成轮换，只交换元素。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0189.Rotate%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] nums;

            public void rotate(int[] nums, int k) {
                this.nums = nums;
                int n = nums.length;
                k %= n;
                reverse(0, n - 1);
                reverse(0, k - 1);
                reverse(k, n - 1);
            }

            private void reverse(int i, int j) {
                for (; i < j; ++i, --j) {
                    int t = nums[i];
                    nums[i] = nums[j];
                    nums[j] = t;
                }
            }
        }
    }

    /**
     * 解法 2 · 按置换环搬移
     * We can rotate in-place by following cycles. Starting from any position, we move the element to its destination, then move the displaced element to its destination, and so on until we return to the starting position. If the cycle doesn't cover all elements (which happens when `n` and `k` share a common divisor), we start a new cycle from the next position. This ensures every element is moved exactly once.
     * 时间: O(n) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rotate-array.md
     */
    public static class Method2 {
        public static class Solution {
            public void rotate(int[] nums, int k) {
                int n = nums.length;
                k %= n;
                int count = 0;

                for (int start = 0; count < n; start++) {
                    int current = start;
                    int prev = nums[start];
                    do {
                        // 样例 1 中，观察本行执行后 nextIdx 的变化（节选）  3 → 6 → 2 → 5。
                        int nextIdx = (current + k) % n;
                        int temp = nums[nextIdx];
                        nums[nextIdx] = prev;
                        prev = temp;
                        current = nextIdx;
                        count++;
                    } while (start != current);
                }
            }
        }
    }

    /**
     * 解法 3 · 辅助数组按目标下标放置
     * Instead of repeatedly shifting elements, we can directly compute the final position of each element. If an element is at index `i`, after rotation it will be at index `(i + k) % n`. By using a temporary array to store the rotated result, we can place each element in its correct position in a single pass, then copy everything back.
     * 时间: O(n) 空间: O(n) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rotate-array.md
     */
    public static class Method3 {
        public static class Solution {
            public void rotate(int[] nums, int k) {
                int n = nums.length;
                int[] tmp = new int[n];
                for (int i = 0; i < n; i++) {
                    tmp[(i + k) % n] = nums[i];
                }
                for (int i = 0; i < n; i++) {
                    nums[i] = tmp[i];
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(189, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":189,\"name\":\"rotate\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5,6,7],3],\"expected\":[5,6,7,1,2,3,4]},{\"inputs\":[[-1,-100,3,99],2],\"expected\":[3,99,-1,-100]},{\"inputs\":[[5,-5,-5],1],\"expected\":[-5,5,-5]},{\"inputs\":[[-5,-1,3],3],\"expected\":[-5,-1,3]},{\"inputs\":[[5,-3,2],2],\"expected\":[-3,2,5]},{\"inputs\":[[0,0,-1,-5],1],\"expected\":[-5,0,0,-1]},{\"inputs\":[[3,-3,3,4,-1],2],\"expected\":[4,-1,3,-3,3]},{\"inputs\":[[5,-5,1,4,-3,1],1],\"expected\":[1,5,-5,1,4,-3]},{\"inputs\":[[4,-1,-3,-3,0],3],\"expected\":[-3,-3,0,4,-1]},{\"inputs\":[[-1],1],\"expected\":[-1]},{\"inputs\":[[5,-5,5,1,3,4],1],\"expected\":[4,5,-5,5,1,3]},{\"inputs\":[[-4,0,5,-5,5,-3,-4,4,0],7],\"expected\":[5,-5,5,-3,-4,4,0,-4,0]},{\"inputs\":[[5,-2,-1,2,-4,1,0,-3,5],3],\"expected\":[0,-3,5,5,-2,-1,2,-4,1]},{\"inputs\":[[2,-4,1,0,-4,-4,3],3],\"expected\":[-4,-4,3,2,-4,1,0]},{\"inputs\":[[3,-5,-2,3,-4,0,2],6],\"expected\":[-5,-2,3,-4,0,2,3]},{\"inputs\":[[3,3,5,2,2,-5,-2],6],\"expected\":[3,5,2,2,-5,-2,3]},{\"inputs\":[[-3,5],2],\"expected\":[-3,5]},{\"inputs\":[[5,1,-2,5,-1,-1],2],\"expected\":[-1,-1,5,1,-2,5]},{\"inputs\":[[1,5,5,2,-4,1,-3],6],\"expected\":[5,5,2,-4,1,-3,1]},{\"inputs\":[[1,4,5,5],3],\"expected\":[4,5,5,1]},{\"inputs\":[[4,4,3,4,0,2,1,-4,-1],2],\"expected\":[-4,-1,4,4,3,4,0,2,1]},{\"inputs\":[[1,3,4,4,-1,2],5],\"expected\":[3,4,4,-1,2,1]},{\"inputs\":[[4,0,0,3],1],\"expected\":[3,4,0,0]},{\"inputs\":[[-1,-2,3,-3,0,-4,1,-1,-3],8],\"expected\":[-2,3,-3,0,-4,1,-1,-3,-1]},{\"inputs\":[[-2,4,3,-2,1,4],5],\"expected\":[4,3,-2,1,4,-2]},{\"inputs\":[[1,0,-3,-4,1,-5,2],1],\"expected\":[2,1,0,-3,-4,1,-5]},{\"inputs\":[[3,-4,5,-5,5],4],\"expected\":[-4,5,-5,5,3]},{\"inputs\":[[-1,-4,-4,-5,3],5],\"expected\":[-1,-4,-4,-5,3]},{\"inputs\":[[-3,1,1,0],3],\"expected\":[1,1,0,-3]},{\"inputs\":[[4,0],1],\"expected\":[0,4]},{\"inputs\":[[-1,4,4,0,-2,4,0,4,3],8],\"expected\":[4,4,0,-2,4,0,4,3,-1]},{\"inputs\":[[-3,5,-5,-5,-4,5],3],\"expected\":[-5,-4,5,-3,5,-5]},{\"inputs\":[[-4,2,1,-2,4],1],\"expected\":[4,-4,2,1,-2]},{\"inputs\":[[1,1,0,3,3,4,-5],6],\"expected\":[1,0,3,3,4,-5,1]}]}";
}
