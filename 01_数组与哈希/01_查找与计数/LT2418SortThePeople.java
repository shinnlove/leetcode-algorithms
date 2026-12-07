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
 * LeetCode 2418 · 按身高排序 / Sort the People · Easy
 * 01_数组与哈希 / 01_查找与计数 · 全局 #927
 * https://leetcode.cn/problems/sort-the-people/
 * 排序、题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2418.Sort%20the%20People/README.md
 */
public class LT2418SortThePeople {
    public String[] sortPeople(String[] names, int[] heights) {
        return new Method1.Solution().sortPeople(names, heights);
    }

    public String[] sortPeopleV2(String[] names, int[] heights) {
        return new Method2.Solution().sortPeople(names, heights);
    }

    /**
     * 解法 1 · 排序
     * $n ≤ 10^3$，按身高降序排列姓名即可。身高互不相同，排序关键字唯一。为保持姓名与身高对应，对下标按 $heights$ 降序排序，再按下标取姓名。 根据题目描述，我们可以创建一个长度为 $n$ 的下标数组 $idx$，其中 $idx[i]=i$。然后我们对 $idx$ 中的每个下标按照 $heights$ 中对应的身高降序排序，最后遍历排序后的 $idx$ 中的每个下标 $i$，将 $names[i]$ 加入答案数组即可。 我们也可以创建一个长度为 $n$ 的数组 $arr$，数组中每个元素是一个二元组 $(heights[i], i)$，然后我们对 $arr$ 按照身高降序排序。最后遍历排序后的 $arr$ 中的每个元素 $(heights[i], i)$，将 $names[i]$ 加入答案数组即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 names 和 heights 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2418.Sort%20the%20People/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String[] sortPeople(String[] names, int[] heights) {
                int n = names.length;
                Integer[] idx = new Integer[n];
                Arrays.setAll(idx, i -> i);
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(idx, (i, j) -> heights[j] - heights[i]);
                String[] ans = new String[n];
                for (int i = 0; i < n; ++i) {
                    ans[i] = names[idx[i]];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * 方法一已用下标数组完成排序。也可以把身高与姓名绑成二元组后按身高降序排序，省去显式下标数组，语义相同。
     * 排序主导 O(n log n) 时间，计数、结果缓冲与排序工作空间保守上界 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2418.Sort%20the%20People/README.md
     */
    public static class Method2 {
        public static class Solution {
            public String[] sortPeople(String[] names, int[] heights) {
                int n = names.length;
                int[][] arr = new int[n][2];
                for (int i = 0; i < n; ++i) {
                    arr[i] = new int[] {heights[i], i};
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(arr, (a, b) -> b[0] - a[0]);
                String[] ans = new String[n];
                for (int i = 0; i < n; ++i) {
                    ans[i] = names[arr[i][1]];
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 双指针
     * 完整实现位于本题的 Java 文件。返回处 `return` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2401_2500/s2418_sort_the_people/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public String[] sortPeople(String[] names, int[] heights) {
                quicksort(names, heights, 0, heights.length - 1);
                return names;
            }

            private void quicksort(String[] names, int[] heights, int low, int high) {
                if (low >= high) {
                    return;
                }
                int start = low;
                int end = high;
                int mid = start + (end - start) / 2;
                int pivot = heights[mid];
                while (start < end) {
                    while (heights[start] > pivot) {
                        start++;
                    }
                    while (heights[end] < pivot) {
                        end--;
                    }
                    int tempHeight = heights[start];
                    heights[start] = heights[end];
                    heights[end] = tempHeight;
                    String tempName = names[start];
                    names[start] = names[end];
                    names[end] = tempName;
                }
                quicksort(names, heights, low, end - 1);
                quicksort(names, heights, start + 1, high);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2418, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2418,\"name\":\"sortPeople\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"Mary\",\"John\",\"Emma\"],[180,165,170]],\"expected\":[\"Mary\",\"Emma\",\"John\"]},{\"inputs\":[[\"Alice\",\"Bob\",\"Bob\"],[155,185,150]],\"expected\":[\"Bob\",\"Alice\",\"Bob\"]}]}";
}
