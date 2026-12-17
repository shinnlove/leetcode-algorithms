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
 * LeetCode 1111 · 有效括号的嵌套深度 / Maximum Nesting Depth of Two Valid Parentheses Strings · Medium
 * 配套笔记  ../LT_1111_栈与队列_有效括号的嵌套深度.md
 * 手算样例 1（参数列表 → 参考结果）  ["(()())"] → [0,1,1,1,1,0]
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #936
 * https://leetcode.cn/problems/maximum-nesting-depth-of-two-valid-parentheses-strings/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1111.Maximum%20Nesting%20Depth%20of%20Two%20Valid%20Parentheses%20Strings/README.md
 */
public class LT1111MaximumNestingDepthOfTwoValidParenthesesStrings {
    public int[] maxDepthAfterSplit(String seq) {
        return new Method1.Solution().maxDepthAfterSplit(seq);
    }

    /**
     * 解法 1 · 贪心
     * 每个括号都要指定组别，再检查两组是否都合法。 $n ≤ 10^4$，把每个位置的组别枚举一遍并不现实。改成贪心也可以：左括号分给当前较浅的一组，右括号跟回同一组。这样做是对的，但扫描时要同时记下两组的深度。 深度是沿嵌套一层层加上去的。一条深度为 $d$ 的链有 $d$ 层，分给两组之后，其中一组至少分到 $⌈ d/2 ⌉$ 层。把相邻层交错开，两组的深度就分别是 $⌈ d/2 ⌉$ 和 $⌊ d/2 ⌋$。 组号取层号的奇偶就够了，只留一个平衡度 $x$。左括号落在即将进入的那一层，要看加深之前的 $x$；右括号得跟着配对的左括号走，要看回退之后的 $x$。同一对括号读到的奇偶相同，拆出来的两个子序列仍然合法。 我们用变量 $x$ 记录当前的平衡度，也就是尚未匹配的左括号个数，它同时也是当前位置的嵌套深度。 从左到右扫描 $seq$。遇到左括号，先把 $x$ 的奇偶写入答案，偶数为 $0$、奇数为 $1$，然后 $x$ 加一。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 seq 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1111.Maximum%20Nesting%20Depth%20of%20Two%20Valid%20Parentheses%20Strings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] maxDepthAfterSplit(String seq) {
                // 每个括号都要指定组别，再检查两组是否都合法。 n \le 10^4，把每个位置的组别枚举一遍并不现实。改成贪心也可以：左括号分给当前较浅的一组，右括号跟回同一组。这样做是对的，但扫描时要同时记下两组的深度。 深度是沿嵌套一层层加上去的。一条深度为 d 的链有 d 层，分给两组之后，其中一组至少分到 \lceil d/2 \rceil 层。把相邻层交错开，两组的深度就分别是 \lceil d/2 \rceil 和 \lfloor d/2 \rfloor。 组号取层号的奇偶就够了，只留一个平衡度 x。左括号落在即将进入的那一层，要看加深之前的 x；右括号得跟着配对的左括号走，要看回退之后的 x。
                int n = seq.length();
                int[] ans = new int[n];
                for (int i = 0, x = 0; i < n; ++i) {
                    if (seq.charAt(i) == '(') {
                        ans[i] = x++ & 1;
                    } else {
                        ans[i] = --x & 1;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1111, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1111,\"name\":\"maxDepthAfterSplit\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"(()())\"],\"expected\":[0,1,1,1,1,0]},{\"inputs\":[\"()(())()\"],\"expected\":[0,0,0,1,1,0,1,1]}]}";
}
