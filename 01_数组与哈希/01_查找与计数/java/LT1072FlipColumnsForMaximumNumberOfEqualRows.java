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
 * LeetCode 1072 · 按列翻转得到最大值等行数 / Flip Columns For Maximum Number of Equal Rows · Medium
 * 配套笔记  ../LT_1072_数组与哈希_按列翻转得到最大值等行数.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,1],[1,1]]] → 1
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1655
 * https://leetcode.cn/problems/flip-columns-for-maximum-number-of-equal-rows/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1072.Flip%20Columns%20For%20Maximum%20Number%20of%20Equal%20Rows/README.md
 */
public class LT1072FlipColumnsForMaximumNumberOfEqualRows {
    public int maxEqualRowsAfterFlips(int[][] matrix) {
        return new Method1.Solution().maxEqualRowsAfterFlips(matrix);
    }

    /**
     * 解法 1 · 哈希表
     * 翻转若干列后，相同的行会变成全 $0$ 或全 $1$。两行能同时被翻成相等，当且仅当它们相同或互为取反。 $m,n≤ 300$，应按模式计数而不是枚举 $2^n$ 种翻转。 把每行规范化为「首元素为 $0$」的形式：若以 $1$ 开头则整行取反。这样互反的两行落入同一键。 哈希表统计规范化元组的出现次数，最大值即为答案。
     * 时间复杂度 O(mn)，空间复杂度 O(m)。其中 m 和 n 分别是矩阵的行数和列数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1072.Flip%20Columns%20For%20Maximum%20Number%20of%20Equal%20Rows/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxEqualRowsAfterFlips(int[][] matrix) {
                Map<String, Integer> cnt = new HashMap<>();
                int ans = 0, n = matrix[0].length;
                for (var row : matrix) {
                    char[] cs = new char[n];
                    for (int i = 0; i < n; ++i) {
                        cs[i] = (char) (row[0] ^ row[i]);
                    }
                    // cnt 用 String.valueOf(cs) 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    ans = Math.max(ans, cnt.merge(String.valueOf(cs), 1, Integer::sum));
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希计数
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1072.%20Flip%20Columns%20For%20Maximum%20Number%20of%20Equal%20Rows
     */
    public static class Method2 {
        public static class Solution {
          public int maxEqualRowsAfterFlips(int[][] matrix) {
            final int m = matrix.length;
            final int n = matrix[0].length;
            int ans = 0;
            int[] flip = new int[n];
            Set<Integer> seen = new HashSet<>();

            for (int i = 0; i < m; ++i) {
              if (seen.contains(i))
                continue;
              int count = 0;
              for (int j = 0; j < n; ++j)
                flip[j] = 1 ^ matrix[i][j];
              for (int k = 0; k < m; ++k)
                if (Arrays.equals(matrix[k], matrix[i]) || Arrays.equals(matrix[k], flip)) {
                  // 1. 样例 1 中，观察本行执行后 seen 的变化（节选）  [0] → [0,1]。
                  seen.add(k);
                  ++count;
                }
              // 2. ans 是滚动维护的历史最大值。新候选 count 不能改进时保留原值。
              ans = Math.max(ans, count);
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1072, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1072,\"name\":\"maxEqualRowsAfterFlips\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,1],[1,1]]],\"expected\":1},{\"inputs\":[[[0,1],[1,0]]],\"expected\":2},{\"inputs\":[[[0,0,0],[0,0,1],[1,1,0]]],\"expected\":2}]}";
}
