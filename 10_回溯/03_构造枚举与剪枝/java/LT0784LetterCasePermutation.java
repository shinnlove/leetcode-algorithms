package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 784 · 字母大小写全排列 / Letter Case Permutation · Medium
 * 配套笔记  ../LT_0784_回溯_字母大小写全排列.md
 * 只对字母分出大小写分支。
 * 手算样例 1（参数列表 → 参考结果）  ["a1b2"] → ["a1b2","a1B2","A1b2","A1B2"]
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #488
 * https://leetcode.cn/problems/letter-case-permutation/
 * DFS、二进制枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0784.Letter%20Case%20Permutation/README.md
 */
public class LT0784LetterCasePermutation {
    public List<String> letterCasePermutation(String s) {
        return new Method1.Solution().letterCasePermutation(s);
    }

    public List<String> letterCasePermutationV2(String s) {
        return new Method2.Solution().letterCasePermutation(s);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 每个字母可改大小写，数字不动，输出全部串。长度短，回溯即可。 走到字母时先保持原样继续，再异或 $32$ 翻转大小写走第二支；数字只有一支。到达末尾收集。 由于 $s$ 中的每个字母都可以转换为大写或小写，因此可以使用 DFS 深度优先搜索的方法，枚举所有可能的情况。 具体地，从左到右遍历字符串 $s$，对于遍历到的每个字母，可以选择将其转变为大写或小写，然后继续遍历后面的字母。当遍历到字符串的末尾时，得到一个转换方案，将该方案加入答案即可。 转变大小写的方法可以使用位运算实现。对于一个字母，小写形式与大写形式的 ASCII 码之差为 $32$，因此，我们可以通过将该字母的 ASCII 码与 $32$ 进行异或运算来实现大小写转换。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
     * 时间复杂度 O(n 2^n)。其中 n 是字符串 s 的长度。对于每个字母，我们可以选择将其转换为大写或小写，因此一共有 2^n 种转换方案。对于每种转换方案，我们需要 O(n) 的时间生成一个新的字符串。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0784.Letter%20Case%20Permutation/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<String> ans = new ArrayList<>();
            private char[] t;

            public List<String> letterCasePermutation(String s) {
                // 每个字母可改大小写，数字不动，输出全部串。长度短，回溯即可。 走到字母时先保持原样继续，再异或 32 翻转大小写走第二支；数字只有一支。到达末尾收集。
                t = s.toCharArray();
                dfs(0);
                return ans;
            }

            private void dfs(int i) {
                if (i >= t.length) {
                    ans.add(new String(t));
                    return;
                }
                dfs(i + 1);
                if (Character.isLetter(t[i])) {
                    t[i] ^= 32;
                    dfs(i + 1);
                }
            }
        }
    }

    /**
     * 解法 2 · 二进制枚举
     * 回溯按位置展开。字母个数为 $n$ 时方案恰为 $2^n$，可用一个整数的比特表示第 $j$ 个字母用小写还是大写。 枚举 $0..2^n-1$，按位决定每个字母的大小写，数字原样抄写。 对于一个字母，我们可以将其转换为大写或小写，因此对于每个字母，我们可以使用一个二进制位表示其转换的方案，其中 $1$ 表示小写，而 $0$ 表示大写。 我们先统计字符串 $s$ 中字母的个数，记为 $n$，那么一共有 $2^n$ 种转换方案，我们可以使用二进制数的每一位表示每个字母的转换方案，从 $0$ 到 $2^n-1$ 进行枚举。 具体地，我们可以使用一个变量 $i$ 表示当前枚举到的二进制数，其中 $i$ 的第 $j$ 位表示第 $j$ 个字母的转换方案。即 $i$ 的第 $j$ 位为 $1$ 表示第 $j$ 个字母转换为小写，而 $i$ 的第 $j$ 位为 $0$ 表示第 $j$ 个字母转换为大写。
     * 时间复杂度 O(n 2^n)。其中 n 是字符串 s 的长度。对于每个字母，我们可以选择将其转换为大写或小写，因此一共有 2^n 种转换方案。对于每种转换方案，我们需要 O(n) 的时间生成一个新的字符串。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0784.Letter%20Case%20Permutation/README.md
     */
    public static class Method2 {
        public static class Solution {
            public List<String> letterCasePermutation(String s) {
                // 回溯按位置展开。字母个数为 n 时方案恰为 2^n，可用一个整数的比特表示第 j 个字母用小写还是大写。 枚举 0..2^n-1，按位决定每个字母的大小写，数字原样抄写。
                int n = 0;
                for (int i = 0; i < s.length(); ++i) {
                    if (s.charAt(i) >= 'A') {
                        ++n;
                    }
                }
                List<String> ans = new ArrayList<>();
                for (int i = 0; i < 1 << n; ++i) {
                    int j = 0;
                    StringBuilder t = new StringBuilder();
                    for (int k = 0; k < s.length(); ++k) {
                        char x = s.charAt(k);
                        if (x >= 'A') {
                            x = ((i >> j) & 1) == 1 ? Character.toLowerCase(x) : Character.toUpperCase(x);
                            ++j;
                        }
                        t.append(x);
                    }
                    ans.add(t.toString());
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 逐项维护状态
     * 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0701_0800/s0784_letter_case_permutation/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private List<String> ans = new ArrayList<>();

            public List<String> letterCasePermutation(String s) {
                helper(s, 0, "");
                return ans;
            }

            public void helper(String s, int curr, String temp) {
                if (curr == s.length()) {
                    ans.add(temp);
                    return;
                }
                if (Character.isDigit(s.charAt(curr))) {
                    helper(s, curr + 1, temp + s.charAt(curr));
                } else {
                    if (Character.isLowerCase(s.charAt(curr))) {
                        helper(s, curr + 1, temp + s.charAt(curr));
                        helper(s, curr + 1, temp + (s.substring(curr, curr + 1)).toUpperCase());
                    } else {
                        helper(s, curr + 1, temp + s.charAt(curr));
                        helper(s, curr + 1, temp + (s.substring(curr, curr + 1)).toLowerCase());
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(784, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":784,\"name\":\"letterCasePermutation\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"a1b2\"],\"expected\":[\"a1b2\",\"a1B2\",\"A1b2\",\"A1B2\"]},{\"inputs\":[\"3z4\"],\"expected\":[\"3z4\",\"3Z4\"]}]}";
}
