package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;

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
 * LeetCode 649 · Dota2 参议院 / Dota2 Senate · Medium
 * 配套笔记  ../LT_0649_栈与队列_Dota2_参议院.md
 * 两个队列比较当前回合的行动顺序。
 * 手算样例 1（参数列表 → 参考结果）  ["RD"] → "Radiant"
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #343
 * https://leetcode.cn/problems/dota2-senate/
 * 队列 + 模拟、贪心、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0649.Dota2%20Senate/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/dota2-senate.md
 */
public class LT0649Dota2Senate {
    public String predictPartyVictory(String senate) {
        return new Method1.Solution().predictPartyVictory(senate);
    }

    public String predictPartyVictoryV2(String senate) {
        return new Method2.Solution().predictPartyVictory(senate);
    }

    public String predictPartyVictoryV3(String senate) {
        return new Method3.Solution().predictPartyVictory(senate);
    }

    /**
     * 解法 1 · 队列 + 模拟
     * 参议员按顺序行使「禁止下一名对方」的权利，直到一方清空。直接在字符串里反复删人，最坏接近平方。 两队下标分别入队。队首较小者先手，把对方弹出，自己下标加 $n$ 回到队尾表示下一轮。一队空即胜。 我们创建两个队列 $qr$ 和 $qd$，分别记录天辉和夜魇阵营的参议员的下标。然后我们开始进行模拟，每一轮各从队首取出一位参议员，然后根据他的阵营进行不同的操作： - 如果天辉阵营的参议员编号小于夜魇阵营的参议员编号，那么该天辉阵营的参议员就可以将夜魇阵营的参议员票权永久取消，我们将天辉阵营的参议员的下标加 $n$ 后重新放回队尾，表示该参议员会参与下一轮的投票。 - 如果夜魇阵营的参议员编号小于天辉阵营的参议员编号，那么该夜魇阵营的参议员就可以将天辉阵营的参议员票权永久取消，我们将夜魇阵营的参议员的下标加 $n$ 后重新放回队尾，表示该参议员会参与下一轮的投票。 最后当队列中只剩一种阵营的参议员时，该阵营的参议员获胜。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为参议员的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0649.Dota2%20Senate/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String predictPartyVictory(String senate) {
                // 参议员按顺序行使「禁止下一名对方」的权利，直到一方清空。直接在字符串里反复删人，最坏接近平方。 两队下标分别入队。队首较小者先手，把对方弹出，自己下标加 n 回到队尾表示下一轮。一队空即胜。
                int n = senate.length();
                Deque<Integer> qr = new ArrayDeque<>();
                Deque<Integer> qd = new ArrayDeque<>();
                for (int i = 0; i < n; ++i) {
                    if (senate.charAt(i) == 'R') {
                        qr.offer(i);
                    } else {
                        qd.offer(i);
                    }
                }
                while (!qr.isEmpty() && !qd.isEmpty()) {
                    if (qr.peek() < qd.peek()) {
                        qr.offer(qr.peek() + n);
                    } else {
                        qd.offer(qd.peek() + n);
                    }
                    qr.poll();
                    qd.poll();
                }
                return qr.isEmpty() ? "Dire" : "Radiant";
            }
        }
    }

    /**
     * 解法 2 · 贪心
     * We can track pending bans using a single counter. When we encounter a Radiant senator (`R`), they either get banned by a waiting Dire (if `cnt < 0`) or they ban a future Dire senator. Similarly, Dire senators either get banned or ban future Radiant senators. The twist is that when a senator is banned, their surviving opponent is appended to the end to act again in future rounds.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/dota2-senate.md
     */
    public static class Method2 {
        public static class Solution {
            public String predictPartyVictory(String senate) {
                StringBuilder sb = new StringBuilder(senate);
                int cnt = 0, i = 0;

                // 边界自测  令 i 恰好等于 sb.length()，不会进入循环体。若改变比较符号，最小反例是什么？
                while (i < sb.length()) {
                    char c = sb.charAt(i);
                    if (c == 'R') {
                        if (cnt < 0) {
                            sb.append('D');
                        }
                        cnt++;
                    } else {
                        if (cnt > 0) {
                            sb.append('R');
                        }
                        cnt--;
                    }
                    i++;
                }

                return cnt > 0 ? "Radiant" : "Dire";
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * We can simulate the voting process directly. Each senator, when it's their turn, will ban the next opposing senator in the circular order. We keep iterating through the remaining senators until only one party remains. This approach mirrors the problem's rules exactly but requires repeatedly scanning the list to find and remove opponents.
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/dota2-senate.md
     */
    public static class Method3 {
        public static class Solution {
            public String predictPartyVictory(String senate) {
                List<Character> s = new ArrayList<>();
                for (char c : senate.toCharArray()) {
                    // 1. 样例 1 中，观察本行执行后 s 的变化（节选）  [R] → [R,D]。
                    s.add(c);
                }

                while (true) {
                    int i = 0;
                    // 2. 边界自测  令 i 恰好等于 s.size()，不会进入循环体。若改变比较符号，最小反例是什么？
                    while (i < s.size()) {
                        if (!s.contains('R')) {
                            return "Dire";
                        }
                        if (!s.contains('D')) {
                            return "Radiant";
                        }
                        if (s.get(i) == 'R') {
                            int j = (i + 1) % s.size();
                            while (s.get(j) == 'R') {
                                j = (j + 1) % s.size();
                            }
                            s.remove(j);
                            if (j < i) {
                                i--;
                            }
                        } else {
                            int j = (i + 1) % s.size();
                            while (s.get(j) == 'D') {
                                j = (j + 1) % s.size();
                            }
                            s.remove(j);
                            if (j < i) {
                                i--;
                            }
                        }
                        i++;
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(649, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":649,\"name\":\"predictPartyVictory\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"RD\"],\"expected\":\"Radiant\"},{\"inputs\":[\"RDD\"],\"expected\":\"Dire\"}]}";
}
