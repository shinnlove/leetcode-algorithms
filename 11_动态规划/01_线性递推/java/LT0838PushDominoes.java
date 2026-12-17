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
 * LeetCode 838 · 推多米诺 / Push Dominoes · Medium
 * 配套笔记  ../LT_0838_动态规划_推多米诺.md
 * 手算样例 1（参数列表 → 参考结果）  ["RR.L"] → "RR.L"
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #808
 * https://leetcode.cn/problems/push-dominoes/
 * 多源  BFS、Force From Left & Right、Iteration (贪心)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0838.Push%20Dominoes/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/push-dominoes.md
 */
public class LT0838PushDominoes {
    public String pushDominoes(String dominoes) {
        return new Method1.Solution().pushDominoes(dominoes);
    }

    public String pushDominoesV2(String dominoes) {
        return new Method2.Solution().pushDominoes(dominoes);
    }

    public String pushDominoesV3(String dominoes) {
        return new Method3.Solution().pushDominoes(dominoes);
    }

    /**
     * 解法 1 · 多源 BFS
     * 多米诺同时向左右倒，相向作用会抵消。 $n≤ 10^5$，模拟每一秒全体倾倒偏慢。力从已倒下的牌向外传播，等价于多源 BFS。 初始所有 $L$、 $R$ 入队。某格只在同一时刻收到一种力才倒下；同时收到左右力则保持竖直。按时间分层扩展即可得到最终状态。 把所有初始受到推力的骨牌（`L` 或 `R`）视作 源点，它们会同时向外扩散各自的力。用队列按时间层级（0, 1, 2 …）进行 BFS： 我们定义 $time[i]$ 记录第 _i_ 张骨牌第一次受力的时刻，`-1` 表示尚未受力，定义 $force[i]$ 是一个长度可变的列表，存放该骨牌在同一时刻收到的方向（`'L'`、`'R'`）。初始时把所有 `L/R` 的下标压入队列，并将它们的时间置 0。 当弹出下标 _i_ 时，若 $force[i]$ 只有一个方向，骨牌就会倒向该方向 $f$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是骨牌的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0838.Push%20Dominoes/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String pushDominoes(String dominoes) {
                // 多米诺同时向左右倒，相向作用会抵消。 n\le 10^5，模拟每一秒全体倾倒偏慢。力从已倒下的牌向外传播，等价于多源 BFS。 初始所有 L、 R 入队。某格只在同一时刻收到一种力才倒下；同时收到左右力则保持竖直。按时间分层扩展即可得到最终状态。
                int n = dominoes.length();
                Deque<Integer> q = new ArrayDeque<>();
                int[] time = new int[n];
                Arrays.fill(time, -1);
                List<Character>[] force = new List[n];
                for (int i = 0; i < n; ++i) {
                    force[i] = new ArrayList<>();
                }
                for (int i = 0; i < n; ++i) {
                    // 样例 1 中，观察本行执行后 f 的变化（节选）  R → R → . → L。
                    char f = dominoes.charAt(i);
                    if (f != '.') {
                        q.offer(i);
                        time[i] = 0;
                        force[i].add(f);
                    }
                }
                char[] ans = new char[n];
                Arrays.fill(ans, '.');
                while (!q.isEmpty()) {
                    int i = q.poll();
                    if (force[i].size() == 1) {
                        ans[i] = force[i].get(0);
                        char f = ans[i];
                        int j = f == 'L' ? i - 1 : i + 1;
                        if (j >= 0 && j < n) {
                            int t = time[i];
                            if (time[j] == -1) {
                                q.offer(j);
                                time[j] = t + 1;
                                force[j].add(f);
                            } else if (time[j] == t + 1) {
                                force[j].add(f);
                            }
                        }
                    }
                }
                return new String(ans);
            }
        }
    }

    /**
     * 解法 2 · Force From Left & Right
     * Instead of checking neighbors for each domino individually, we can precompute how far each position is from the nearest pushing force. We make two passes: one from left to right tracking distance from the last 'R', and one from right to left tracking distance from the last 'L'. At each position, we compare these distances to determine which force dominates.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/push-dominoes.md
     */
    public static class Method2 {
        public static class Solution {
            public String pushDominoes(String dominoes) {
                int n = dominoes.length();
                int[] left = new int[n];
                int[] right = new int[n];
                char[] res = dominoes.toCharArray();

                // 给 force 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int force = Integer.MAX_VALUE;
                for (int i = 0; i < n; i++) {
                    if (dominoes.charAt(i) == 'R') {
                        force = 0;
                    } else if (dominoes.charAt(i) == 'L') {
                        force = Integer.MAX_VALUE;
                    } else {
                        force = force == Integer.MAX_VALUE ? Integer.MAX_VALUE : force + 1;
                    }
                    right[i] = force;
                }

                force = Integer.MAX_VALUE;
                for (int i = n - 1; i >= 0; i--) {
                    if (dominoes.charAt(i) == 'L') {
                        force = 0;
                    } else if (dominoes.charAt(i) == 'R') {
                        force = Integer.MAX_VALUE;
                    } else {
                        force = force == Integer.MAX_VALUE ? Integer.MAX_VALUE : force + 1;
                    }
                    left[i] = force;
                }

                for (int i = 0; i < n; i++) {
                    if (left[i] < right[i]) {
                        res[i] = 'L';
                    } else if (right[i] < left[i]) {
                        res[i] = 'R';
                    }
                }

                return new String(res);
            }
        }
    }

