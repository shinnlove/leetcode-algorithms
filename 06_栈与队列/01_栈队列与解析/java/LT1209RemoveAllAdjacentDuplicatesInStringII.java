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
 * LeetCode 1209 · 删除字符串中的所有相邻重复项 II / Remove All Adjacent Duplicates in String II · Medium
 * 配套笔记  ../LT_1209_栈与队列_删除字符串中的所有相邻重复项_II.md
 * 抵消阈值从二改为 K，栈节点附带计数。
 * 手算样例 1（参数列表 → 参考结果）  ["abcd",2] → "abcd"
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #328
 * https://leetcode.cn/problems/remove-all-adjacent-duplicates-in-string-ii/
 * 栈、双指针、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1209.Remove%20All%20Adjacent%20Duplicates%20in%20String%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-all-adjacent-duplicates-in-string-ii.md
 */
public class LT1209RemoveAllAdjacentDuplicatesInStringII {
    public String removeDuplicates(String s, int k) {
        return new Method1.Solution().removeDuplicates(s, k);
    }

    public String removeDuplicatesV2(String s, int k) {
        return new Method2.Solution().removeDuplicates(s, k);
    }

    public String removeDuplicatesV3(String s, int k) {
        return new Method3.Solution().removeDuplicates(s, k);
    }

    /**
     * 解法 1 · 栈
     * 反复扫描删除连续 $k$ 个相同字符， $n ≤ 10^5$ 时最坏会多次重扫。删除具有局部性：只有相邻的相同字符会合并，且删除后两侧可能再相遇。 栈按从左到右的顺序保存尚未消除的字符及其连续次数。当前字符与栈顶相同则累加；次数达到 $k$ 则整段弹出，相当于一次消除。 为此栈中存 $(\text{字符}, \text{次数})$，入栈时对 $k$ 取模以便刚好满 $k$ 时弹出。一遍扫描后栈内剩余即最终串。 我们可以遍历字符串 $s$，维护一个栈，栈中存储的是字符和该字符出现的次数。当遍历到字符 $c$ 时，如果栈顶元素的字符和 $c$ 相同，则将栈顶元素的次数加一，否则将字符 $c$ 和次数 $1$ 入栈。当栈顶元素的次数等于 $k$ 时，将栈顶元素出栈。 遍历完字符串 $s$ 后，栈中存储的就是最终结果。我们可以将栈中的元素依次弹出，拼接成字符串即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1209.Remove%20All%20Adjacent%20Duplicates%20in%20String%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String removeDuplicates(String s, int k) {
                // 反复扫描删除连续 k 个相同字符， n \le 10^5 时最坏会多次重扫。删除具有局部性：只有相邻的相同字符会合并，且删除后两侧可能再相遇。 栈按从左到右的顺序保存尚未消除的字符及其连续次数。当前字符与栈顶相同则累加；次数达到 k 则整段弹出，相当于一次消除。 为此栈中存 (字符, 次数)，入栈时对 k 取模以便刚好满 k 时弹出。一遍扫描后栈内剩余即最终串。
                Deque<int[]> stk = new ArrayDeque<>();
                for (int i = 0; i < s.length(); ++i) {
                    int j = s.charAt(i) - 'a';
                    if (!stk.isEmpty() && stk.peek()[0] == j) {
                        stk.peek()[1] = (stk.peek()[1] + 1) % k;
                        if (stk.peek()[1] == 0) {
                            stk.pop();
                        }
                    } else {
                        stk.push(new int[] {j, 1});
                    }
                }
                StringBuilder ans = new StringBuilder();
                for (int[] e : stk) {
                    char c = (char) (e[0] + 'a');
                    for (int i = 0; i < e[1]; ++i) {
                        ans.append(c);
                    }
                }
                ans.reverse();
                return ans.toString();
            }
        }
    }

    /**
     * 解法 2 · 双指针
     * This approach uses the input array itself as both the working space and the result, avoiding the need for a separate stack data structure. We use two pointers: `j` reads through the original string while `i` writes the result. A separate count array tracks consecutive occurrences at each write position. When we write a character, we check if it matches the previous written character to determine its count. If the count reac…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-all-adjacent-duplicates-in-string-ii.md
     */
    public static class Method2 {
        public static class Solution {
            public String removeDuplicates(String s, int k) {
                int i = 0, n = s.length();
                char[] str = s.toCharArray();
                int[] count = new int[n];
                for (int j = 0; j < n; j++) {
                    str[i] = str[j];
                    count[i] = 1;
                    if (i > 0 && str[i - 1] == str[j]) {
                        count[i] += count[i - 1];
                    }
                    if (count[i] == k) {
                        i -= k;
                    }
                    i++;
                }
                return new String(str, 0, i);
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * The most direct approach is to repeatedly scan the string looking for `k` consecutive identical characters. When found, we remove them and restart the scan from the beginning since the removal might create new groups of `k` adjacent duplicates. This process continues until a full scan completes without finding any group to remove. While straightforward, this approach is inefficient because each removal requires rescanning f…
     * 时间: O(\frac {n ^ 2}{k}) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/remove-all-adjacent-duplicates-in-string-ii.md
     */
    public static class Method3 {
        public static class Solution {
            public String removeDuplicates(String s, int k) {
                while (s.length() != 0) {
                    boolean flag = false;
                    char cur = s.charAt(0);
                    int cnt = 1;

                    for (int i = 1; i < s.length(); i++) {
                        if (cur != s.charAt(i)) {
                            cnt = 0;
                            // 样例 1 中，观察本行执行后 cur 的变化（节选）  b → c → d。
                            cur = s.charAt(i);
                        }
                        cnt++;
                        if (cnt == k) {
                            s = s.substring(0, i - cnt + 1) + s.substring(i + 1);
                            flag = true;
                            break;
                        }
                    }

                    if (!flag) {
                        break;
                    }
                }

                return s;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1209, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1209,\"name\":\"removeDuplicates\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abcd\",2],\"expected\":\"abcd\"},{\"inputs\":[\"deeedbbcccbdaa\",3],\"expected\":\"aa\"},{\"inputs\":[\"pbbcggttciiippooaais\",2],\"expected\":\"ps\"}]}";
}
