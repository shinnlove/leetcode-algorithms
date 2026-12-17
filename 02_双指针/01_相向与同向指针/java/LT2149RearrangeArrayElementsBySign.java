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
 * LeetCode 2149 · 按符号重排数组 / Rearrange Array Elements by Sign · Medium
 * 配套笔记  ../LT_2149_双指针_按符号重排数组.md
 * 正负交替且各自保持相对顺序。
 * 手算样例 1（参数列表 → 参考结果）  [[3,1,-2,-5,2,-4]] → [3,-2,1,-5,2,-4]
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #393
 * https://leetcode.cn/problems/rearrange-array-elements-by-sign/
 * 双指针、Group Numbers Into Two Arrays、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2149.Rearrange%20Array%20Elements%20by%20Sign/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rearrange-array-elements-by-sign.md
 */
public class LT2149RearrangeArrayElementsBySign {
    public int[] rearrangeArray(int[] nums) {
        return new Method1.Solution().rearrangeArray(nums);
    }

    public int[] rearrangeArrayV2(int[] nums) {
        return new Method2.Solution().rearrangeArray(nums);
    }

    public int[] rearrangeArrayV3(int[] nums) {
        return new Method3.Solution().rearrangeArray(nums);
    }

    /**
     * 解法 1 · 双指针
     * 正负各半，要求交替且各自保持相对顺序。若先拆成两个队列再交错合并，需要额外数组；题目也允许直接按目标下标写入。 偶数下标放正数、奇数下标放负数，分别用指针 $i$、 $j$ 按原顺序填入。 一次遍历即可得到新数组。 我们先创建一个长度为 $n$ 的数组 $ans$，然后使用两个指针 $i$ 和 $j$ 分别指向 $ans$ 的偶数下标和奇数下标，初始时 $i = 0$, $j = 1$。 遍历数组 $nums$，如果当前元素 $x$ 为正整数，则将 $x$ 放入 $ans[i]$，并将 $i$ 增加 $2$；否则将 $x$ 放入 $ans[j]$，并将 $j$ 增加 $2$。 最后返回 $ans$ 即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2149.Rearrange%20Array%20Elements%20by%20Sign/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] rearrangeArray(int[] nums) {
                // 正负各半，要求交替且各自保持相对顺序。若先拆成两个队列再交错合并，需要额外数组；题目也允许直接按目标下标写入。 偶数下标放正数、奇数下标放负数，分别用指针 i、 j 按原顺序填入。 一次遍历即可得到新数组。
                int[] ans = new int[nums.length];
                int i = 0, j = 1;
                for (int x : nums) {
                    // 边界自测  令 x 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (x > 0) {
                        ans[i] = x;
                        i += 2;
                    } else {
                        ans[j] = x;
                        j += 2;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · Group Numbers Into Two Arrays
     * Since we need to alternate positive and negative numbers while preserving their relative order, we can first separate them into two lists. Then we interleave them back into the original array: positive numbers go to even indices, negative numbers go to odd indices.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rearrange-array-elements-by-sign.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] rearrangeArray(int[] nums) {
                List<Integer> pos = new ArrayList<>();
                List<Integer> neg = new ArrayList<>();
                for (int num : nums) {
                    // 1. 边界自测  令 num 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (num > 0) {
                        pos.add(num);
                    } else {
                        // 2. 样例 1 中，观察本行执行后 neg 的变化（节选）  [-2] → [-2,-5] → [-2,-5,-4]。
                        neg.add(num);
                    }
                }

                int i = 0;
                while (2 * i < nums.length) {
                    nums[2 * i] = pos.get(i);
                    nums[2 * i + 1] = neg.get(i);
                    i++;
                }
                return nums;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * We process the array position by position. At each index, we check if the current element has the correct sign (positive at even indices, negative at odd indices). If not, we search forward for an element with the correct sign and shift all elements in between to make room for it.
     * 时间: O(n ^ 2) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/rearrange-array-elements-by-sign.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] rearrangeArray(int[] nums) {
                int n = nums.length;
                for (int i = 0; i < n; i++) {
                    if ((i % 2 == 0 && nums[i] > 0) || (i % 2 == 1 && nums[i] < 0)) {
                        continue;
                    }

                    int j = i + 1;
                    while (j < n && ((nums[j] > 0) == (nums[i] > 0))) {
                        j++;
                    }

                    int temp = nums[j];
                    // 边界自测  令 j 恰好等于 i，不会进入循环体。若改变比较符号，最小反例是什么？
                    while (j > i) {
                        nums[j] = nums[j - 1];
                        j--;
                    }
                    nums[i] = temp;
                }
                return nums;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2149, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2149,\"name\":\"rearrangeArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,1,-2,-5,2,-4]],\"expected\":[3,-2,1,-5,2,-4]},{\"inputs\":[[-1,1]],\"expected\":[1,-1]}]}";
}
