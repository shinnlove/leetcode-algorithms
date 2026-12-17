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
 * LeetCode 32 · 最长有效括号 / Longest Valid Parentheses · Hard
 * 配套笔记  ../LT_0032_栈与队列_最长有效括号.md
 * 求最长合法连续段，需要边界下标。
 * 手算样例 1（参数列表 → 参考结果）  ["(()"] → 2
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #104
 * https://leetcode.cn/problems/longest-valid-parentheses/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0032.Longest%20Valid%20Parentheses/README.md
 */
public class LT0032LongestValidParentheses {
    public int longestValidParentheses(String s) {
        return new Method1.Solution().longestValidParentheses(s);
    }

    /**
     * 解法 1 · 动态规划
     * 枚举每个子串再用栈判定是否有效，时间复杂度为 $O(n^2)$ 乃至 $O(n^3)$。 $n ≤ 3 × 10^4$，无法通过。 大量子串互相重叠：以某一位置结尾的最长有效括号，可以由更短的有效段拼接得到。因此可以按结尾位置递推。 有效括号串只能以右括号结尾。若 $s[i-1]$ 与前一位配成一对，长度即为再往前那段加上 $2$；若前一位也是右括号，则先跨过已经配好的一段，再判断这段之前是否还能配上一个左括号。我们可以定义 $f[i]$ 为以 $s[i-1]$ 结尾的最长有效长度，按上述两种配对方式转移，答案取 $max f[i]$。 我们定义 $f[i]$ 表示以 $s[i-1]$ 结尾的最长有效括号的长度，那么答案就是 $max\limits_{i=1}^n f[i]$。 - 如果 $s[i-1]$ 是左括号，那么以 $s[i-1]$ 结尾的最长有效括号的长度一定为 $0$，因此 $f[i] = 0$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0032.Longest%20Valid%20Parentheses/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestValidParentheses(String s) {
                // 枚举每个子串再用栈判定是否有效，时间复杂度为 O(n^2) 乃至 O(n^3)。 n \le 3 \times 10^4，无法通过。 大量子串互相重叠：以某一位置结尾的最长有效括号，可以由更短的有效段拼接得到。因此可以按结尾位置递推。 有效括号串只能以右括号结尾。若 s[i-1] 与前一位配成一对，长度即为再往前那段加上 2；若前一位也是右括号，则先跨过已经配好的一段，再判断这段之前是否还能配上一个左括号。我们可以定义 f[i] 为以 s[i-1] 结尾的最长有效长度，按上述两种配对方式转移，答案取 \max f[i]。
                int n = s.length();
                int[] f = new int[n + 1];
                int ans = 0;
                for (int i = 2; i <= n; ++i) {
                    if (s.charAt(i - 1) == ')') {
                        if (s.charAt(i - 2) == '(') {
                            f[i] = f[i - 2] + 2;
                        } else {
                            int j = i - f[i - 1] - 1;
                            if (j > 0 && s.charAt(j - 1) == '(') {
                                f[i] = f[i - 1] + 2 + f[j - 1];
                            }
                        }
                        // ans 是滚动维护的历史最大值。新候选 f[i] 不能改进时保留原值。
                        ans = Math.max(ans, f[i]);
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 双端队列、显式栈实现
     * - 时间复杂度：$O(n)$，其中 $n$ 是 $s$ 的长度。 - 空间复杂度：$O(n)$。 既然栈中保存的是未配对的下标，那么从栈顶加一的位置到 $i$，就是已配对的连续括号，长度为 $i$ 减去栈顶，更新答案的最大值。 特殊情况： 1. 例如 $s = )()$，其中 $s[0]$ 是永远无法配对的右括号。把这种括号的下标入栈，从而保证「栈顶加一」是有效括号的左端点。 2. 如果栈为空呢？此时有效括号的左端点是 $0$。我们可以在一开始，往栈中添加一个 $-1$，这样可以兼容「栈顶加一」是有效括号的左端点，从而简化代码逻辑。
     * ## 优化：O(1) 空间复杂度
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/problems/32.md
     */
    public static class Method2 {
        public static class Solution {
            public int longestValidParentheses(String s) {
                // ArrayDeque 比较慢，更快的写法见【Java 数组】
                Deque<Integer> st = new ArrayDeque<>(); // 未配对括号的下标
                st.push(-1); // 栈底元素表示永远无法配对的括号下标
                int ans = 0;

                for (int i = 0; i < s.length(); i++) {
                    if (s.charAt(i) == '(') {
                        st.push(i); // 保存左括号的下标
                    } else if (st.size() > 1) {
                        st.pop(); // 右括号与栈顶的左括号配对
                        ans = Math.max(ans, i - st.peek()); // 从 st.peek()+1 到 i 都已配对，长为 i - st.peek()
                    } else { // s[i] 是永远无法配对的右括号
                        st.pop();
                        st.push(i); // 替换栈底
                    }
                }

                return ans;
            }
        }
    }


    /**
     * 解法 3 · 双端队列实现
     * 可以从消消乐的角度理解，每次消除一对相邻的左括号和右括号，不断消除，如果最终变成空串，则（消除之前）是有效括号。 比如 $(),\ ()(),\ (()),\ (())()$ 等等，都可以通过消除，变成空串。 1. 某些左括号没有对应的右括号。例如 $(()$，缺失了一个右括号。 2. 某些右括号没有对应的左括号。例如 $())$，缺失了一个左括号。 从左到右遍历字符串 $s$，对于右括号，找左侧最近的未配对的左括号，然后把这对括号都标记为「已配对」。 为了方便找到左侧最近的未配对的左括号，我们可以用一个栈保存遍历过的左括号的下标： - 遇到左括号，把其下标入栈。 - 遇到右括号，且栈非空，那么右括号与栈顶左括号匹配，弹出栈顶。这样遍历到下一个右括号时，栈顶总是最近的未配对的左括号的下标。
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/problems/32.md
     */
    public static class Method3 {
        public static class Solution {
            public int longestValidParentheses(String s) {
                int n = s.length();
                boolean[] isValid = new boolean[n];
                // ArrayDeque 比较慢，更快的写法见【Java 数组】
                Deque<Integer> st = new ArrayDeque<>(); // 未配对的左括号的下标

                // 标记哪些括号是配对的
                for (int i = 0; i < n; i++) {
                    if (s.charAt(i) == '(') {
                        st.push(i); // 保存左括号的下标
                    } else if (!st.isEmpty()) { // 右括号与栈顶的左括号配对
                        isValid[i] = isValid[st.pop()] = true;
                    }
                }

                // 计算 isValid 中的最长连续 true
                int ans = 0;
                int cnt = 0;
                for (boolean b : isValid) {
                    if (b) {
                        cnt++; // 连续 true 的个数
                        // ans 是滚动维护的历史最大值。新候选 cnt 不能改进时保留原值。
                        ans = Math.max(ans, cnt);
                    } else {
                        cnt = 0; // 重置计数器
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(32, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":32,\"name\":\"longestValidParentheses\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"(()\"],\"expected\":2},{\"inputs\":[\")()())\"],\"expected\":4},{\"inputs\":[\"\"],\"expected\":0}]}";
}
