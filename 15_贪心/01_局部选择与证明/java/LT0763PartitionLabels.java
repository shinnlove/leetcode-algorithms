package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 763 · 划分字母区间 / Partition Labels · Medium
 * 配套笔记  ../LT_0763_贪心_划分字母区间.md
 * 每个字符的最后位置决定当前分段最远边界。
 * 手算样例 1（参数列表 → 参考结果）  ["ababcbacadefegdehijhklij"] → [9,7,8]
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #207
 * https://leetcode.cn/problems/partition-labels/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0763.Partition%20Labels/README.md
 */
public class LT0763PartitionLabels {
    public List<Integer> partitionLabels(String s) {
        return new Method1.Solution().partitionLabels(s);
    }

    /**
     * 解法 1 · 贪心
     * 要把串切成尽量多的段，使每段字母不在其他段出现。长度 $500$，关键是每个字母的最后出现位置决定它必须被圈进哪一段。 从左扫描并维护当前段必须覆盖到的最右下标：每见到一个字母就用它的末次位置扩大右端。走到该右端才能安全切开。 先建 $last$，再一遍贪心切段，记下长度。时间 $O(n)$。 我们先用数组或哈希表 $last$ 记录字符串 $s$ 中每个字母最后一次出现的位置。 接下来我们使用贪心的方法，将字符串划分为尽可能多的片段。 从左到右遍历字符串 $s$，遍历的同时维护当前片段的开始下标 $j$ 和结束下标 $i$，初始均为 $0$。 对于每个访问到的字母 $c$，获取到最后一次出现的位置 $last[c]$。由于当前片段的结束下标一定不会小于 $last[c]$，因此令 $mx = max(mx, last[c])$。
     * 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 为字符串 s 的长度，而 ／\Sigma／ 为字符集的大小。本题中 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0763.Partition%20Labels/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> partitionLabels(String s) {
                // 要把串切成尽量多的段，使每段字母不在其他段出现。长度 500，关键是每个字母的最后出现位置决定它必须被圈进哪一段。 从左扫描并维护当前段必须覆盖到的最右下标：每见到一个字母就用它的末次位置扩大右端。走到该右端才能安全切开。 先建 last，再一遍贪心切段，记下长度。时间 O(n)。
                int[] last = new int[26];
                int n = s.length();
                for (int i = 0; i < n; ++i) {
                    last[s.charAt(i) - 'a'] = i;
                }
                List<Integer> ans = new ArrayList<>();
                int mx = 0, j = 0;
                for (int i = 0; i < n; ++i) {
                    // 1. mx 是滚动维护的历史最大值。新候选 last[s.charAt(i) - 'a'] 不能改进时保留原值。
                    mx = Math.max(mx, last[s.charAt(i) - 'a']);
                    if (mx == i) {
                        // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  [9] → [9,7] → [9,7,8]。
                        ans.add(i - j + 1);
                        j = i + 1;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_763.java
     */
    public static class Method2 {
        public static class Solution {
        /*
         * My completely original solution on 10/14/2021.
         *
         * Again, using a pen and paper to visualize how this works,
         * from the left to the right of the given string helps
         * sort out the algorithm greatly and clears up any ambiguities!
         */
        public List<Integer> partitionLabels(String s) {
            List<Integer> ans = new ArrayList<>();
            Map<Character, Integer> lastIndexMap = new HashMap<>();
            for (int i = 0; i < s.length(); i++) {
                // 1. 样例 1 中，观察本行执行后 lastIndexMap 的变化（节选）  {a:0} → {a:0,b:1} → {a:2,b:1} → {a:2,b:3}。
                lastIndexMap.put(s.charAt(i), i);
            }
            for (int i = 0; i < s.length(); i++) {
                int boundary = i;
                int start = i;
                do {
                    int lastIndex = lastIndexMap.get(s.charAt(i));
                    boundary = Math.max(lastIndex, boundary);
                    i++;
                } while (i < boundary);
                // 2. 边界自测  令 i 恰好等于 boundary，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (i > boundary) {
                    i--;
                }
                ans.add(boundary - start + 1);
            }
            return ans;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(763, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":763,\"name\":\"partitionLabels\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"ababcbacadefegdehijhklij\"],\"expected\":[9,7,8]},{\"inputs\":[\"eccbbbbdec\"],\"expected\":[10]}]}";
}
