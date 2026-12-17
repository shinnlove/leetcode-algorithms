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
 * LeetCode 2215 · 找出两数组的不同 / Find the Difference of Two Arrays · Easy
 * 配套笔记  ../LT_2215_数组与哈希_找出两数组的不同.md
 * 双向集合差。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3],[2,4,6]] → [[1,3],[4,6]]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #269
 * https://leetcode.cn/problems/find-the-difference-of-two-arrays/
 * 哈希表、排序、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2215.Find%20the%20Difference%20of%20Two%20Arrays/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-difference-of-two-arrays.md
 */
public class LT2215FindTheDifferenceOfTwoArrays {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        return new Method1.Solution().findDifference(nums1, nums2);
    }

    public List<List<Integer>> findDifferenceV2(int[] nums1, int[] nums2) {
        return new Method2.Solution().findDifference(nums1, nums2);
    }

    public List<List<Integer>> findDifferenceV3(int[] nums1, int[] nums2) {
        return new Method3.Solution().findDifference(nums1, nums2);
    }

    /**
     * 解法 1 · 哈希表
     * 要分别给出只在 $nums1$ 中出现、以及只在 $nums2$ 中出现的不同元素。若对每个值都去另一数组线性查找， $n ≤ 10^3$ 可以过，但重复元素会被反复判断。 先把两个数组转成集合，去重后做差： $s_1 \setminus s_2$ 与 $s_2 \setminus s_1$。哈希集合上的成员判断是期望常数时间，一次遍历即可。 我们定义两个哈希表 $s1$ 和 $s2$ 分别存储数组 $nums1$ 和 $nums2$ 中的元素。然后遍历 $s1$ 中的每个元素，如果该元素不在 $s2$ 中，那么将其加入到答案的第一个列表中。同理，遍历 $s2$ 中的每个元素，如果该元素不在 $s1$ 中，那么将其加入到答案的第二个列表中。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2215.Find%20the%20Difference%20of%20Two%20Arrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
                Set<Integer> s1 = convert(nums1);
                Set<Integer> s2 = convert(nums2);
                List<Integer> l1 = new ArrayList<>();
                List<Integer> l2 = new ArrayList<>();
                for (int v : s1) {
                    if (!s2.contains(v)) {
                        l1.add(v);
                    }
                }
                for (int v : s2) {
                    if (!s1.contains(v)) {
                        l2.add(v);
                    }
                }
                return Arrays.asList(l1, l2);
            }

            private Set<Integer> convert(int[] nums) {
                Set<Integer> s = new HashSet<>();
                for (int v : nums) {
                    // 样例 1 中，观察本行执行后 s 的变化（节选）  [1] → [1,2] → [1,2,3] → [2]。
                    s.add(v);
                }
                return s;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * By sorting both arrays, we can efficiently compare elements using a two-pointer technique. After sorting, elements are ordered, so we can walk through both arrays simultaneously. When we find an element in one array that doesn't have a match at the current position in the other, we know it's unique without needing to scan the entire array.
     * 时间: O(n log n + m log m) 空间: O(1) or O(n + m) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-difference-of-two-arrays.md
     */
    public static class Method2 {
        public static class Solution {
            public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
                // 1. 直接重排 nums1 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums1);
                Arrays.sort(nums2);

                List<Integer> diff1 = helper(nums1, nums2);
                List<Integer> diff2 = helper(nums2, nums1);

                List<List<Integer>> result = new ArrayList<>();
                result.add(diff1);
                result.add(diff2);

                return result;
            }

            private List<Integer> helper(int[] A, int[] B) {
                int n = A.length, m = B.length, j = 0;
                List<Integer> res = new ArrayList<>();
                // 2. 给 prev 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int prev = Integer.MIN_VALUE;

                for (int num : A) {
                    if (num == prev) continue;
                    while (j < m && B[j] < num) j++;
                    if (j == m || B[j] != num) res.add(num);
                    // 3. 样例 1 中，观察本行执行后 prev 的变化（节选）  1 → 2 → 3 → 2。
                    prev = num;
                }

                return res;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * The most straightforward approach is to check each element in one array against every element in the other array. For each number in `nums1`, we scan through all of `nums2` to see if it exists there. If not found, it belongs in our result. We repeat the same process for `nums2`. Using sets ensures we only include each distinct value once.
     * 时间: O(n * m) 空间: O(n + m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-the-difference-of-two-arrays.md
     */
    public static class Method3 {
        public static class Solution {
            public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
                Set<Integer> res1 = new HashSet<>();
                Set<Integer> res2 = new HashSet<>();

                for (int num1 : nums1) {
                    boolean found = false;
                    for (int num2 : nums2) {
                        if (num1 == num2) {
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        // 样例 1 中，观察本行执行后 res1 的变化（节选）  [1] → [1,3]。
                        res1.add(num1);
                    }
                }

                for (int num2 : nums2) {
                    boolean found = false;
                    for (int num1 : nums1) {
                        if (num1 == num2) {
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        res2.add(num2);
                    }
                }

                List<List<Integer>> result = new ArrayList<>();
                result.add(new ArrayList<>(res1));
                result.add(new ArrayList<>(res2));
                return result;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2215, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2215,\"name\":\"findDifference\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3],[2,4,6]],\"expected\":[[1,3],[4,6]]},{\"inputs\":[[1,2,3,3],[1,1,2,2]],\"expected\":[[3],[]]}]}";
}
