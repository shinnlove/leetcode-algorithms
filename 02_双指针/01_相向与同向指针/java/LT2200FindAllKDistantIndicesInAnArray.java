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
 * LeetCode 2200 · 找出数组中的所有 K 近邻下标 / Find All K-Distant Indices in an Array · Easy
 * 配套笔记  ../LT_2200_双指针_找出数组中的所有_K_近邻下标.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,4,9,1,3,9,5],9,1] → [1,2,3,4,5,6]
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #845
 * https://leetcode.cn/problems/find-all-k-distant-indices-in-an-array/
 * 枚举、预处理 + 二分查找、双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2200.Find%20All%20K-Distant%20Indices%20in%20an%20Array/README.md
 */
public class LT2200FindAllKDistantIndicesInAnArray {
    public List<Integer> findKDistantIndices(int[] nums, int key, int k) {
        return new Method1.Solution().findKDistantIndices(nums, key, k);
    }

    public List<Integer> findKDistantIndicesV2(int[] nums, int key, int k) {
        return new Method2.Solution().findKDistantIndices(nums, key, k);
    }

    public List<Integer> findKDistantIndicesV3(int[] nums, int key, int k) {
        return new Method3.Solution().findKDistantIndices(nums, key, k);
    }

    /**
     * 解法 1 · 枚举
     * 题目要求所有与某个 $key$ 下标距离不超过 $k$ 的位置。若对每个 $i$ 都向左右各看 $k$ 格，或对每个 $i$ 再扫一遍全数组判断是否存在合格的 $j$，时间均为 $O(n^2)$。 $n ≤ 10^3$，该复杂度可以通过。 真正需要判断的只是「区间 $[i-k, i+k]$ 内是否出现过 $key$」，不必列出全部配对。因此固定 $i$ 后枚举 $j$，一旦发现 $|i-j| ≤ k$ 且 $nums[j] = key$ 即可收入 $i$ 并结束内层循环。
     * 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2200.Find%20All%20K-Distant%20Indices%20in%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> findKDistantIndices(int[] nums, int key, int k) {
                int n = nums.length;
                List<Integer> ans = new ArrayList<>();
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (Math.abs(i - j) <= k && nums[j] == key) {
                            // 样例 1 中，观察本行执行后 ans 的变化（节选）  [1] → [1,2] → [1,2,3] → [1,2,3,4]。
                            ans.add(i);
                            break;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 预处理 + 二分查找
     * 方法一对每个 $i$ 都重新扫描，没有利用 $key$ 的出现位置可以预先收集这一事实。 $n$ 虽小，仍可将「区间内是否存在 $key$」从线性查询降为对数查询。 先扫一遍数组，把所有等于 $key$ 的下标按升序记入 $idx$。对每个 $i$，在有序的 $idx$ 上二分查找是否存在落在 $[i-k, i+k]$ 内的下标：左端用 $bisect\_left$，右端用 $bisect\_right$。若左右指针仍满足 $l ≤ r$，则 $i$ 合法。时间降为 $O(n log n)$。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2200.Find%20All%20K-Distant%20Indices%20in%20an%20Array/README.md
     */
    public static class Method2 {
        public static class Solution {
            public List<Integer> findKDistantIndices(int[] nums, int key, int k) {
                List<Integer> idx = new ArrayList<>();
                for (int i = 0; i < nums.length; i++) {
                    if (nums[i] == key) {
                        // 1. 样例 1 中，观察本行执行后 idx 的变化（节选）  [2] → [2,5]。
                        idx.add(i);
                    }
                }
                List<Integer> ans = new ArrayList<>();
                for (int i = 0; i < nums.length; ++i) {
                    int l = Collections.binarySearch(idx, i - k);
                    int r = Collections.binarySearch(idx, i + k + 1);
                    l = l < 0 ? -l - 1 : l;
                    r = r < 0 ? -r - 2 : r - 1;
                    // 2. 边界自测  令 l 恰好等于 r，仍会进入这一分支。若改变比较符号，最小反例是什么？
                    if (l <= r) {
                        ans.add(i);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 双指针
     * 方法二已经避免重复扫描 $key$，但仍要维护下标数组，并对每个 $i$ 做两次二分。注意到 $i$ 从左到右递增时，满足 $j ≥ i-k$ 且 $nums[j] = key$ 的最左下标也只会右移。 为此用指针 $j$ 单调前进：当 $j < i-k$，或当前格不是 $key$ 时将 $j$ 加一。若前进后仍有 $j ≤ i+k$，则 $i$ 是 K 近邻下标。一遍扫描即可，额外空间 $O(1)$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2200.Find%20All%20K-Distant%20Indices%20in%20an%20Array/README.md
     */
    public static class Method3 {
        public static class Solution {
            public List<Integer> findKDistantIndices(int[] nums, int key, int k) {
                int n = nums.length;
                List<Integer> ans = new ArrayList<>();
                for (int i = 0, j = 0; i < n; ++i) {
                    while (j < i - k || (j < n && nums[j] != key)) {
                        ++j;
                    }
                    if (j < n && j <= i + k) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  [1] → [1,2] → [1,2,3] → [1,2,3,4]。
                        ans.add(i);
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2200, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2200,\"name\":\"findKDistantIndices\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,4,9,1,3,9,5],9,1],\"expected\":[1,2,3,4,5,6]},{\"inputs\":[[2,2,2,2,2],2,2],\"expected\":[0,1,2,3,4]}]}";
}
