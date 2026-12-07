package com.shinnlove.springall.algorithm.leetcode.advanced_22.ordered;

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
 * LeetCode 3666 · 使二进制字符串全为 1 的最少操作次数 / Minimum Operations to Equalize Binary String · Hard
 * 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1502
 * https://leetcode.cn/problems/minimum-operations-to-equalize-binary-string/
 * BFS + 有序集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3666.Minimum%20Operations%20to%20Equalize%20Binary%20String/README.md
 */
public class LT3666MinimumOperationsToEqualizeBinaryString {
    public int minOperations(String s, int k) {
        return new Method1.Solution().minOperations(s, k);
    }

    /**
     * 解法 1 · BFS + 有序集合
     * 一次翻转恰好 $k$ 个位置，目标是全 $1$。状态可用「当前 $0$ 的个数」表示，因为具体哪些位为 $0$ 不影响可翻转范围。 从 $cur$ 个 $0$ 出发，可翻 $x$ 个 $0$（其余翻 $1$），新的 $0$ 个数为 $cur+k-2x$，且 $x$ 落在 $[max(k-n+cur,0),min(cur,k)]$。到达的 $0$ 个数构成一段同奇偶区间。 按奇偶分两个有序集合存放尚未访问的计数。BFS 弹出 $cur$，把 $[l,r]$ 内同奇偶的值全部入队并删除。到达 $0$ 的层数即为最少操作；集合空则无解。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 O(n) 是 BFS 过程中可能访问的状态数量，而 O(log n) 是在有序集合中插入和删除元素的时间复杂度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3666.Minimum%20Operations%20to%20Equalize%20Binary%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minOperations(String s, int k) {
                int n = s.length();

                TreeSet<Integer>[] ts = new TreeSet[2];
                Arrays.setAll(ts, i -> new TreeSet<>());

                for (int i = 0; i <= n; i++) {
                    ts[i % 2].add(i);
                }

                int cnt0 = 0;
                for (char c : s.toCharArray()) {
                    if (c == '0') {
                        cnt0++;
                    }
                }

                ts[cnt0 % 2].remove(cnt0);

                Deque<Integer> q = new ArrayDeque<>();
                q.offer(cnt0);

                int ans = 0;
                while (!q.isEmpty()) {
                    for (int size = q.size(); size > 0; --size) {
                        // 从队首取出待扩展状态；新发现的状态从队尾加入。
                        int cur = q.poll();
                        if (cur == 0) {
                            return ans;
                        }

                        int l = cur + k - 2 * Math.min(cur, k);
                        int r = cur + k - 2 * Math.max(k - n + cur, 0);

                        TreeSet<Integer> t = ts[l % 2];

                        Integer next = t.ceiling(l);
                        while (next != null && next <= r) {
                            q.offer(next);
                            t.remove(next);
                            next = t.ceiling(l);
                        }
                    }
                    ans++;
                }

                return -1;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return best == Long.MAX_VALUE ? -1 : (int) best` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3601_3700/s3666_minimum_operations_to_equalize_binary_string/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int minOperations(String s, int k) {
                int n = s.length();
                int cnt0 = 0;
                for (char c : s.toCharArray()) {
                    if (c == '0') {
                        cnt0++;
                    }
                }
                if (cnt0 == 0) {
                    return 0;
                }
                if (k == n) {
                    return cnt0 == n ? 1 : -1;
                }
                int kP = k & 1;
                int needP = cnt0 & 1;
                long best = Long.MAX_VALUE;
                for (int p = 0; p <= 1; p++) {
                    if ((p * kP) % 2 != needP) {
                        continue;
                    }
                    long mismatch = (p == 0) ? cnt0 : (n - cnt0);
                    long b1 = (cnt0 + k - 1L) / k;
                    long b2;
                    b2 = (mismatch + (n - k) - 1L) / (n - k);
                    long lb = Math.max(b1, b2);
                    if (lb < 1) {
                        lb = 1;
                    }
                    if ((lb & 1) != p) {
                        lb++;
                    }
                    if (lb < best) {
                        best = lb;
                    }
                }
                return best == Long.MAX_VALUE ? -1 : (int) best;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3666, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3666,\"name\":\"minOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"110\",1],\"expected\":1},{\"inputs\":[\"0101\",3],\"expected\":2},{\"inputs\":[\"101\",2],\"expected\":-1}]}";
}
