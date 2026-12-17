package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 955 · 删列造序 II / Delete Columns to Make Sorted II · Medium
 * 配套笔记  ../LT_0955_贪心_删列造序_II.md
 * 手算样例 1（参数列表 → 参考结果）  [["ca","bb","ac"]] → 1
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1362
 * https://leetcode.cn/problems/delete-columns-to-make-sorted-ii/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0955.Delete%20Columns%20to%20Make%20Sorted%20II/README.md
 */
public class LT0955DeleteColumnsToMakeSortedIi {
    public int minDeletionSize(String[] strs) {
        return new Method1.Solution().minDeletionSize(strs);
    }

    /**
     * 解法 1 · 贪心
     * 删除最少列使整行从上到下按字典序非降。字典序由左到右第一处不同决定，已分出大小的相邻对不再受后面列影响。从左扫描：若某对尚未确定且当前列逆序，则该列必须删；否则用本列严格升序把对标记为已确定。
     * 时间复杂度 O(nm)，空间复杂度 O(n)。其中 n 和 m 分别为字符串数组的长度和每个字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0955.Delete%20Columns%20to%20Make%20Sorted%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minDeletionSize(String[] strs) {
                int n = strs.length;
                int m = strs[0].length();
                boolean[] st = new boolean[n - 1];
                int ans = 0;
                for (int j = 0; j < m; ++j) {
                    boolean mustDel = false;
                    for (int i = 0; i < n - 1; ++i) {
                        if (!st[i] && strs[i].charAt(j) > strs[i + 1].charAt(j)) {
                            mustDel = true;
                            break;
                        }
                    }
                    if (mustDel) {
                        ++ans;
                    } else {
                        for (int i = 0; i < n - 1; ++i) {
                            if (!st[i] && strs[i].charAt(j) < strs[i + 1].charAt(j)) {
                                st[i] = true;
                            }
                        }
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(955, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":955,\"name\":\"minDeletionSize\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"ca\",\"bb\",\"ac\"]],\"expected\":1},{\"inputs\":[[\"xc\",\"yb\",\"za\"]],\"expected\":0},{\"inputs\":[[\"zyx\",\"wvu\",\"tsr\"]],\"expected\":3}]}";
}
