package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.monotonic;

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
 * LeetCode 456 · 132 模式 / 132 Pattern · Medium
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #407
 * https://leetcode.cn/problems/132-pattern/
 * 单调栈、离散化 + 树状数组、双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0456.132%20Pattern/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/132-pattern.md
 */
public class LT0456132Pattern {
    public boolean find132pattern(int[] nums) {
        return new Method1.Solution().find132pattern(nums);
    }

    public boolean find132patternV2(int[] nums) {
        return new Method2.Solution().find132pattern(nums);
    }

    public boolean find132patternV3(int[] nums) {
        return new Method3.Solution().find132pattern(nums);
    }

    /**
     * 解法 1 · 单调栈
     * 要找 $i<j<k$ 且 $nums[i]<nums[k]<nums[j]$。枚举三下标是 $O(n^3)$；枚举 $j$ 再左右扫描仍是 $O(n^2)$。 从右向左维护单调递减栈，并用 $vk$ 记录栈中弹出的、小于当前值的最大数，即目前最好的 $nums[k]$。当前值若小于 $vk$，它就可以当 $nums[i]$。 栈里是候选的 $nums[j]$（更大的峰）。先更新 $vk$ 再入栈，保证 $k$ 在 $j$ 右侧。 我们可以枚举从右往左枚举整数 $nums[i]$，并维护一个单调栈，栈中的元素从栈底到栈顶单调递减。维护一个变量 $vk$，表示 $nums[i]$ 右侧且小于 $nums[i]$ 的最大值。初始时， $vk$ 的值为 $-\infty$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0456.132%20Pattern/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean find132pattern(int[] nums) {
                // 要找 i<j<k 且 nums[i]<nums[k]<nums[j]。枚举三下标是 O(n^3)；枚举 j 再左右扫描仍是 O(n^2)。 从右向左维护单调递减栈，并用 vk 记录栈中弹出的、小于当前值的最大数，即目前最好的 nums[k]。当前值若小于 vk，它就可以当 nums[i]。 栈里是候选的 nums[j]（更大的峰）。先更新 vk 再入栈，保证 k 在 j 右侧。
                int vk = -(1 << 30);
                Deque<Integer> stk = new ArrayDeque<>();
                for (int i = nums.length - 1; i >= 0; --i) {
                    if (nums[i] < vk) {
                        return true;
                    }
                    while (!stk.isEmpty() && stk.peek() < nums[i]) {
                        vk = stk.pop();
                    }
                    stk.push(nums[i]);
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 离散化 + 树状数组
     * 方法一线性，但依赖从右扫描的栈结构。也可以预处理左侧最小值，从右用树状数组查询「大于 $left[i]$ 且小于 $nums[i]$」是否出现过。 离散化后树状数组维护右侧已扫过的值。渐近多一个对数，实现成区间计数，不依赖单调栈。 我们可以用树状数组维护比某个数小的元素的个数，用一个数组 $left$ 记录 $nums[i]$ 左侧的最小值。 我们从右往左遍历数组，对于遍历到的每个元素 $nums[i]$，我们将 $nums[i]$ 离散化为一个整数 $x$，将 $left[i]$ 离散化为一个整数 $y$，如果此时 $x \gt y$，并且树状数组中存在比 $y$ 大但比 $x$ 小的元素，则说明存在满足 $nums[i] \lt nums[k] \lt nums[j]$ 的三元组，返回 `true`。否则，我们将 $nums[i]$ 的离散化结果 $x$ 更新到树状数组中。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0456.132%20Pattern/README.md
     */
    public static class Method2 {
        public static class BinaryIndexedTree {
            private int n;
            private int[] c;

            public BinaryIndexedTree(int n) {
                this.n = n;
                c = new int[n + 1];
            }

            public void update(int x, int v) {
                // 方法一线性，但依赖从右扫描的栈结构。也可以预处理左侧最小值，从右用树状数组查询「大于 left[i] 且小于 nums[i]」是否出现过。 离散化后树状数组维护右侧已扫过的值。渐近多一个对数，实现成区间计数，不依赖单调栈。
                while (x <= n) {
                    c[x] += v;
                    x += x & -x;
                }
            }

            public int query(int x) {
                int s = 0;
                while (x > 0) {
                    s += c[x];
                    x -= x & -x;
                }
                return s;
            }
        }

        public static class Solution {
            public boolean find132pattern(int[] nums) {
                int[] s = nums.clone();
                // 此处排序会修改被排序数组；若它直接引用入参，需留意调用方是否要求保留原顺序。
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(s);
                int n = nums.length;
                int m = 0;
                int[] left = new int[n + 1];
                left[0] = 1 << 30;
                for (int i = 0; i < n; ++i) {
                    left[i + 1] = Math.min(left[i], nums[i]);
                    if (i == 0 || s[i] != s[i - 1]) {
                        s[m++] = s[i];
                    }
                }
                BinaryIndexedTree tree = new BinaryIndexedTree(m);
                for (int i = n - 1; i >= 0; --i) {
                    int x = search(s, m, nums[i]);
                    int y = search(s, m, left[i]);
                    if (x > y && tree.query(x - 1) > tree.query(y)) {
                        return true;
                    }
                    tree.update(x, 1);
                }
                return false;
            }

            private int search(int[] nums, int r, int x) {
                int l = 0;
                while (l < r) {
                    int mid = (l + r) >> 1;
                    if (nums[mid] >= x) {
                        r = mid;
                    } else {
                        l = mid + 1;
                    }
                }
                return l + 1;
            }
        }
    }

    /**
     * 解法 3 · 双指针
     * We can achieve O(1) extra space by reusing the input array itself as a stack. The idea is the same as the optimal stack approach, but instead of using a separate stack, we use a pointer `stkTop` to track where our "stack" ends within the array. Elements from `stkTop` to `n-1` form our virtual stack. This works because as we iterate from right to left, we no longer need the original values at those positions.
     * 时间: O(n) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/132-pattern.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean find132pattern(int[] nums) {
                int n = nums.length;
                int stkTop = n;
                int k = Integer.MIN_VALUE;

                for (int i = n - 1; i >= 0; i--) {
                    if (nums[i] < k) {
                        return true;
                    }

                    while (stkTop < n && nums[i] > nums[stkTop]) {
                        k = nums[stkTop++];
                    }

                    nums[--stkTop] = nums[i];
                }

                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(456, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":456,\"name\":\"find132pattern\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4]],\"expected\":false},{\"inputs\":[[3,1,4,2]],\"expected\":true},{\"inputs\":[[-1,3,2,0]],\"expected\":true}]}";
}
