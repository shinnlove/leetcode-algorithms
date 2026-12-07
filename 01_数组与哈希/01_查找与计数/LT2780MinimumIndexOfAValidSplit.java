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
 * LeetCode 2780 · 合法分割的最小下标 / Minimum Index of a Valid Split · Medium
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1863
 * https://leetcode.cn/problems/minimum-index-of-a-valid-split/
 * 哈希表、Boyer-Moore Voting Algorithm、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2780.Minimum%20Index%20of%20a%20Valid%20Split/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-index-of-a-valid-split.md
 */
public class LT2780MinimumIndexOfAValidSplit {
    public int minimumIndex(List<Integer> nums) {
        return new Method1.Solution().minimumIndex(nums);
    }

    public int minimumIndexV2(List<Integer> nums) {
        return new Method2.Solution().minimumIndex(nums);
    }

    public int minimumIndexV3(List<Integer> nums) {
        return new Method3.Solution().minimumIndex(nums);
    }

    /**
     * 解法 1 · 哈希表
     * 合法分割要求左右两段的支配元素相同。支配元素是出现次数严格过半者，整个数组的支配元素若存在则唯一，分割后也必须是它。 先用计数找出全局众数 $x$ 及其频次，再扫前缀累计 $x$ 的次数，当左右两段都严格过半时返回当前下标。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2780.Minimum%20Index%20of%20a%20Valid%20Split/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumIndex(List<Integer> nums) {
                int x = 0, cnt = 0;
                Map<Integer, Integer> freq = new HashMap<>();
                for (int v : nums) {
                    int t = freq.merge(v, 1, Integer::sum);
                    if (cnt < t) {
                        cnt = t;
                        x = v;
                    }
                }
                int cur = 0;
                for (int i = 1; i <= nums.size(); ++i) {
                    if (nums.get(i - 1) == x) {
                        ++cur;
                        if (cur * 2 > i && (cnt - cur) * 2 > nums.size() - i) {
                            return i - 1;
                        }
                    }
                }
                return -1;
            }
        }
    }

    /**
     * 解法 2 · Boyer-Moore Voting Algorithm
     * Since the problem guarantees a dominant element exists in the full array, we can first identify it using Boyer-Moore voting. This algorithm finds the majority element in O(n) time and O(1) space by maintaining a candidate and a counter. Once we know the dominant element, we just need to track its count on each side as we scan through, checking if it remains dominant in both portions at each potential split.
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-index-of-a-valid-split.md
     */
    public static class Method2 {
        public static class Solution {
            public int minimumIndex(List<Integer> nums) {
                int majority = 0, count = 0;
                for (int num : nums) {
                    if (count == 0) majority = num;
                    count += (majority == num) ? 1 : -1;
                }

                int leftCnt = 0, rightCnt = 0;
                for (int num : nums) {
                    if (num == majority) rightCnt++;
                }

                int n = nums.size();
                for (int i = 0; i < n; i++) {
                    if (nums.get(i) == majority) {
                        leftCnt++;
                        rightCnt--;
                    }

                    int leftLen = i + 1;
                    int rightLen = n - i - 1;

                    if (2 * leftCnt > leftLen && 2 * rightCnt > rightLen) {
                        return i;
                    }
                }

                return -1;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * A valid split requires that the same element is dominant in both the left and right subarrays. The dominant element must appear more than half the time in each part. The straightforward approach is to try every possible split point and, for each one, count element frequencies in both halves. We then check if any element satisfies the dominance condition on both sides.
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-index-of-a-valid-split.md
     */
    public static class Method3 {
        public static class Solution {
            public int minimumIndex(List<Integer> nums) {
                int n = nums.size();

                for (int i = 0; i < n - 1; i++) {
                    Map<Integer, Integer> leftCnt = new HashMap<>();
                    for (int l = 0; l <= i; l++) {
                        int val = nums.get(l);
                        leftCnt.put(val, leftCnt.getOrDefault(val, 0) + 1);
                    }

                    Map<Integer, Integer> rightCnt = new HashMap<>();
                    for (int r = i + 1; r < n; r++) {
                        int val = nums.get(r);
                        rightCnt.put(val, rightCnt.getOrDefault(val, 0) + 1);
                    }

                    for (int num : leftCnt.keySet()) {
                        if (leftCnt.get(num) > (i + 1) / 2 && rightCnt.getOrDefault(num, 0) > (n - i - 1) / 2) {
                            return i;
                        }
                    }
                }

                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2780, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2780,\"name\":\"minimumIndex\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,2,2]],\"expected\":2},{\"inputs\":[[2,1,3,1,1,1,7,1,2,1]],\"expected\":4},{\"inputs\":[[3,3,3,3,7,2,2]],\"expected\":-1}]}";
}
