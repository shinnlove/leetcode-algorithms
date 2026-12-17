package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 125 · 验证回文串 / Valid Palindrome · Easy
 * 配套笔记  ../LT_0125_双指针_验证回文串.md
 * 跳过非字母数字并忽略大小写。
 * 手算样例 1（参数列表 → 参考结果）  ["A man, a plan, a canal: Panama"] → true
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #58
 * https://leetcode.cn/problems/valid-palindrome/
 * 双指针、过滤并反转后整体比较、用显式栈比较过滤后的前后半段
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0125.Valid%20Palindrome/README.md
 * 本版依据题面独立实现
 */
public class LT0125ValidPalindrome {
    public boolean isPalindrome(String s) {
        return new Method1.Solution().isPalindrome(s);
    }

    public boolean isPalindromeV2(String s) {
        return new Method2.Solution().isPalindrome(s);
    }

    public boolean isPalindromeV3(String s) {
        return new Method3.Solution().isPalindrome(s);
    }

    /**
     * 解法 1 · 双指针
     * 判断忽略大小写与非字母数字后的串是否回文。先筛出合法字符再反转比较， $n ≤ 2× 10^5$ 时间可以，但要额外 $O(n)$ 空间。 回文只需对称位置相等。两端指针同时向中间走：遇到非法字符就跳过，合法字符则忽略大小写比较。一次扫描、常数空间即可。 我们用双指针 $i$ 和 $j$ 分别指向字符串 $s$ 的两端，接下来循环以下过程，直至 $i ≥ j$： 1. 如果 $s[i]$ 不是字母或数字，指针 $i$ 右移一位，继续下一次循环； 1. 如果 $s[j]$ 不是字母或数字，指针 $j$ 左移一位，继续下一次循环； 1. 如果 $s[i]$ 和 $s[j]$ 的小写形式不相等，返回 `false`； 1. 否则，指针 $i$ 右移一位，指针 $j$ 左移一位，继续下一次循环。 循环结束，返回 `true`。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0125.Valid%20Palindrome/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isPalindrome(String s) {
                // j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int i = 0, j = s.length() - 1;
                while (i < j) {
                    if (!Character.isLetterOrDigit(s.charAt(i))) {
                        ++i;
                    } else if (!Character.isLetterOrDigit(s.charAt(j))) {
                        --j;
                    } else if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j))) {
                        return false;
                    } else {
                        ++i;
                        --j;
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 过滤并反转后整体比较
     * 一次过滤出字母数字并折叠为小写。对照反序列，保留中间字符串便于调试。
     * 时间 O(n)，辅助 O(n)。
     * 本版依据题面独立实现
     */
    public static class Method2 {
        public static class Solution {
            public boolean isPalindrome(String s){
                StringBuilder clean=new StringBuilder();
                for(char c:s.toCharArray())if(Character.isLetterOrDigit(c))clean.append(Character.toLowerCase(c));
                String forward=clean.toString();return forward.contentEquals(clean.reverse());
            }
        }
    }

    /**
     * 解法 3 · 用显式栈比较过滤后的前后半段
     * 先统计有效字符数，再顺序扫描。前半段入栈，奇数长度跳过正中间的有效字符，后半段逐个与栈顶核对。
     * 时间 O(n)，辅助 O(n)。
     * 本版依据题面独立实现
     */
    public static class Method3 {
        public static class Solution {
            public boolean isPalindrome(String s){
                int n=0;for(char c:s.toCharArray())if(Character.isLetterOrDigit(c))n++;
                Deque<Character> left=new ArrayDeque<>();int i=0;
                for(char a:s.toCharArray()){if(!Character.isLetterOrDigit(a))continue;char c=Character.toLowerCase(a);
                    if(i<n/2)left.push(c);else if(i>=(n+1)/2 && left.pop()!=c)return false;i++;}
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(125, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":125,\"name\":\"isPalindrome\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"A man, a plan, a canal: Panama\"],\"expected\":true},{\"inputs\":[\"race a car\"],\"expected\":false},{\"inputs\":[\" \"],\"expected\":true},{\"inputs\":[\".,\"],\"expected\":true},{\"inputs\":[\"0P\"],\"expected\":false}]}";
}
