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
 * LeetCode 80 · 删除有序数组中的重复项 II / Remove Duplicates from Sorted Array II · Medium
 * 配套笔记  ../LT_0080_双指针_删除有序数组中的重复项_II.md
 * 把保留上限改为两次，用写指针前两位判断。
 * 手算样例 1（参数列表 → 参考结果）  [[1,1,1,2,2,3]] → 5
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #117
 * https://leetcode.cn/problems/remove-duplicates-from-sorted-array-ii/
 * 一次遍历、哈希表、双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0080.Remove%20Duplicates%20from%20Sorted%20Array%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-duplicates-from-sorted-array-ii.md
 */
public class LT0080RemoveDuplicatesFromSortedArrayII {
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
     * 另开数组、每个值最多抄写两次可以完成，但题目要求原地修改且额外空间为 $O(1)$。 $n ≤ 3 × 10^4$，应当一趟完成。 由于数组有序，相同值必然相邻。问题 26 保留一次，本题保留至多两次。用 $k$ 表示已保留前缀的长度：当前值 $x$ 可以写入，当且仅当已保留不足两个，或它与倒数第二个保留值不同——否则即为第三次出现。写入 $nums[k]$ 后令 $k$ 加一，扫完返回 $k$。 我们用一个变量 $k$ 记录当前已经处理好的数组的长度，初始时 $k=0$，表示空数组。 然后我们从左到右遍历数组，对于遍历到的每个元素 $x$，如果 $k \lt 2$ 或者 $x \neq nums[k-2]$，我们就将 $x$ 放到 $nums[k]$ 的位置，然后 $k$ 自增 $1$。否则， $x$ 与 $nums[k-2]$ 相同，我们直接跳过这个元素。继续遍历，直到遍历完整个数组。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0080.Remove%20Duplicates%20from%20Sorted%20Array%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int removeDuplicates(int[] nums) {
                // 另开数组、每个值最多抄写两次可以完成，但题目要求原地修改且额外空间为 O(1)。 n \le 3 \times 10^4，应当一趟完成。 由于数组有序，相同值必然相邻。问题 26 保留一次，本题保留至多两次。用 k 表示已保留前缀的长度：当前值 x 可以写入，当且仅当已保留不足两个，或它与倒数第二个保留值不同——否则即为第三次出现。写入 nums[k] 后令 k 加一，扫完返回 k。
                int k = 0;
                for (int x : nums) {
                    if (k < 2 || x != nums[k - 2]) {
                        nums[k++] = x;
                    }
                }
                return k;
            }
        }
    }

    /**
     * 解法 2 · 哈希表
     * We count occurrences of each element using a hash map while preserving order. Then we reconstruct the array, writing each element at most twice. This uses extra space but separates the counting logic from the placement logic.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-duplicates-from-sorted-array-ii.md
     */
    public static class Method2 {
        public static class Solution {
            public int removeDuplicates(int[] nums) {
                Map<Integer, Integer> count = new HashMap<>();
                List<Integer> arr = new ArrayList<>();
                for (int num : nums) {
                    // 1. 查 count 时，键 num 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    count.put(num, count.getOrDefault(num, 0) + 1);
                    if (count.get(num) == 1) {
                        // 2. 样例 1 中，观察本行执行后 arr 的变化（节选）  [1] → [1,2] → [1,2,3]。
                        arr.add(num);
                    }
                }

                int i = 0;
                for (int num : arr) {
                    nums[i++] = num;
                    count.put(num, count.get(num) - 1);
                    if (count.get(num) >= 1) {
                        nums[i++] = num;
                        count.put(num, count.get(num) - 1);
                    }
                }
                return i;
            }
        }
    }

    /**
     * 解法 3 · 双指针
     * We process groups of consecutive duplicates together. For each group, we write at most two copies to the result portion of the array. The left pointer tracks where to write, and the right pointer scans through the array finding groups.
     * 时间: O(n) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-duplicates-from-sorted-array-ii.md
     */
    public static class Method3 {
        public static class Solution {
            public int removeDuplicates(int[] nums) {
                int l = 0, r = 0;

                // 1. 边界自测  令 r 恰好等于 nums.length，不会进入循环体。若改变比较符号，最小反例是什么？
                while (r < nums.length) {
                    int count = 1;
                    while (r + 1 < nums.length && nums[r] == nums[r + 1]) {
                        // 2. 样例 1 中，观察本行执行后 r 的变化（节选）  1 → 2 → 4。
                        r++;
                        count++;
                    }

                    for (int i = 0; i < Math.min(2, count); i++) {
                        nums[l] = nums[r];
                        l++;
                    }
                    r++;
                }

                return l;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(80, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":80,\"name\":\"removeDuplicates\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,1,2,2,3]],\"expected\":5},{\"inputs\":[[0,0,1,1,1,1,2,3,3]],\"expected\":7},{\"inputs\":[[-5,-5,5]],\"expected\":3},{\"inputs\":[[-5,-1,3]],\"expected\":3},{\"inputs\":[[-3,2,5]],\"expected\":3},{\"inputs\":[[-5,-1,0,0]],\"expected\":4},{\"inputs\":[[-3,-1,3,3,4]],\"expected\":5},{\"inputs\":[[-5,-3,1,1,4,5]],\"expected\":6},{\"inputs\":[[-3,-3,-1,0,4]],\"expected\":5},{\"inputs\":[[-1]],\"expected\":1},{\"inputs\":[[-5,1,3,4,5,5]],\"expected\":6},{\"inputs\":[[-5,-4,-4,-3,0,0,4,5,5]],\"expected\":9},{\"inputs\":[[-4,-3,-2,-1,0,1,2,5,5]],\"expected\":9},{\"inputs\":[[-4,-4,-4,0,1,2,3]],\"expected\":6},{\"inputs\":[[-5,-4,-2,0,2,3,3]],\"expected\":7},{\"inputs\":[[-5,-2,2,2,3,3,5]],\"expected\":7},{\"inputs\":[[-3,5]],\"expected\":2},{\"inputs\":[[-2,-1,-1,1,5,5]],\"expected\":6},{\"inputs\":[[-4,-3,1,1,2,5,5]],\"expected\":7},{\"inputs\":[[1,4,5,5]],\"expected\":4},{\"inputs\":[[-4,-1,0,1,2,3,4,4,4]],\"expected\":8},{\"inputs\":[[-1,1,2,3,4,4]],\"expected\":6},{\"inputs\":[[0,0,3,4]],\"expected\":4},{\"inputs\":[[-4,-3,-3,-2,-1,-1,0,1,3]],\"expected\":9},{\"inputs\":[[-2,-2,1,3,4,4]],\"expected\":6},{\"inputs\":[[-5,-4,-3,0,1,1,2]],\"expected\":7},{\"inputs\":[[-5,-4,3,5,5]],\"expected\":5},{\"inputs\":[[-5,-4,-4,-1,3]],\"expected\":5},{\"inputs\":[[-3,0,1,1]],\"expected\":4},{\"inputs\":[[0,4]],\"expected\":2},{\"inputs\":[[-2,-1,0,0,3,4,4,4,4]],\"expected\":7},{\"inputs\":[[-5,-5,-4,-3,5,5]],\"expected\":6},{\"inputs\":[[-4,-2,1,2,4]],\"expected\":5},{\"inputs\":[[-5,0,1,1,3,3,4]],\"expected\":7}]}";
}
