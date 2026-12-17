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
 * LeetCode 1122 · 数组的相对排序 / Relative Sort Array · Easy
 * 配套笔记  ../LT_1122_数组与哈希_数组的相对排序.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,1,3,2,4,6,7,9,2,19],[2,1,4,3,9,6]] → [2,2,2,1,4,3,3,9,6,7,19]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #906
 * https://leetcode.cn/problems/relative-sort-array/
 * 自定义排序、计数排序、哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1122.Relative%20Sort%20Array/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/relative-sort-array.md
 */
public class LT1122RelativeSortArray {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        return new Method1.Solution().relativeSortArray(arr1, arr2);
    }

    public int[] relativeSortArrayV2(int[] arr1, int[] arr2) {
        return new Method2.Solution().relativeSortArray(arr1, arr2);
    }

    public int[] relativeSortArrayV3(int[] arr1, int[] arr2) {
        return new Method3.Solution().relativeSortArray(arr1, arr2);
    }

    /**
     * 解法 1 · 自定义排序
     * 排序关键字由 $arr2$ 中的相对次序决定，未出现的元素再按自身大小排在后面。哈希表记下 $arr2$ 的下标，自定义比较键为「在表中则用下标，否则用 $1000+x$」，一次排序即可同时处理两类元素。 $arr2$ 中的值互不相同，下标作为次序是稳定的。 我们先用哈希表 $pos$ 记录数组 $arr2$ 中每个元素的位置。然后，我们将数组 $arr1$ 中的每个元素映射成一个二元组 $(pos.get(x, 1000 + x), x)$，并对二元组进行排序。最后我们取出所有二元组的第二个元素并返回即可。
     * 时间复杂度 O(n log n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是数组 arr1 和 arr2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1122.Relative%20Sort%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] relativeSortArray(int[] arr1, int[] arr2) {
                Map<Integer, Integer> pos = new HashMap<>(arr2.length);
                for (int i = 0; i < arr2.length; ++i) {
                    // 样例 1 中，观察本行执行后 pos 的变化（节选）  {2:0} → {1:1,2:0} → {1:1,2:0,4:2} → {1:1,2:0,3:3,4:2}。
                    pos.put(arr2[i], i);
                }
                int[][] arr = new int[arr1.length][0];
                for (int i = 0; i < arr.length; ++i) {
                    arr[i] = new int[] {arr1[i], pos.getOrDefault(arr1[i], arr2.length + arr1[i])};
                }
                Arrays.sort(arr, (a, b) -> a[1] - b[1]);
                for (int i = 0; i < arr.length; ++i) {
                    arr1[i] = arr[i][0];
                }
                return arr1;
            }
        }
    }

    /**
     * 解法 2 · 计数排序
     * 方法一的比较排序为 $O(n log n)$。值域不大时，先统计 $arr1$ 频次，再按 $arr2$ 顺序依次输出，最后按值扫描剩余元素，可在线性时间内完成。 我们可以使用计数排序的思想，首先统计数组 $arr1$ 中每个元素的出现次数，然后按照数组 $arr2$ 中的顺序，将 $arr1$ 中的元素按照出现次数放入答案数组 $ans$ 中。最后，我们遍历 $arr1$ 中的所有元素，将未在 $arr2$ 中出现的元素按照升序放入答案数组 $ans$ 的末尾。
     * 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 和 m 分别是数组 arr1 和 arr2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1122.Relative%20Sort%20Array/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] relativeSortArray(int[] arr1, int[] arr2) {
                int[] cnt = new int[1001];
                int mi = 1001, mx = 0;
                for (int x : arr1) {
                    // 1. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[x];
                    mi = Math.min(mi, x);
                    // 2. mx 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                    mx = Math.max(mx, x);
                }
                int m = arr1.length;
                int[] ans = new int[m];
                int i = 0;
                for (int x : arr2) {
                    while (cnt[x] > 0) {
                        // 3. cnt 以 x 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                        --cnt[x];
                        ans[i++] = x;
                    }
                }
                for (int x = mi; x <= mx; ++x) {
                    while (cnt[x] > 0) {
                        --cnt[x];
                        ans[i++] = x;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 哈希表
     * Instead of repeatedly scanning `arr1` for each element in `arr2`, we can first count the frequency of each element in `arr1` using a hash map. This allows O(1) lookups when building the result. We also use a set to quickly identify which elements from `arr1` are not in `arr2`. These "extra" elements are collected separately, sorted, and appended to the end of the result.
     * 时间: O(n + m + n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/relative-sort-array.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] relativeSortArray(int[] arr1, int[] arr2) {
                Set<Integer> arr2Set = new HashSet<>();
                for (int num : arr2) arr2Set.add(num);

                Map<Integer, Integer> count = new HashMap<>();
                List<Integer> end = new ArrayList<>();
                for (int num : arr1) {
                    if (!arr2Set.contains(num)) end.add(num);
                    // 1. 查 count 时，键 num 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    count.put(num, count.getOrDefault(num, 0) + 1);
                }
                Collections.sort(end);

                List<Integer> res = new ArrayList<>();
                for (int num : arr2) {
                    // 2. 样例 1 中，观察本行执行后 freq 的变化（节选）  3 → 1 → 1 → 2。
                    int freq = count.get(num);
                    for (int i = 0; i < freq; i++) res.add(num);
                }
                res.addAll(end);

                return res.stream().mapToInt(i -> i).toArray();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1122, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1122,\"name\":\"relativeSortArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,1,3,2,4,6,7,9,2,19],[2,1,4,3,9,6]],\"expected\":[2,2,2,1,4,3,3,9,6,7,19]},{\"inputs\":[[28,6,22,8,44,17],[22,28,8,6]],\"expected\":[22,28,8,6,17,44]}]}";
}
