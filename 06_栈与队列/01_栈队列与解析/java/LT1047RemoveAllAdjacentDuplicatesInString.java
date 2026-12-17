package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;
import java.util.Deque;
import java.util.LinkedList;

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
 * LeetCode 1047 · 删除字符串中的所有相邻重复项 / Remove All Adjacent Duplicates In String · Easy
 * 配套笔记  ../LT_1047_栈与队列_删除字符串中的所有相邻重复项.md
 * 相邻相同字符两两抵消。
 * 手算样例 1（参数列表 → 参考结果）  ["abbaca"] → "ca"
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #345
 * https://leetcode.cn/problems/remove-all-adjacent-duplicates-in-string/
 * 栈、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1047.Remove%20All%20Adjacent%20Duplicates%20In%20String/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/137/b/1047.md
 */
public class LT1047RemoveAllAdjacentDuplicatesInString {
    public String removeDuplicates(String s) {
        return new Method1.Solution().removeDuplicates(s);
    }

    public String removeDuplicatesV2(String s) {
        return new Method2.Solution().removeDuplicates(s);
    }

    /**
     * 解法 1 · 栈
     * 反复扫描删除相邻相等对， $n≤ 10^5$ 时可能多次重扫。一次删除后新的相邻对应立即可见，适合用栈维护「当前压缩结果」。 读入字符若与栈顶相同则弹出（消掉这一对），否则入栈。 扫完后栈中剩余字符即为消除完毕的串。 遍历字符串 `s` 中的每个字符 `c`，若栈为空或者栈顶值不等于字符 `c`，将 `c` 入栈，否则栈顶元素出栈。 最后返回栈中元素所组成的字符串。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1047.Remove%20All%20Adjacent%20Duplicates%20In%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String removeDuplicates(String s) {
                StringBuilder sb = new StringBuilder();
                for (char c : s.toCharArray()) {
                    if (sb.length() > 0 && sb.charAt(sb.length() - 1) == c) {
                        sb.deleteCharAt(sb.length() - 1);
                    } else {
                        sb.append(c);
                    }
                }
                return sb.toString();
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 思考：消除顺序是否影响最终结果？如果不影响，那么可以从左到右消除。 情况一：不重叠的相邻重复项。 设 $s = … a_1a_2… b_1b_2…$ 其中 $a_1=a_2$ 且 $b_1=b_2$。$(a_1,a_2)$ 和 $(b_1,b_2)$ 谁先谁后消除，产生的新字符串是完全一致的。 情况二：重叠的相邻重复项。 设 $s = … a_1a_2a_3…$ 其中 $a_1=a_2=a_3$。如果先消除 $(a_1,a_2)$，则剩下 $a_3$；如果先消除 $(a_2,a_3)$，则剩下 $a_1$。由于 $a_1=a_3$，所以两种消除方式产生的新字符串是完全一致的。 所以不同的消除顺序不影响最终结果，我们可以从左到右消除。 思考：如何知道左侧最近未被消除的字母？ 以 $s = abbaca$ 为例。先消除 $bb$，得到 $a\_\_aca$。
     * 时间复杂度：O(n)，其中 n 是 s 的长度。 空间复杂度：O(n) 或 O(1)。原地做法见 C 语言写法二。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/137/b/1047.md
     */
    public static class Method2 {
        public static class Solution {
            public String removeDuplicates(String s) {
                char[] st = new char[s.length()]; // 用数组模拟栈
                int size = 0;
                for (char ch : s.toCharArray()) {
                    if (size > 0 && st[size - 1] == ch) {
                        // 样例 1 中，观察本行执行后 size 的变化（节选）  1 → 0。
                        size--;
                    } else {
                        st[size++] = ch;
                    }
                }
                return new String(st, 0, size);
            }
        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1047.java
     */
    public static class Method3 {
        public static class Solution {
        public String removeDuplicates(String S) {
            StringBuilder sb = new StringBuilder(S);
            for (int i = 0; i < S.length() - 1; i++) {
                if (S.charAt(i) == S.charAt(i + 1)) {
                    return removeDuplicates(S.substring(0, i) + S.substring(i + 2));
                }
            }
            return sb.toString();
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1047, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1047,\"name\":\"removeDuplicates\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abbaca\"],\"expected\":\"ca\"},{\"inputs\":[\"azxxzy\"],\"expected\":\"ay\"}]}";
}
