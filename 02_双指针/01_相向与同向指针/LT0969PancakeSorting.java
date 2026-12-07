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
 * LeetCode 969 · 煎饼排序 / Pancake Sorting · Medium
 * 02_双指针 / 01_相向与同向指针 · 全局 #1765
 * https://leetcode.cn/problems/pancake-sorting/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0969.Pancake%20Sorting/README.md
 */
public class LT0969PancakeSorting {
    public List<Integer> pancakeSort(int[] arr) {
        return new Method1.Solution().pancakeSort(arr);
    }

    /**
     * 解法 1 · 两次前缀翻转固定一项
     * 烙饼排序每次反转前缀。数组是 $1..n$ 的排列，可从大到小就位：先把 $k$ 翻到最前，再翻到最终位置 $k$。记录两次翻转的前缀长度。已就位的后缀不必再动。
     * 依次将最大元素翻转到位，O(n²) 时间，输出最多 2n 次翻转，辅助依赖切片复制，最多 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0969.Pancake%20Sorting/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> pancakeSort(int[] arr) {
                int n = arr.length;
                List<Integer> ans = new ArrayList<>();
                for (int i = n - 1; i > 0; --i) {
                    int j = i;
                    for (; j > 0 && arr[j] != i + 1; --j)
                        ;
                    if (j < i) {
                        if (j > 0) {
                            ans.add(j + 1);
                            reverse(arr, j);
                        }
                        ans.add(i + 1);
                        reverse(arr, i);
                    }
                }
                return ans;
            }

            private void reverse(int[] arr, int j) {
                for (int i = 0; i < j; ++i, --j) {
                    int t = arr[i];
                    arr[i] = arr[j];
                    arr[j] = t;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(969, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":969,\"name\":\"pancakeSort\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,2,4,1]],\"expected\":[4,2,4,3]},{\"inputs\":[[1,2,3]],\"expected\":[]}]}";
}
