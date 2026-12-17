package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 169 · 多数元素 / Majority Element · Easy
 * 配套笔记  ../LT_0169_数组与哈希_多数元素.md
 * 超过一半时可两两抵消。
 * 手算样例 1（参数列表 → 参考结果）  [[3,2,3]] → 3
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #78
 * https://leetcode.cn/problems/majority-element/
 * 摩尔投票法、哈希表、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0169.Majority%20Element/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/majority-element.md
 */
public class LT0169MajorityElement {
    public int majorityElement(int[] nums) {
        return new Method1.Solution().majorityElement(nums);
    }

    public int majorityElementV2(int[] nums) {
        return new Method2.Solution().majorityElement(nums);
    }

    public int majorityElementV3(int[] nums) {
        return new Method3.Solution().majorityElement(nums);
    }

    /**
     * 解法 1 · 摩尔投票法
     * 多数元素出现次数超过 $⌊ n/2⌋$，题目保证存在。哈希计数或排序都能做，进阶要 $O(n)$ 时间、 $O(1)$ 空间。 $n≤ 5× 10^4$。 摩尔投票把不同元素两两抵消：计数器归零就换候选人。多数元素无法被完全抵消，一趟结束后的候选人即答案，无需第二趟确认。 摩尔投票法的基本步骤如下： 初始化元素 $m$，并初始化计数器 $cnt=0$。接下来，对于输入列表中每一个元素 $x$： 1. 如果 $cnt=0$，那么 $m=x$ 并且 $cnt=1$； 1. 否则，如果 $m=x$，那么 $cnt = cnt + 1$，否则 $cnt = cnt - 1$。 一般而言，摩尔投票法需要对输入的列表进行两次遍历。在第一次遍历中，我们生成候选值 $m$，如果存在多数，那么该候选值就是多数值。在第二次遍历中，只需要简单地计算候选值的频率，以确认是否是多数值。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0169.Majority%20Element/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int majorityElement(int[] nums) {
                int cnt = 0, m = 0;
                for (int x : nums) {
                    if (cnt == 0) {
                        m = x;
                        cnt = 1;
                    } else {
                        cnt += m == x ? 1 : -1;
                    }
                }
                return m;
            }
        }
    }

    /**
     * 解法 2 · 哈希表
     * We can avoid repeated counting by using a hash map to store the frequency of each element as we iterate through the array. We track the element with the maximum count seen so far. Once any element's count exceeds `n/2`, it must be the majority element.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/majority-element.md
     */
    public static class Method2 {
        public static class Solution {
            public int majorityElement(int[] nums) {
                HashMap<Integer, Integer> count = new HashMap<>();
                int res = 0, maxCount = 0;

                for (int num : nums) {
                    // 1. 查 count 时，键 num 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    count.put(num, count.getOrDefault(num, 0) + 1);
                    if (count.get(num) > maxCount) {
                        res = num;
                        // 2. 样例 1 中，观察本行执行后 maxCount 的变化（节选）  1 → 2。
                        maxCount = count.get(num);
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 排序
     * If we sort the array, the majority element must occupy the middle position. Since it appears more than `n/2` times, no matter where the majority element's block starts, it will always include the index `n/2`. This gives us a simple one-liner solution after sorting.
     * 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/majority-element.md
     */
    public static class Method3 {
        public static class Solution {
            public int majorityElement(int[] nums) {
                // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                return nums[nums.length / 2];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(169, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":169,\"name\":\"majorityElement\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,2,3]],\"expected\":3},{\"inputs\":[[2,2,1,1,1,2,2]],\"expected\":2},{\"inputs\":[[7,7,7,7,5,-5,-5]],\"expected\":7},{\"inputs\":[[7,7,7,7,-5,-1,3]],\"expected\":7},{\"inputs\":[[7,7,7,7,5,-3,2]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,0,0,-1,-5]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,3,-3,3,4,-1]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,7,5,-5,1,4,-3,1]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,4,-1,-3,-3,0]],\"expected\":7},{\"inputs\":[[7,7,-1]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,7,5,-5,5,1,3,4]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,7,7,7,7,-4,0,5,-5,5,-3,-4,4,0]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,7,7,7,7,5,-2,-1,2,-4,1,0,-3,5]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,7,7,2,-4,1,0,-4,-4,3]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,7,7,3,-5,-2,3,-4,0,2]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,7,7,3,3,5,2,2,-5,-2]],\"expected\":7},{\"inputs\":[[7,7,7,-3,5]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,7,5,1,-2,5,-1,-1]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,7,7,1,5,5,2,-4,1,-3]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,1,4,5,5]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,7,7,7,7,4,4,3,4,0,2,1,-4,-1]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,7,1,3,4,4,-1,2]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,4,0,0,3]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,7,7,7,7,-1,-2,3,-3,0,-4,1,-1,-3]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,7,-2,4,3,-2,1,4]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,7,7,1,0,-3,-4,1,-5,2]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,3,-4,5,-5,5]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,-1,-4,-4,-5,3]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,-3,1,1,0]],\"expected\":7},{\"inputs\":[[7,7,7,4,0]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,7,7,7,7,-1,4,4,0,-2,4,0,4,3]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,7,-3,5,-5,-5,-4,5]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,-4,2,1,-2,4]],\"expected\":7},{\"inputs\":[[7,7,7,7,7,7,7,7,1,1,0,3,3,4,-5]],\"expected\":7}]}";
}
