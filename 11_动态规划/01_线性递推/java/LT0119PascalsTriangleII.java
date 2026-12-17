package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 119 · 杨辉三角 II / Pascal's Triangle II · Easy
 * 配套笔记  ../LT_0119_动态规划_杨辉三角_II.md
 * 只保留一行时必须从右往左更新。
 * 手算样例 1（参数列表 → 参考结果）  [3] → [1,3,3,1]
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #465
 * https://leetcode.cn/problems/pascals-triangle-ii/
 * 递推、动态规划 (自顶向下)、动态规划 (自底向上)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0119.Pascal%27s%20Triangle%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pascals-triangle-ii.md
 */
public class LT0119PascalsTriangleII {
    public List<Integer> getRow(int rowIndex) {
        return new Method1.Solution().getRow(rowIndex);
    }

    public List<Integer> getRowV2(int rowIndex) {
        return new Method2.Solution().getRow(rowIndex);
    }

    public List<Integer> getRowV3(int rowIndex) {
        return new Method3.Solution().getRow(rowIndex);
    }

    /**
     * 解法 1 · 递推
     * 只要第 $r$ 行，不必保存整个三角形。进阶还要求 $O(r)$ 空间。从后往前把 $f[j]$ 累加 $f[j-1]$，右侧已是新行、左侧仍是旧行，一行数组即可滚动到 $rowIndex$。 我们创建一个长度为 $rowIndex + 1$ 的数组 $f$，初始时所有元素均为 $1$。 接下来，我们从第 $2$ 行开始，从后往前计算当前行的第 $j$ 个元素的值 $f[j] = f[j] + f[j - 1]$，其中 $j \in [1, i - 1]$。 最后返回 $f$ 即可。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是给定的行数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0119.Pascal%27s%20Triangle%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> getRow(int rowIndex) {
                List<Integer> f = new ArrayList<>();
                for (int i = 0; i < rowIndex + 1; ++i) {
                    // 样例 1 中，观察本行执行后 f 的变化（节选）  [1] → [1,1] → [1,1,1] → [1,1,1,1]。
                    f.add(1);
                }
                for (int i = 2; i < rowIndex + 1; ++i) {
                    for (int j = i - 1; j > 0; --j) {
                        f.set(j, f.get(j) + f.get(j - 1));
                    }
                }
                return f;
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (自顶向下)
     * To get row `n`, we need row `n - 1` first. Each row depends on the previous one, with interior elements being the sum of two adjacent elements from above. Recursion naturally models this dependency: we compute the previous row, then build the current row from it.
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pascals-triangle-ii.md
     */
    public static class Method2 {
        public static class Solution {
            public List<Integer> getRow(int rowIndex) {
                if (rowIndex == 0) return Arrays.asList(1);

                List<Integer> curRow = new ArrayList<>(Arrays.asList(1));
                List<Integer> prevRow = getRow(rowIndex - 1);

                for (int i = 1; i < rowIndex; i++) {
                    curRow.add(prevRow.get(i - 1) + prevRow.get(i));
                }

                // 样例 1 中，观察本行执行后 curRow 的变化（节选）  [1,1] → [1,2,1] → [1,3,3,1]。
                curRow.add(1);
                return curRow;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自底向上)
     * We build the entire triangle iteratively from row 0 up to the target row. Each row is constructed using values from the previous row. Though we store all rows, we only need the last one as our answer.
     * 时间: O(n ^ 2) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pascals-triangle-ii.md
     */
    public static class Method3 {
        public static class Solution {
            public List<Integer> getRow(int rowIndex) {
                List<List<Integer>> res = new ArrayList<>();
                for (int i = 0; i <= rowIndex; i++) {
                    List<Integer> row = new ArrayList<>(Collections.nCopies(i + 1, 1));
                    for (int j = 1; j < i; j++) {
                        row.set(j, res.get(i - 1).get(j - 1) + res.get(i - 1).get(j));
                    }
                    // 样例 1 中，观察本行执行后 res 的变化（节选）  [[1]] → [[1],[1,1]] → [[1],[1,1],[1,2,1]] → [[1],[1,1],[1,2,1],[1,3,3,1]]。
                    res.add(row);
                }
                return res.get(rowIndex);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(119, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":119,\"name\":\"getRow\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3],\"expected\":[1,3,3,1]},{\"inputs\":[0],\"expected\":[1]},{\"inputs\":[1],\"expected\":[1,1]}]}";
}
