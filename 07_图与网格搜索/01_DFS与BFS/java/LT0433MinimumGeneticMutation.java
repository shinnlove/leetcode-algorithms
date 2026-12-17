package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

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
 * LeetCode 433 · 最小基因变化 / Minimum Genetic Mutation · Medium
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #254
 * https://leetcode.cn/problems/minimum-genetic-mutation/
 * BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0433.Minimum%20Genetic%20Mutation/README.md
 */
public class LT0433MinimumGeneticMutation {
    public int minMutation(String startGene, String endGene, String[] bank) {
        return new Method1.Solution().minMutation(startGene, endGene, bank);
    }

    /**
     * 解法 1 · BFS
     * 一次突变只改一个字符且必须落在基因库中，求最少步数。这是无权图最短路，深度搜索得不到最小步数。 从起始基因 BFS，每步扫描库中尚未访问、恰好相差一位的串。第一次到达终点的深度即为答案；队列空则不可达。 库规模很小，按差一位建边即可，不必枚举四个字母的每一位替换。访问集合避免重复入队。 我们定义一个队列 `q`，用于存储当前基因序列以及变化的次数，定义一个集合 `vis`，用于存储已经访问过的基因序列。初始时，将起始基因序列 `start` 加入队列 `q`，并将其加入集合 `vis`。 然后，我们不断从队列 `q` 中取出一个基因序列，如果该基因序列等于目标基因序列，则返回当前的变化次数。否则，我们遍历基因库 `bank`，计算当前基因序列与基因库中的基因序列的差异值，如果差异值为 $1$，且基因库中的基因序列没有被访问过，则将其加入队列 `q`，并将其加入集合 `vis`。 如果队列 `q` 为空，说明无法完成基因变化，返回 $-1$。
     * 时间复杂度 O(C × nm)，空间复杂度 O(nm)。其中 n 和 m 分别表示基因序列的长度和基因库的长度，而 C 表示基因序列的字符集大小，本题中 C = 4。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0433.Minimum%20Genetic%20Mutation/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minMutation(String startGene, String endGene, String[] bank) {
                // 一次突变只改一个字符且必须落在基因库中，求最少步数。这是无权图最短路，深度搜索得不到最小步数。 从起始基因 BFS，每步扫描库中尚未访问、恰好相差一位的串。第一次到达终点的深度即为答案；队列空则不可达。 库规模很小，按差一位建边即可，不必枚举四个字母的每一位替换。访问集合避免重复入队。
                Deque<String> q = new ArrayDeque<>();
                q.offer(startGene);
                Set<String> vis = new HashSet<>();
                vis.add(startGene);
                int depth = 0;
                while (!q.isEmpty()) {
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int m = q.size(); m > 0; --m) {
                        // 从队首取出待扩展状态；新发现的状态从队尾加入。
                        String gene = q.poll();
                        if (gene.equals(endGene)) {
                            return depth;
                        }
                        for (String next : bank) {
                            int c = 2;
                            for (int k = 0; k < 8 && c > 0; ++k) {
                                if (gene.charAt(k) != next.charAt(k)) {
                                    --c;
                                }
                            }
                            if (c > 0 && !vis.contains(next)) {
                                q.offer(next);
                                vis.add(next);
                            }
                        }
                    }
                    ++depth;
                }
                return -1;
            }
        }
    }


    /**
     * 解法 2 · 哈希集合、队列
     * 代码使用递归调用。 用队列保存当前待处理的节点或状态，出队后再扩展下一批。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_433.java
     */
    public static class Method2 {
        public static class Solution {
        /*
         * My completely original solution, BFS.
         */
        public int minMutation(String startGene, String endGene, String[] bank) {
            boolean found = false;
            for (String b : bank) {
                if (b.equals(endGene)) {
                    found = true;
                }
            }
            if (!found) {
                return -1;
            }
            Queue<String> q = new LinkedList<>();
            q.offer(startGene);
            int mutations = 0;
            Set<String> used = new HashSet<>();
            used.add(startGene);
            while (!q.isEmpty()) {
                int size = q.size();
                for (int i = 0; i < size; i++) {
                    // 从队首取出待扩展状态；新发现的状态从队尾加入。
                    String curr = q.poll();
                    if (curr.equals(endGene)) {
                        return mutations;
                    }
                    for (String candidate : bank) {
                        if (oneDiff(curr, candidate) && used.add(candidate)) {
                            q.offer(candidate);
                        }
                    }
                }
                mutations++;
            }
            return -1;
        }

        private boolean oneDiff(String word1, String word2) {
            int diffChars = 0;
            for (int i = 0; i < word1.length(); i++) {
                if (word1.charAt(i) != word2.charAt(i)) {
                    diffChars++;
                }
            }
            return diffChars == 1;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(433, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":433,\"name\":\"minMutation\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"AACCGGTT\",\"AACCGGTA\",[\"AACCGGTA\"]],\"expected\":1},{\"inputs\":[\"AACCGGTT\",\"AAACGGTA\",[\"AACCGGTA\",\"AACCGCTA\",\"AAACGGTA\"]],\"expected\":2}]}";
}
