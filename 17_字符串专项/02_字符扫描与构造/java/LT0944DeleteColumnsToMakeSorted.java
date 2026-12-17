package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;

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
 * LeetCode 944 · 删列造序 / Delete Columns to Make Sorted · Easy
 * 配套笔记  ../LT_0944_字符串专项_删列造序.md
 * 手算样例 1（参数列表 → 参考结果）  [["cba","daf","ghi"]] → 1
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #837
 * https://leetcode.cn/problems/delete-columns-to-make-sorted/
 * 逐列比较、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0944.Delete%20Columns%20to%20Make%20Sorted/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/111/b/944.md
 */
public class LT0944DeleteColumnsToMakeSorted {
    public int minDeletionSize(String[] strs) {
        return new Method1.Solution().minDeletionSize(strs);
    }

    public int minDeletionSizeV2(String[] strs) {
        return new Method2.Solution().minDeletionSize(strs);
    }

    /**
     * 解法 1 · 逐列比较
     * 删除最少列使每一列从上到下非降。列之间独立，一列只要存在相邻逆序就必须删。逐列比较相邻行，发现逆序即计数并处理下一列。
     * 时间复杂度 O(L)，空间复杂度 O(1)。其中 L 为字符串数组 strs 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0944.Delete%20Columns%20to%20Make%20Sorted/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minDeletionSize(String[] strs) {
                int m = strs[0].length(), n = strs.length;
                int ans = 0;
                for (int j = 0; j < m; ++j) {
                    for (int i = 1; i < n; ++i) {
                        if (strs[i].charAt(j) < strs[i - 1].charAt(j)) {
                            ++ans;
                            break;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * n 行、m 列。每列排序比较时 O(mn log n)，列缓冲 O(n)。相邻比较版可降为 O(mn)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/111/b/944.md
     */
    public static class Method2 {
        public static class Solution {
            public int minDeletionSize(String[] strs) {
                int n = strs.length;
                int m = strs[0].length();
                int ans = 0;
                for (int j = 0; j < m; j++) {
                    for (int i = 1; i < n; i++) { // 遍历 j 列的字母
                        if (strs[i - 1].charAt(j) > strs[i].charAt(j)) {
                            ans++;
                            break;
                        }
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(944, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":944,\"name\":\"minDeletionSize\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"cba\",\"daf\",\"ghi\"]],\"expected\":1},{\"inputs\":[[\"a\",\"b\"]],\"expected\":0},{\"inputs\":[[\"zyx\",\"wvu\",\"tsr\"]],\"expected\":3}]}";
}
