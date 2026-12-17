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
 * LeetCode 905 · 按奇偶排序数组 / Sort Array By Parity · Easy
 * 配套笔记  ../LT_0905_双指针_按奇偶排序数组.md
 * 仅按奇偶分区，不要求稳定。
 * 手算样例 1（参数列表 → 参考结果）  [[3,1,2,4]] → [2,4,3,1]
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #378
 * https://leetcode.cn/problems/sort-array-by-parity/
 * 双指针、排序、Array
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0905.Sort%20Array%20By%20Parity/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-array-by-parity.md
 */
public class LT0905SortArrayByParity {
    public int[] sortArrayByParity(int[] nums) {
        return new Method1.Solution().sortArrayByParity(nums);
    }

    public int[] sortArrayByParityV2(int[] nums) {
        return new Method2.Solution().sortArrayByParity(nums);
    }

    public int[] sortArrayByParityV3(int[] nums) {
        return new Method3.Solution().sortArrayByParity(nums);
    }

    /**
     * 解法 1 · 双指针
     * 要求偶数在前、奇数在后，相对顺序无要求。另开数组按奇偶分发即可，但可以原地完成。左右指针相向：左遇偶数、右遇奇数则各自收缩；否则交换。每个位置至多被访问常数次。 我们用两个指针 $i$ 和 $j$ 分别指向数组的首尾，当 $i < j$ 时，执行以下操作。 - 如果 $nums[i]$ 为偶数，则 $i$ 自增 $1$。 - 如果 $nums[j]$ 为奇数，则 $j$ 自减 $1$。 - 如果 $nums[i]$ 为奇数，且 $nums[j]$ 为偶数，则交换 $nums[i]$ 和 $nums[j]$。然后 $i$ 自增 $1$，而 $j$ 自减 $1$。 最后返回数组 $nums$ 即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0905.Sort%20Array%20By%20Parity/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] sortArrayByParity(int[] nums) {
                // j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int i = 0, j = nums.length - 1;
                while (i < j) {
                    if (nums[i] % 2 == 0) {
                        ++i;
                    } else if ((nums[j] & 1) == 1) {
                        --j;
                    } else {
                        int t = nums[i];
                        nums[i] = nums[j];
                        nums[j] = t;
                        ++i;
                        --j;
                    }
                }
                return nums;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * We want all even numbers before odd numbers. By treating the parity (even/odd) as a sort key, we can leverage a built-in sort. Even numbers have parity 0, odd numbers have parity 1, so sorting by parity naturally places evens first.
     * 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-array-by-parity.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] sortArrayByParity(int[] nums) {
                Integer[] A = Arrays.stream(nums).boxed().toArray(Integer[]::new);
                Arrays.sort(A, (a, b) -> (a & 1) - (b & 1));
                return Arrays.stream(A).mapToInt(Integer::intValue).toArray();
            }
        }
    }

    /**
     * 解法 3 · Array
     * Instead of sorting, we can separate elements into two groups in a single pass. Collect all even numbers in one list and all odd numbers in another, then concatenate them. This avoids the overhead of comparison-based sorting.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-array-by-parity.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] sortArrayByParity(int[] nums) {
                List<Integer> even = new ArrayList<>();
                List<Integer> odd = new ArrayList<>();

                for (int num : nums) {
                    if ((num & 1) == 1) {
                        // 样例 1 中，观察本行执行后 odd 的变化（节选）  [3] → [3,1]。
                        odd.add(num);
                    } else {
                        even.add(num);
                    }
                }

                int idx = 0;
                for (int e : even) {
                    nums[idx++] = e;
                }
                for (int o : odd) {
                    nums[idx++] = o;
                }

                return nums;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(905, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":905,\"name\":\"sortArrayByParity\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,1,2,4]],\"expected\":[2,4,3,1]},{\"inputs\":[[0]],\"expected\":[0]},{\"inputs\":[[5,-5,-5]],\"expected\":[5,-5,-5]},{\"inputs\":[[-5,-1,3]],\"expected\":[-5,-1,3]},{\"inputs\":[[5,-3,2]],\"expected\":[2,5,-3]},{\"inputs\":[[0,0,-1,-5]],\"expected\":[0,0,-1,-5]},{\"inputs\":[[3,-3,3,4,-1]],\"expected\":[4,3,-3,3,-1]},{\"inputs\":[[5,-5,1,4,-3,1]],\"expected\":[4,5,-5,1,-3,1]},{\"inputs\":[[4,-1,-3,-3,0]],\"expected\":[4,0,-1,-3,-3]},{\"inputs\":[[-1]],\"expected\":[-1]},{\"inputs\":[[5,-5,5,1,3,4]],\"expected\":[4,5,-5,5,1,3]},{\"inputs\":[[-4,0,5,-5,5,-3,-4,4,0]],\"expected\":[-4,0,-4,4,0,5,-5,5,-3]},{\"inputs\":[[5,-2,-1,2,-4,1,0,-3,5]],\"expected\":[-2,2,-4,0,5,-1,1,-3,5]},{\"inputs\":[[2,-4,1,0,-4,-4,3]],\"expected\":[2,-4,0,-4,-4,1,3]},{\"inputs\":[[3,-5,-2,3,-4,0,2]],\"expected\":[-2,-4,0,2,3,-5,3]},{\"inputs\":[[3,3,5,2,2,-5,-2]],\"expected\":[2,2,-2,3,3,5,-5]},{\"inputs\":[[-3,5]],\"expected\":[-3,5]},{\"inputs\":[[5,1,-2,5,-1,-1]],\"expected\":[-2,5,1,5,-1,-1]},{\"inputs\":[[1,5,5,2,-4,1,-3]],\"expected\":[2,-4,1,5,5,1,-3]},{\"inputs\":[[1,4,5,5]],\"expected\":[4,1,5,5]},{\"inputs\":[[4,4,3,4,0,2,1,-4,-1]],\"expected\":[4,4,4,0,2,-4,3,1,-1]},{\"inputs\":[[1,3,4,4,-1,2]],\"expected\":[4,4,2,1,3,-1]},{\"inputs\":[[4,0,0,3]],\"expected\":[4,0,0,3]},{\"inputs\":[[-1,-2,3,-3,0,-4,1,-1,-3]],\"expected\":[-2,0,-4,-1,3,-3,1,-1,-3]},{\"inputs\":[[-2,4,3,-2,1,4]],\"expected\":[-2,4,-2,4,3,1]},{\"inputs\":[[1,0,-3,-4,1,-5,2]],\"expected\":[0,-4,2,1,-3,1,-5]},{\"inputs\":[[3,-4,5,-5,5]],\"expected\":[-4,3,5,-5,5]},{\"inputs\":[[-1,-4,-4,-5,3]],\"expected\":[-4,-4,-1,-5,3]},{\"inputs\":[[-3,1,1,0]],\"expected\":[0,-3,1,1]},{\"inputs\":[[4,0]],\"expected\":[4,0]},{\"inputs\":[[-1,4,4,0,-2,4,0,4,3]],\"expected\":[4,4,0,-2,4,0,4,-1,3]},{\"inputs\":[[-3,5,-5,-5,-4,5]],\"expected\":[-4,-3,5,-5,-5,5]},{\"inputs\":[[-4,2,1,-2,4]],\"expected\":[-4,2,-2,4,1]},{\"inputs\":[[1,1,0,3,3,4,-5]],\"expected\":[0,4,1,1,3,3,-5]}]}";
}
