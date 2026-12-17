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
 * LeetCode 760 · 找出变位映射 / Find Anagram Mappings · Easy
 * 配套笔记  ../LT_0760_数组与哈希_找出变位映射.md
 * 手算样例 1（参数列表 → 参考结果）  [[12,28,46,32,50],[50,12,32,46,28]] → [1,4,3,2,0]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1977
 * https://leetcode.cn/problems/find-anagram-mappings/
 * 哈希表、位运算 + 排序、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0760.Find%20Anagram%20Mappings/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-anagram-mappings.md
 */
public class LT0760FindAnagramMappings {
    public int[] anagramMappings(int[] nums1, int[] nums2) {
        return new Method1.Solution().anagramMappings(nums1, nums2);
    }

    public int[] anagramMappingsV2(int[] nums1, int[] nums2) {
        return new Method2.Solution().anagramMappings(nums1, nums2);
    }

    public int[] anagramMappingsV3(int[] nums1, int[] nums2) {
        return new Method3.Solution().anagramMappings(nums1, nums2);
    }

    /**
     * 解法 1 · 哈希表
     * 先从 nums2[i] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
     * 两数组互为变位词，求 $nums1$ 各元素在 $nums2$ 中的一个下标。长度 $100$，对每个值扫描也可以，哈希一次即可 $O(n)$。 先记下 $nums2$ 中每个值的下标（后者覆盖前者即可），再按 $nums1$ 取值。题目允许任意合法映射。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0760.Find%20Anagram%20Mappings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] anagramMappings(int[] nums1, int[] nums2) {
                int n = nums1.length;
                Map<Integer, Integer> d = new HashMap<>(n);
                for (int i = 0; i < n; ++i) {
                    // 样例 1 中，观察本行执行后 d 的变化（节选）  {50:0} → {50:0,12:1} → {32:2,50:0,12:1} → {32:2,50:0,12:1,46:3}。
                    d.put(nums2[i], i);
                }
                int[] ans = new int[n];
                for (int i = 0; i < n; ++i) {
                    ans[i] = d.get(nums1[i]);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 位运算 + 排序
     * We can avoid using extra hash map space by encoding each element's original index directly into the element itself using bit manipulation. By left-shifting each value and adding its index, we preserve both pieces of information in a single integer. After sorting both arrays, elements with the same original value will align at the same positions, letting us extract and pair up their indices.
     * 时间: O(N log N) 空间: O(log N)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-anagram-mappings.md
     */
    public static class Method2 {
        public static class Solution {
            final int bitsToShift = 7;
            final int numToGetLastBits = (1 << bitsToShift) - 1;

            public int[] anagramMappings(int[] nums1, int[] nums2) {
                // Store the index within the integer itself.
                for (int i = 0; i < nums1.length; i++) {
                    nums1[i] = (nums1[i] << bitsToShift) + i;
                    nums2[i] = (nums2[i] << bitsToShift) + i;
                }

                // Sort both lists so that the original integers end up at the same index.
                // 直接重排 nums1 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums1);
                Arrays.sort(nums2);

                // List to store the anagram mappings.
                int[] mappings = new int[nums1.length];
                for (int i = 0; i < nums1.length; i++) {
                    // Store the index in the second list corresponding to the integer index in the first list.
                    mappings[nums1[i] & numToGetLastBits] = (nums2[i] & numToGetLastBits);
                }

                return mappings;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * The problem asks us to find, for each element in `nums1`, an index in `nums2` where that same value appears. The simplest approach is to check every position in `nums2` for each element in `nums1`. When we find a match, we record that index and move on. This guarantees correctness since we examine all possibilities.
     * 时间: O(N^2) 空间: O(1) constant space
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-anagram-mappings.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] anagramMappings(int[] nums1, int[] nums2) {
                // List to store the anagram mappings.
                int[] mappings = new int[nums1.length];

                for (int i = 0; i < nums1.length; i++) {
                    for (int j = 0; j < nums2.length; j++) {
                        // Store the corresponding index of number in the second list.
                        if (nums1[i] == nums2[j]) {
                            mappings[i] = j;
                            break;
                        }
                    }
                }
                return mappings;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(760, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":760,\"name\":\"anagramMappings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[12,28,46,32,50],[50,12,32,46,28]],\"expected\":[1,4,3,2,0]},{\"inputs\":[[84,46],[84,46]],\"expected\":[0,1]}]}";
}
