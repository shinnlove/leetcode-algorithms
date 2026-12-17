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
 * LeetCode 27 · 移除元素 / Remove Element · Easy
 * 配套笔记  ../LT_0027_双指针_移除元素.md
 * 过滤指定值，可保持或不保持顺序。
 * 手算样例 1（参数列表 → 参考结果）  [[3,2,2,3],3] → 2
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #130
 * https://leetcode.cn/problems/remove-element/
 * 一次遍历、双指针 - I、双指针 - II
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0027.Remove%20Element/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-element.md
 */
public class LT0027RemoveElement {
    public int removeElement(int[] nums, int val) {
        return new Method1.Solution().removeElement(nums, val);
    }

    public int removeElementV2(int[] nums, int val) {
        return new Method2.Solution().removeElement(nums, val);
    }

    public int removeElementV3(int[] nums, int val) {
        return new Method3.Solution().removeElement(nums, val);
    }

    /**
     * 解法 1 · 一次遍历
     * 题目要求原地移除所有等于 $val$ 的元素。若另开数组拷贝剩余元素，时间 $O(n)$， $n ≤ 100$ 可以接受，但多一次分配并不必要。 若每次删除都把后面的元素整体前移，最坏时间 $O(n^2)$。评测只要求前 $k$ 个位置覆盖全部非 $val$ 元素，相对顺序可以改变。 因此不必真正「删除」，把需要保留的值依次覆盖到数组前部即可。用 $k$ 记录已写下的个数，遇 $x \neq val$ 则写入 $nums[k]$ 并将 $k$ 加一。一遍扫描，额外空间 $O(1)$。 我们用变量 $k$ 记录当前不等于 $val$ 的元素个数。 遍历数组 $nums$，如果当前元素 $x$ 不等于 $val$，则将 $x$ 赋值给 $nums[k]$，并将 $k$ 自增 $1$。 最后返回 $k$ 即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0027.Remove%20Element/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int removeElement(int[] nums, int val) {
                int k = 0;
                for (int x : nums) {
                    if (x != val) {
                        nums[k++] = x;
                    }
                }
                return k;
            }
        }
    }

    /**
     * 解法 2 · 双指针 - I
     * Instead of using extra space, we can overwrite unwanted elements in place. We use a write pointer `k` that tracks where the next valid element should go. As we scan through the array, whenever we find an element that is not equal to `val`, we write it at position `k` and move `k` forward. At the end, everything before index `k` contains valid elements.
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-element.md
     */
    public static class Method2 {
        public static class Solution {
            public int removeElement(int[] nums, int val) {
                int k = 0;
                for (int i = 0; i < nums.length; i++) {
                    if (nums[i] != val) {
                        nums[k++] = nums[i];
                    }
                }
                return k;
            }
        }
    }

    /**
     * 解法 3 · 双指针 - II
     * When there are few elements to remove, the previous approach does unnecessary copying. Instead, we can swap unwanted elements with elements from the end of the array. When we encounter the target value, we replace it with the last element and shrink the valid range by one. This minimizes write operations when removals are rare.
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-element.md
     */
    public static class Method3 {
        public static class Solution {
            public int removeElement(int[] nums, int val) {
                int i = 0, n = nums.length;
                // 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
                while (i < n) {
                    if (nums[i] == val) {
                        nums[i] = nums[--n];
                    } else {
                        i++;
                    }
                }
                return n;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(27, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":27,\"name\":\"removeElement\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,2,2,3],3],\"expected\":2},{\"inputs\":[[0,1,2,2,3,0,4,2],2],\"expected\":5},{\"inputs\":[[5,-5,-5],5],\"expected\":2},{\"inputs\":[[-5,-1,3],-1],\"expected\":2},{\"inputs\":[[5,-3,2],2],\"expected\":2},{\"inputs\":[[0,0,-1,-5],-5],\"expected\":3},{\"inputs\":[[3,-3,3,4,-1],-1],\"expected\":4},{\"inputs\":[[5,-5,1,4,-3,1],-5],\"expected\":5},{\"inputs\":[[4,-1,-3,-3,0],-3],\"expected\":3},{\"inputs\":[[-1],-1],\"expected\":0},{\"inputs\":[[5,-5,5,1,3,4],4],\"expected\":5},{\"inputs\":[[-4,0,5,-5,5,-3,-4,4,0],5],\"expected\":7},{\"inputs\":[[5,-2,-1,2,-4,1,0,-3,5],0],\"expected\":8},{\"inputs\":[[2,-4,1,0,-4,-4,3],0],\"expected\":6},{\"inputs\":[[3,-5,-2,3,-4,0,2],2],\"expected\":6},{\"inputs\":[[3,3,5,2,2,-5,-2],3],\"expected\":5},{\"inputs\":[[-3,5],5],\"expected\":1},{\"inputs\":[[5,1,-2,5,-1,-1],-1],\"expected\":4},{\"inputs\":[[1,5,5,2,-4,1,-3],2],\"expected\":6},{\"inputs\":[[1,4,5,5],5],\"expected\":2},{\"inputs\":[[4,4,3,4,0,2,1,-4,-1],0],\"expected\":8},{\"inputs\":[[1,3,4,4,-1,2],3],\"expected\":5},{\"inputs\":[[4,0,0,3],0],\"expected\":2},{\"inputs\":[[-1,-2,3,-3,0,-4,1,-1,-3],-3],\"expected\":7},{\"inputs\":[[-2,4,3,-2,1,4],-2],\"expected\":4},{\"inputs\":[[1,0,-3,-4,1,-5,2],2],\"expected\":6},{\"inputs\":[[3,-4,5,-5,5],-5],\"expected\":4},{\"inputs\":[[-1,-4,-4,-5,3],-1],\"expected\":4},{\"inputs\":[[-3,1,1,0],1],\"expected\":2},{\"inputs\":[[4,0],4],\"expected\":1},{\"inputs\":[[-1,4,4,0,-2,4,0,4,3],-2],\"expected\":8},{\"inputs\":[[-3,5,-5,-5,-4,5],5],\"expected\":4},{\"inputs\":[[-4,2,1,-2,4],-4],\"expected\":4},{\"inputs\":[[1,1,0,3,3,4,-5],0],\"expected\":6}]}";
}
