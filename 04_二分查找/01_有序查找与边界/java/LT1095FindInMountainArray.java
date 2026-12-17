package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 1095 · 山脉数组中查找目标值 / Find in Mountain Array · Hard
 * 配套笔记  ../LT_1095_二分查找_山脉数组中查找目标值.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,3,1],3] → 2
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #776
 * https://leetcode.cn/problems/find-in-mountain-array/
 * 二分查找、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1095.Find%20in%20Mountain%20Array/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-in-mountain-array.md
 */
public class LT1095FindInMountainArray {
    /**
     * 解法 1 · 二分查找
     * 山脉数组只能通过 $get$ 访问，长度 $10^4$，必须把查询次数压到对数。先定位峰顶，再在左侧升序、右侧降序各做一次二分。 比较 $get(mid)$ 与 $get(mid+1)$ 可判断峰在哪一侧。`search` 用系数 $k=\pm 1$ 统一升序与降序上的下界查找。 先查左半，没有再查右半，保证返回最小下标。 我们先通过二分查找，找到数组中的最大值所在的下标 $l$，那么数组就可以被分成两段，前半段是递增的，后半段是递减的。 然后我们在前半段中使用二分查找，查找目标值所在的下标，如果找不到，再在后半段中使用二分查找，查找目标值所在的下标。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1095.Find%20in%20Mountain%20Array/README.md
     */
    public static class Method1 {
        /**
         * // This is MountainArray's API interface.
         * // You should not implement it, or speculate about its implementation
         * interface MountainArray {
         *     public int get(int index) {
                // 山脉数组只能通过 get 访问，长度 10^4，必须把查询次数压到对数。先定位峰顶，再在左侧升序、右侧降序各做一次二分。 比较 get(mid) 与 get(mid+1) 可判断峰在哪一侧。search 用系数 k=\pm 1 统一升序与降序上的下界查找。 先查左半，没有再查右半，保证返回最小下标。}
         *     public int length() {}
         * }
         */

        public static class Solution {
            private MountainArray mountainArr;
            private int target;

            public int findInMountainArray(int target, MountainArray mountainArr) {
                int n = mountainArr.length();
                int l = 0, r = n - 1;
                while (l < r) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >>> 1;
                    if (mountainArr.get(mid) > mountainArr.get(mid + 1)) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        r = mid;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = mid + 1;
                    }
                }
                this.mountainArr = mountainArr;
                this.target = target;
                int ans = search(0, l, 1);
                return ans == -1 ? search(l + 1, n - 1, -1) : ans;
            }

            private int search(int l, int r, int k) {
                while (l < r) {
                    // 4. 样例 1 中，观察本行执行后 mid 的变化（节选）  2 → 1。
                    int mid = (l + r) >>> 1;
                    if (k * mountainArr.get(mid) >= k * target) {
                        r = mid;
                    } else {
                        l = mid + 1;
                    }
                }
                return mountainArr.get(l) == target ? l : -1;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * The simplest approach is to scan through the mountain array from left to right. Since we need the minimum index, returning the first occurrence guarantees the correct answer. This works because a linear scan naturally encounters smaller indices first.
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-in-mountain-array.md
     */
    public static class Method2 {
        /**
         * // This is MountainArray's API interface.
         * // You should not implement it, or speculate about its implementation
         * interface MountainArray {
         *     public int get(int index) {}
         *     public int length() {}
         * }
         */

        public static class Solution {
            public int findInMountainArray(int target, MountainArray mountainArr) {
                int n = mountainArr.length();

                for (int i = 0; i < n; i++) {
                    if (mountainArr.get(i) == target) {
                        return i;
                    }
                }

                return -1;
            }
        }
    }


    /**
     * 解法 3 · 二分查找 + Caching
     * The MountainArray API may have limited calls or expensive operations. During peak-finding, we query values at `mid - 1`, `mid`, and `mid + 1`, and some of these indices may be queried again in subsequent binary searches. By caching previously retrieved values, we avoid redundant API calls. This is particularly useful when the peak-finding phase overlaps with the search regions.
     * 时间: O(log n) 空间: O(log n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-in-mountain-array.md
     */
    public static class Method3 {
        /**
         * // This is MountainArray's API interface.
         * // You should not implement it, or speculate about its implementation
         * interface MountainArray {
         *     public int get(int index) {}
         *     public int length() {}
         * }
         */

        public static class Solution {
            private Map<Integer, Integer> cache = new HashMap<>();

            private int get(int index, MountainArray mountainArr) {
                if (!cache.containsKey(index)) {
                    // 1. 样例 1 中，观察本行执行后 cache 的变化（节选）  {2:3} → {2:3,3:4} → {2:3,3:4,4:5} → {2:3,3:4,4:5,5:3}。
                    cache.put(index, mountainArr.get(index));
                }
                return cache.get(index);
            }

            private int binarySearch(int l, int r, boolean ascending, MountainArray mountainArr, int target) {
                while (l <= r) {
                    int m = (l + r) >> 1;
                    int val = get(m, mountainArr);
                    if (val == target) {
                        return m;
                    }
                    if (ascending == (val < target)) {
                        // 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = m + 1;
                    } else {
                        r = m - 1;
                    }
                }
                return -1;
            }

            public int findInMountainArray(int target, MountainArray mountainArr) {
                int length = mountainArr.length();

                // Find Peak
                int l = 1, r = length - 2, peak = 0;
                while (l <= r) {
                    int m = (l + r) >> 1;
                    int left = get(m - 1, mountainArr);
                    int mid = get(m, mountainArr);
                    int right = get(m + 1, mountainArr);
                    if (left < mid && mid < right) {
                        l = m + 1;
                    } else if (left > mid && mid > right) {
                        r = m - 1;
                    } else {
                        peak = m;
                        break;
                    }
                }

                // Search left portion
                int res = binarySearch(0, peak, true, mountainArr, target);
                if (res != -1) {
                    return res;
                }

                // Search right portion
                return binarySearch(peak, length - 1, false, mountainArr, target);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1095, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1095,\"name\":\"findInMountainArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5,3,1],3],\"expected\":2},{\"inputs\":[[0,1,2,4,2,1],3],\"expected\":-1}]}";
}