    /**
     * 解法 3 · 迭代推进 (贪心)
     * We can process the string in one pass by tracking whether we've seen an 'R' that might affect upcoming dominoes. As we iterate, we count consecutive dots and decide their fate when we hit an 'L' or 'R'. The key cases are: dots between 'R' and 'L' split in half, dots after 'R' all fall right, and dots before 'L' (with no prior 'R') all fall left.
     * 时间: O(n) 空间: O(n) for only the output string.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/push-dominoes.md
     */
    public static class Method3 {
        public static class Solution {
            public String pushDominoes(String dominoes) {
                StringBuilder res = new StringBuilder();
                int dots = 0;
                boolean R = false;

                for (char d : dominoes.toCharArray()) {
                    if (d == '.') {
                        dots++;
                    } else if (d == 'R') {
                        if (R) {
                            // Previous was 'R', and current is also 'R'.
                            // Append 'R' for all the dots between them.
                            res.append("R".repeat(dots + 1));
                        } else if (dots > 0) {
                            // Previous was not 'R'. The previous dots remain unchanged.
                            res.append(".".repeat(dots));
                        }
                        dots = 0;
                        R = true; // Current is 'R'.
                    } else {
                        if (R) {
                            // Append the previous 'R'.
                            res.append("R");
                            // 边界自测  令 dots 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                            if (dots > 0) {
                                // Half the dots are affected by the previous 'R'.
                                res.append("R".repeat(dots / 2));

                                // Add a '.' if there's an odd number of dots.
                                if (dots % 2 != 0) {
                                    res.append(".");
                                }

                                // Append half the dots as 'L'.
                                res.append("L".repeat(dots / 2));
                            }
                            // Append the current 'L'.
                            res.append("L");
                            R = false;
                            dots = 0;
                        } else {
                            // There is no 'R' on the left.
                            // Append 'L' for all the dots and the current 'L'.
                            res.append("L".repeat(dots + 1));
                            dots = 0;
                        }
                    }
                }

                if (R) {
                    // Trailing dots are affected by the last 'R'.
                    res.append("R".repeat(dots + 1));
                } else {
                    // Trailing dots remain unchanged as there is no previous 'R'.
                    res.append(".".repeat(dots));
                }

                return res.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(838, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":838,\"name\":\"pushDominoes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"RR.L\"],\"expected\":\"RR.L\"},{\"inputs\":[\".L.R...LR..L..\"],\"expected\":\"LL.RR.LLRRLL..\"}]}";
}
