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
 * LeetCode 118 · 杨辉三角 / Pascal's Triangle · Easy
 * 配套笔记  ../LT_0118_动态规划_杨辉三角.md
 * 生成杨辉三角所有行。
 * 手算样例 1（参数列表 → 参考结果）  [5] → [[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #132
 * https://leetcode.cn/problems/pascals-triangle/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0118.Pascal%27s%20Triangle/README.md
 */
public class LT0118PascalsTriangle {
    public List<List<Integer>> generate(int numRows) {
        return new Method1.Solution().generate(numRows);
    }

    /**
     * 解法 1 · 模拟
     * 第 $i$ 行由上一行相邻两项相加得到，两端为 $1$。 $numRows≤ 30$，按行模拟即可。每一行只依赖上一行，依次生成并保存。 我们先创建一个答案数组 $f$，然后将 $f$ 的第一行元素设为 $[1]$。接下来，我们从第二行开始，每一行的开头和结尾元素都是 $1$，其它 $f[i][j] = f[i - 1][j - 1] + f[i - 1][j]$。
     * 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 为给定的行数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0118.Pascal%27s%20Triangle/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<Integer>> generate(int numRows) {
                List<List<Integer>> f = new ArrayList<>();
                f.add(Arrays.asList(1));
                for (int i = 0; i < numRows - 1; ++i) {
                    List<Integer> g = new ArrayList<>();
                    g.add(1);
                    for (int j = 1; j < f.get(i).size(); ++j) {
                        g.add(f.get(i).get(j - 1) + f.get(i).get(j));
                    }
                    // 样例 1 中，观察本行执行后 g 的变化（节选）  [1,1] → [1,2,1] → [1,3,3,1] → [1,4,6,4,1]。
                    g.add(1);
                    f.add(g);
                }
                return f;
            }
        }
    }


    /**
     * 解法 2 · 哈希集合与位运算
     * 时间 O(n^2)，空间 O(n^2)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/118.%20Pascal%27s%20Triangle
     */
    public static class Method2 {
        public static class Solution {
          public List<List<Integer>> generate(int numRows) {
            List<List<Integer>> ans = new ArrayList<>();

            for (int i = 0; i < numRows; ++i) {
              Integer[] temp = new Integer[i + 1];
              Arrays.fill(temp, 1);
              // 样例 1 中，观察本行执行后 ans 的变化（节选）  [[1]] → [[1],[1,1]] → [[1],[1,1],[1,1,1]] → [[1],[1,1],[1,1,1],[1,1,1,1]]。
              ans.add(Arrays.asList(temp));
            }

            for (int i = 2; i < numRows; ++i)
              for (int j = 1; j < ans.get(i).size() - 1; ++j)
                ans.get(i).set(j, ans.get(i - 1).get(j - 1) + ans.get(i - 1).get(j));

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(118, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":118,\"name\":\"generate\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5],\"expected\":[[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]},{\"inputs\":[1],\"expected\":[[1]]}]}";
}
