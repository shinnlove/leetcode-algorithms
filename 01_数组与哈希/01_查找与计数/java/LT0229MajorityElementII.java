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
 * LeetCode 229 · 多数元素 II / Majority Element II · Medium
 * 配套笔记  ../LT_0229_数组与哈希_多数元素_II.md
 * 阈值改为三分之一，只需两个候选且必须验票。
 * 手算样例 1（参数列表 → 参考结果）  [[3,2,3]] → [3]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #295
 * https://leetcode.cn/problems/majority-element-ii/
 * 题解实现、排序、Frequency Count
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0229.Majority%20Element%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/majority-element-ii.md
 */
public class LT0229MajorityElementII {
    public List<Integer> majorityElement(int[] nums) {
        return new Method1.Solution().majorityElement(nums);
    }

    public List<Integer> majorityElementV2(int[] nums) {
        return new Method2.Solution().majorityElement(nums);
    }

    public List<Integer> majorityElementV3(int[] nums) {
        return new Method3.Solution().majorityElement(nums);
    }

    /**
     * 解法 1 · 抵消候选后核验频次
     * 出现超过 $⌊ n/3⌋$ 次的值至多两个，哈希计数可行但要用额外空间。Boyer–Moore 可同时维护两个候选及其抵消计数。 扫描时与候选相同则加票，否则在两计数均为正时同时减一；最后再扫一遍确认真实次数。
     * 两轮扫描均为 O(n)，两个候选及计数使用 O(1) 空间。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0229.Majority%20Element%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> majorityElement(int[] nums) {
                int n1 = 0, n2 = 0;
                int m1 = 0, m2 = 1;
                for (int m : nums) {
                    if (m == m1) {
                        ++n1;
                    } else if (m == m2) {
                        ++n2;
                    } else if (n1 == 0) {
                        m1 = m;
                        ++n1;
                    } else if (n2 == 0) {
                        m2 = m;
                        ++n2;
                    } else {
                        --n1;
                        --n2;
                    }
                }
                List<Integer> ans = new ArrayList<>();
                n1 = 0;
                n2 = 0;
                for (int m : nums) {
                    if (m == m1) {
                        ++n1;
                    } else if (m == m2) {
                        ++n2;
                    }
                }
                if (n1 > nums.length / 3) {
                    ans.add(m1);
                }
                if (n2 > nums.length / 3) {
                    ans.add(m2);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * After sorting, identical elements are grouped together. We can scan through and count consecutive runs of each element. If a run's length exceeds `n/3`, we add that element to our result. This approach avoids the nested loops of brute force.
     * 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/majority-element-ii.md
     */
    public static class Method2 {
        public static class Solution {
            public List<Integer> majorityElement(int[] nums) {
                // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                List<Integer> res = new ArrayList<>();
                int n = nums.length;

                int i = 0;
                while (i < n) {
                    int j = i + 1;
                    while (j < n && nums[i] == nums[j]) {
                        j++;
                    }
                    if (j - i > n / 3) {
                        res.add(nums[i]);
                    }
                    i = j;
                }

                return res;
            }
        }
    }

    /**
     * 解法 3 · Frequency Count
     * We can count each element's frequency in a single pass using a hash map. Then we iterate through the map and collect all elements whose count exceeds `n/3`. This trades space for time compared to the brute force approach.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/majority-element-ii.md
     */
    public static class Method3 {
        public static class Solution {
            public List<Integer> majorityElement(int[] nums) {
                Map<Integer, Integer> count = new HashMap<>();
                for (int num : nums) {
                    // 查 count 时，键 num 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    count.put(num, count.getOrDefault(num, 0) + 1);
                }

                List<Integer> res = new ArrayList<>();
                for (int key : count.keySet()) {
                    if (count.get(key) > nums.length / 3) {
                        res.add(key);
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(229, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":229,\"name\":\"majorityElement\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,2,3]],\"expected\":[3]},{\"inputs\":[[1]],\"expected\":[1]},{\"inputs\":[[1,2]],\"expected\":[1,2]}]}";
}
