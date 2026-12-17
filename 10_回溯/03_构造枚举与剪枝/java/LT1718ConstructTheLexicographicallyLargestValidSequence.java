package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;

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
 * LeetCode 1718 · 构建字典序最大的可行序列 / Construct the Lexicographically Largest Valid Sequence · Medium
 * 配套笔记  ../LT_1718_回溯_构建字典序最大的可行序列.md
 * 按降序试填与回溯：在最左空位优先放更大的数i，同时预留距离i的第二个位置；1只放一次。首次完整解就是字典序最大解，失败时成对撤销。
 * 手算样例 1（参数列表 → 参考结果）  [3] → [3,1,2,3,2]
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #857
 * https://leetcode.cn/problems/construct-the-lexicographically-largest-valid-sequence/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1718.Construct%20the%20Lexicographically%20Largest%20Valid%20Sequence/README.md
 */
public class LT1718ConstructTheLexicographicallyLargestValidSequence {
    public int[] constructDistancedSequence(int n) {
        return new Method1.Solution().constructDistancedSequence(n);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 长度为 $2n-1$ 的序列中， $1$ 出现一次， $2..n$ 各出现两次且间距恰为该数。 $n$ 较小，可回溯搜索。 字典序最大要求优先放置较大的数。从左到右填空位，对每个空位从 $n$ 试到 $2$，再试 $1$。 $path$ 记录已填值， $cnt$ 记录剩余次数。数 $i$ 占用 $u$ 与 $u+i$；一旦填满 $2n-1$ 个位置即得到题目保证存在的解。
     * 回溯按降序尝试 n 个数。保守上界 O(n!·n²)，路径、位置表 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1718.Construct%20the%20Lexicographically%20Largest%20Valid%20Sequence/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] path;
            private int[] cnt;
            private int n;

            public int[] constructDistancedSequence(int n) {
                this.n = n;
                path = new int[n * 2];
                cnt = new int[n * 2];
                Arrays.fill(cnt, 2);
                cnt[1] = 1;
                dfs(1);
                int[] ans = new int[n * 2 - 1];
                for (int i = 0; i < ans.length; ++i) {
                    ans[i] = path[i + 1];
                }
                return ans;
            }

            private boolean dfs(int u) {
                if (u == n * 2) {
                    return true;
                }
                if (path[u] > 0) {
                    return dfs(u + 1);
                }
                for (int i = n; i > 1; --i) {
                    if (cnt[i] > 0 && u + i < n * 2 && path[u + i] == 0) {
                        cnt[i] = 0;
                        path[u] = i;
                        path[u + i] = i;
                        if (dfs(u + 1)) {
                            return true;
                        }
                        cnt[i] = 2;
                        path[u] = 0;
                        path[u + i] = 0;
                    }
                }
                if (cnt[1] > 0) {
                    path[u] = 1;
                    cnt[1] = 0;
                    if (dfs(u + 1)) {
                        return true;
                    }
                    cnt[1] = 1;
                    path[u] = 0;
                }
                return false;
            }
        }
    }


    /**
     * 解法 2 · 深度优先搜索、位运算
     * 以 dfs(n, 0, 0, ans) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 时间 O(2^n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1718.%20Construct%20the%20Lexicographically%20Largest%20Valid%20Sequence
     */
    public static class Method2 {
        public static class Solution {
          public int[] constructDistancedSequence(int n) {
            int[] ans = new int[2 * n - 1];
            dfs(n, 0, 0, ans);
            return ans;
          }

          private boolean dfs(int n, int i, int mask, int[] ans) {
            if (i == ans.length)
              return true;
            if (ans[i] > 0)
              return dfs(n, i + 1, mask, ans);

            // Greedily fill in `ans` in descending order.
            for (int num = n; num >= 1; --num) {
              if ((mask >> num & 1) == 1)
                continue;
              if (num == 1) {
                ans[i] = num;
                if (dfs(n, i + 1, mask | 1 << num, ans))
                  return true;
                ans[i] = 0;
              } else { // num in [2, n]
                if (i + num >= ans.length || ans[i + num] > 0)
                  continue;
                ans[i] = num;
                ans[i + num] = num;
                if (dfs(n, i + 1, mask | 1 << num, ans))
                  return true;
                ans[i + num] = 0;
                ans[i] = 0;
              }
            }

            return false;
          }
        }
    }

    /**
     * 解法 3 · 回溯
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1701_1800/s1718_construct_the_lexicographically_largest_valid_sequence/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int[] constructDistancedSequence(int n) {
                int[] result = new int[n * 2 - 1];
                boolean[] visited = new boolean[n + 1];
                backtracking(0, result, visited, n);
                return result;
            }

            private boolean backtracking(int index, int[] result, boolean[] visited, int n) {
                if (index == result.length) {
                    return true;
                }
                if (result[index] != 0) {
                    return backtracking(index + 1, result, visited, n);
                } else {
                    for (int i = n; i > 0; i--) {
                        if (visited[i]) {
                            continue;
                        }
                        // 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
                        visited[i] = true;
                        result[index] = i;
                        if (i == 1) {
                            if (backtracking(index + 1, result, visited, n)) {
                                return true;
                            }
                        } else if (index + i < result.length && result[index + i] == 0) {
                            result[i + index] = i;
                            if (backtracking(index + 1, result, visited, n)) {
                                return true;
                            }
                            result[index + i] = 0;
                        }
                        result[index] = 0;
                        visited[i] = false;
                    }
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1718, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1718,\"name\":\"constructDistancedSequence\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3],\"expected\":[3,1,2,3,2]},{\"inputs\":[5],\"expected\":[5,3,1,4,3,5,2,4,2]}]}";
}
