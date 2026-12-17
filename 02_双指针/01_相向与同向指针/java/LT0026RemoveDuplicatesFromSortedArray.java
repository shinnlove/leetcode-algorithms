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
 * LeetCode 26 · 删除有序数组中的重复项 / Remove Duplicates from Sorted Array · Easy
 * 配套笔记  ../LT_0026_双指针_删除有序数组中的重复项.md
 * 有序数组每种值最多保留一次。
 * 手算样例 1（参数列表 → 参考结果）  [[1,1,2]] → 2
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #119
 * https://leetcode.cn/problems/remove-duplicates-from-sorted-array/
 * 一次遍历、Sorted Set、双指针 - I
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0026.Remove%20Duplicates%20from%20Sorted%20Array/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-duplicates-from-sorted-array.md
 */
public class LT0026RemoveDuplicatesFromSortedArray {
    public int removeDuplicates(int[] nums) {
        return new Method1.Solution().removeDuplicates(nums);
    }

    public int removeDuplicatesV2(int[] nums) {
        return new Method2.Solution().removeDuplicates(nums);
    }

    public int removeDuplicatesV3(int[] nums) {
        return new Method3.Solution().removeDuplicates(nums);
    }

    /**
     * 解法 1 · 一次遍历
     * 数组已经按非递减排列，重复元素必然相邻。若另开哈希表记录已经出现过的值再写回数组，时间 $O(n)$。在 $n ≤ 3× 10^4$ 的数据范围下可以接受，但题目要求原地修改，额外的线性空间并不必要。 因此判断当前值是否该保留，只需看它是否等于已经写下的最后一个数，而不必全局查表。为此用 $k$ 同时充当写指针与去重后的长度：仅当尚未写下任何元素，或当前值与 $nums[k-1]$ 不同时，才覆盖到位置 $k$。一遍扫描，额外空间 $O(1)$。 我们用一个变量 $k$ 记录当前已经处理好的数组的长度，初始时 $k=0$，表示空数组。 然后我们从左到右遍历数组，对于遍历到的每个元素 $x$，如果 $k=0$ 或者 $x \neq nums[k-1]$，我们就将 $x$ 放到 $nums[k]$ 的位置，然后 $k$ 自增 $1$。否则， $x$ 与 $nums[k-1]$ 相同，我们直接跳过这个元素。继续遍历，直到遍历完整个数组。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0026.Remove%20Duplicates%20from%20Sorted%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int removeDuplicates(int[] nums) {
                int k = 0;
                for (int x : nums) {
                    if (k == 0 || x != nums[k - 1]) {
                        nums[k++] = x;
                    }
                }
                return k;
            }
        }
    }

    /**
     * 解法 2 · Sorted Set
     * A set automatically removes duplicates, and a sorted set maintains order. We insert all elements into a sorted set, then copy the unique elements back to the original array. This approach is simple but uses extra space and doesn't take advantage of the array already being sorted.
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-duplicates-from-sorted-array.md
     */
    public static class Method2 {
        public static class Solution {
            public int removeDuplicates(int[] nums) {
                TreeSet<Integer> unique = new TreeSet<>();
                for (int num : nums) {
                    // 样例 1 中，观察本行执行后 unique 的变化（节选）  [1] → [1] → [1,2]。
                    unique.add(num);
                }
                int i = 0;
                for (int num : unique) {
                    nums[i++] = num;
                }
                return unique.size();
            }
        }
    }

    /**
     * 解法 3 · 双指针 - I
     * Since the array is sorted, duplicates are adjacent. We use two pointers: one (`l`) marks where to place the next unique element, and another (`r`) scans through the array. When `r` finds a new value (different from what's at `l`), we copy it to position `l` and advance both pointers. This modifies the array in-place.
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-duplicates-from-sorted-array.md
     */
    public static class Method3 {
        public static class Solution {
            public int removeDuplicates(int[] nums) {
                int n = nums.length, l = 0, r = 0;
                // 1. 边界自测  令 r 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
                while (r < n) {
                    nums[l] = nums[r];
                    while (r < n && nums[r] == nums[l]) {
                        // 2. 样例 1 中，观察本行执行后 r 的变化（节选）  1 → 2 → 3。
                        r++;
                    }
                    l++;
                }
                return l;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(26, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":26,\"name\":\"removeDuplicates\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,2]],\"expected\":2},{\"inputs\":[[0,0,1,1,1,2,2,3,3,4]],\"expected\":5},{\"inputs\":[[-5,-5,5]],\"expected\":2},{\"inputs\":[[-5,-1,3]],\"expected\":3},{\"inputs\":[[-3,2,5]],\"expected\":3},{\"inputs\":[[-5,-1,0,0]],\"expected\":3},{\"inputs\":[[-3,-1,3,3,4]],\"expected\":4},{\"inputs\":[[-5,-3,1,1,4,5]],\"expected\":5},{\"inputs\":[[-3,-3,-1,0,4]],\"expected\":4},{\"inputs\":[[-1]],\"expected\":1},{\"inputs\":[[-5,1,3,4,5,5]],\"expected\":5},{\"inputs\":[[-5,-4,-4,-3,0,0,4,5,5]],\"expected\":6},{\"inputs\":[[-4,-3,-2,-1,0,1,2,5,5]],\"expected\":8},{\"inputs\":[[-4,-4,-4,0,1,2,3]],\"expected\":5},{\"inputs\":[[-5,-4,-2,0,2,3,3]],\"expected\":6},{\"inputs\":[[-5,-2,2,2,3,3,5]],\"expected\":5},{\"inputs\":[[-3,5]],\"expected\":2},{\"inputs\":[[-2,-1,-1,1,5,5]],\"expected\":4},{\"inputs\":[[-4,-3,1,1,2,5,5]],\"expected\":5},{\"inputs\":[[1,4,5,5]],\"expected\":3},{\"inputs\":[[-4,-1,0,1,2,3,4,4,4]],\"expected\":7},{\"inputs\":[[-1,1,2,3,4,4]],\"expected\":5},{\"inputs\":[[0,0,3,4]],\"expected\":3},{\"inputs\":[[-4,-3,-3,-2,-1,-1,0,1,3]],\"expected\":7},{\"inputs\":[[-2,-2,1,3,4,4]],\"expected\":4},{\"inputs\":[[-5,-4,-3,0,1,1,2]],\"expected\":6},{\"inputs\":[[-5,-4,3,5,5]],\"expected\":4},{\"inputs\":[[-5,-4,-4,-1,3]],\"expected\":4},{\"inputs\":[[-3,0,1,1]],\"expected\":3},{\"inputs\":[[0,4]],\"expected\":2},{\"inputs\":[[-2,-1,0,0,3,4,4,4,4]],\"expected\":5},{\"inputs\":[[-5,-5,-4,-3,5,5]],\"expected\":4},{\"inputs\":[[-4,-2,1,2,4]],\"expected\":5},{\"inputs\":[[-5,0,1,1,3,3,4]],\"expected\":5}]}";
}
