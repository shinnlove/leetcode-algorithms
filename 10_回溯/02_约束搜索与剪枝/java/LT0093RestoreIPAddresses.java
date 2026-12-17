package com.shinnlove.springall.algorithm.leetcode.backtracking_10.constraints;
import java.util.Deque;
import java.util.ArrayList;
import java.util.List;
import java.util.ArrayDeque;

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
 * LeetCode 93 · 复原 IP 地址 / Restore IP Addresses · Medium
 * 配套笔记  ../LT_0093_回溯_复原_IP_地址.md
 * IP 段长度和值范围限制，注意前导零。
 * 手算样例 1（参数列表 → 参考结果）  ["25525511135"] → ["255.255.11.135","255.255.111.35"]
 * 自测  沿一个必然失败的分支走到返回处。下一个兄弟分支不应继承上一个分支的临时选择。
 * 10_回溯 / 02_约束搜索与剪枝 · 全局 #300
 * https://leetcode.cn/problems/restore-ip-addresses/
 * DFS、Iteration
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0093.Restore%20IP%20Addresses/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/restore-ip-addresses.md
 */
public class LT0093RestoreIPAddresses {
    public List<String> restoreIpAddresses(String s) {
        return new Method1.Solution().restoreIpAddresses(s);
    }

    public List<String> restoreIpAddressesV2(String s) {
        return new Method2.Solution().restoreIpAddresses(s);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 合法 IP 必须切成恰好四段，每段取值在 $0$– $255$ 且不能有前导零。 $n ≤ 20$，枚举三个切点在时间上可行，但前导零、越界、段数不足等边界分散在三重循环里，实现容易疏漏。 更自然的结构是回溯：从位置 $i$ 起尝试取 $1$– $3$ 位作为下一段，合法再继续往下切。段数恰为 $4$ 且字符串用尽才收入答案；段数已满或下标越界则停止。非法前缀尽早剪掉。 我们定义一个函数 $dfs(i)$，表示从字符串 $s$ 的第 $i$ 位开始，搜索能够组成的 IP 地址列表。 函数 $dfs(i)$ 的执行步骤如下： 如果 $i$ 大于等于字符串 $s$ 的长度，说明已经完成了四段 IP 地址的拼接，判断是否满足四段 IP 地址的要求，如果满足则将当前 $IP$ 加入答案。 如果 $i$ 小于字符串 $s$ 的长度，此时还需要拼接 $IP$ 地址的一段，此时需要确定这一段 $IP$ 地址的值。
     * 时间复杂度 O(3^4 n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0093.Restore%20IP%20Addresses/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int n;
            private String s;
            private List<String> ans = new ArrayList<>();
            private List<String> t = new ArrayList<>();

            public List<String> restoreIpAddresses(String s) {
                // 合法 IP 必须切成恰好四段，每段取值在 0– 255 且不能有前导零。 n \le 20，枚举三个切点在时间上可行，但前导零、越界、段数不足等边界分散在三重循环里，实现容易疏漏。 更自然的结构是回溯：从位置 i 起尝试取 1– 3 位作为下一段，合法再继续往下切。段数恰为 4 且字符串用尽才收入答案；段数已满或下标越界则停止。非法前缀尽早剪掉。
                n = s.length();
                this.s = s;
                dfs(0);
                return ans;
            }

            private void dfs(int i) {
                if (i >= n && t.size() == 4) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  ["255.255.11.135"] → ["255.255.11.135","255.255.111.35"]。
                    ans.add(String.join(".", t));
                    return;
                }
                if (i >= n || t.size() >= 4) {
                    return;
                }
                int x = 0;
                for (int j = i; j < Math.min(i + 3, n); ++j) {
                    x = x * 10 + s.charAt(j) - '0';
                    if (x > 255 || (s.charAt(i) == '0' && i != j)) {
                        break;
                    }
                    t.add(s.substring(i, j + 1));
                    dfs(j + 1);
                    t.remove(t.size() - 1);
                }
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * Since there are exactly four segments and each can have 1, 2, or 3 characters, we can enumerate all 81 combinations (3^4) of segment lengths directly. For each combination, we check if the total length matches the input string and whether each resulting segment is valid. This avoids recursion overhead while still exploring all possibilities.
     * 时间: O(m ^ n * n) 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/restore-ip-addresses.md
     */
    public static class Method2 {
        public static class Solution {
            public List<String> restoreIpAddresses(String s) {
                List<String> res = new ArrayList<>();
                if (s.length() > 12) return res;

                for (int seg1 = 1; seg1 < 4; seg1++) {
                    for (int seg2 = 1; seg2 < 4; seg2++) {
                        for (int seg3 = 1; seg3 < 4; seg3++) {
                            for (int seg4 = 1; seg4 < 4; seg4++) {
                                if (seg1 + seg2 + seg3 + seg4 != s.length()) continue;

                                // 样例 1 中，观察本行执行后 num1 的变化（节选）  "25" → "255" → "255" → "255"。
                                String num1 = s.substring(0, seg1);
                                String num2 = s.substring(seg1, seg1 + seg2);
                                String num3 = s.substring(seg1 + seg2, seg1 + seg2 + seg3);
                                String num4 = s.substring(seg1 + seg2 + seg3);

                                if (isValid(num1) && isValid(num2) && isValid(num3) && isValid(num4)) {
                                    res.add(num1 + "." + num2 + "." + num3 + "." + num4);
                                }
                            }
                        }
                    }
                }
                return res;
            }

            private boolean isValid(String num) {
                if (num.length() > 1 && num.charAt(0) == '0') return false;
                int value = Integer.parseInt(num);
                return value <= 255;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(93, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":93,\"name\":\"restoreIpAddresses\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"25525511135\"],\"expected\":[\"255.255.11.135\",\"255.255.111.35\"]},{\"inputs\":[\"0000\"],\"expected\":[\"0.0.0.0\"]},{\"inputs\":[\"101023\"],\"expected\":[\"1.0.10.23\",\"1.0.102.3\",\"10.1.0.23\",\"10.10.2.3\",\"101.0.2.3\"]}]}";
}
