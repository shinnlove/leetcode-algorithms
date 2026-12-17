package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 1807 · 替换字符串中的括号内容 / Evaluate the Bracket Pairs of a String · Medium
 * 配套笔记  ../LT_1807_数组与哈希_替换字符串中的括号内容.md
 * 手算样例 1（参数列表 → 参考结果）  ["(name)is(age)yearsold",[["name","bob"],["age","two"]]] → "bobistwoyearsold"
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1939
 * https://leetcode.cn/problems/evaluate-the-bracket-pairs-of-a-string/
 * 哈希表 + 模拟、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1807.Evaluate%20the%20Bracket%20Pairs%20of%20a%20String/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/234/c/1807.md
 */
public class LT1807EvaluateTheBracketPairsOfAString {
    public String evaluate(String s, List<List<String>> knowledge) {
        return new Method1.Solution().evaluate(s, knowledge);
    }

    public String evaluateV2(String s, List<List<String>> knowledge) {
        return new Method2.Solution().evaluate(s, knowledge);
    }

    /**
     * 解法 1 · 哈希表 + 模拟
     * 括号对中的键需要替换为知识库中的值，缺失则改为 `'?'`。若对每个括号都线性扫描 $knowledge$，在串长与词条数均达 $10^5$ 时会超时。 先把 $knowledge$ 建成哈希表，再从左到右扫描 $s$：遇 `'('` 找到匹配的 `')'`，用键查询表并写入答案；其余字符原样追加。每个字符访问常数次，替换在期望 $O(1)$ 内完成。
     * 时间复杂度 O(n + m)，空间复杂度 O(L)。其中 n 和 m 分别为字符串 s 和列表 knowledge 的长度，而 L 为 knowledge 中所有字符串的长度之和。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1807.Evaluate%20the%20Bracket%20Pairs%20of%20a%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String evaluate(String s, List<List<String>> knowledge) {
                Map<String, String> d = new HashMap<>(knowledge.size());
                for (var e : knowledge) {
                    // 样例 1 中，观察本行执行后 d 的变化（节选）  {"name":"bob"} → {"name":"bob","age":"two"}。
                    d.put(e.get(0), e.get(1));
                }
                StringBuilder ans = new StringBuilder();
                for (int i = 0; i < s.length(); ++i) {
                    if (s.charAt(i) == '(') {
                        int j = s.indexOf(')', i + 1);
                        ans.append(d.getOrDefault(s.substring(i + 1, j), "?"));
                        i = j;
                    } else {
                        ans.append(s.charAt(i));
                    }
                }
                return ans.toString();
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 由于题目保证 $s$ 没有嵌套括号对，所以只需找到每对匹配的左右括号，把括号内的子串替换成 $knowledge$ 中的对应 $value$。 为了快速找到子串在 $knowledge$ 中的对应 $value$，我们可以先把 $knowledge$ 转化成一个哈希表。 为了找到每对匹配的左右括号，我们可以： - 遇到左括号时，用一个变量 $left$ 记录该左括号的下标。 - 遇到右括号 $s[i]$ 时，子串 $[left+1,i-1]$ 即为要替换的子串。替换后，把 $left$ 置为 $-1$，这样我们可以判断一个字母是否在括号中。 - 如果不是左右括号且 $left < 0$，那么当前字母不在括号中，直接添加到答案末尾。
     * 扫描字符串并用键表替换括号内容。期望时间 O(输入与输出的总字符数)，字典和结果缓冲线性空间。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/234/c/1807.md
     */
    public static class Method2 {
        public static class Solution {
            public String evaluate(String s, List<List<String>> knowledge) {
                HashMap<String, String> mp = HashMap.newHashMap(knowledge.size()); // 预分配空间
                for (List<String> kv : knowledge) {
                    // 样例 1 中，观察本行执行后 mp 的变化（节选）  {"name":"bob"} → {"name":"bob","age":"two"}。
                    mp.put(kv.get(0), kv.get(1));
                }

                StringBuilder ans = new StringBuilder();
                int n = s.length();
                int left = -1;
                for (int i = 0; i < n; i++) {
                    char ch = s.charAt(i);
                    if (ch == '(') {
                        left = i; // 记录左括号的位置
                    } else if (ch == ')') {
                        // 替换左右括号之间的子串
                        String t = s.substring(left + 1, i);
                        t = mp.getOrDefault(t, "?");
                        ans.append(t);
                        left = -1;
                    } else if (left < 0) { // ch 不在左右括号之间
                        ans.append(ch);
                    }
                }
                return ans.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1807, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1807,\"name\":\"evaluate\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"(name)is(age)yearsold\",[[\"name\",\"bob\"],[\"age\",\"two\"]]],\"expected\":\"bobistwoyearsold\"},{\"inputs\":[\"hi(name)\",[[\"a\",\"b\"]]],\"expected\":\"hi?\"},{\"inputs\":[\"(a)(a)(a)aaa\",[[\"a\",\"yes\"]]],\"expected\":\"yesyesyesaaa\"}]}";
}
