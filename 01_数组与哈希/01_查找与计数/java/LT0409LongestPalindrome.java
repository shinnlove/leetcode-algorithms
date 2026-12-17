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
 * LeetCode 409 · 最长回文串 / Longest Palindrome · Easy
 * 配套笔记  ../LT_0409_数组与哈希_最长回文串.md
 * 从字符计数构造最长回文长度。
 * 手算样例 1（参数列表 → 参考结果）  ["abccccdd"] → 7
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #392
 * https://leetcode.cn/problems/longest-palindrome/
 * 计数、位运算 + 计数、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0409.Longest%20Palindrome/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-palindrome.md
 */
public class LT0409LongestPalindrome {
    public int longestPalindrome(String s) {
        return new Method1.Solution().longestPalindrome(s);
    }

    public int longestPalindromeV2(String s) {
        return new Method2.Solution().longestPalindrome(s);
    }

    public int longestPalindromeV3(String s) {
        return new Method3.Solution().longestPalindrome(s);
    }

    /**
     * 解法 1 · 计数
     * 回文至多一个出现奇数次的字符，其余必须成对。不必枚举排列，只需看每个字符能贡献多少对。 统计频次后，每个次数 $v$ 取 $v//2× 2$ 累加；若总和仍小于 $|s|$，还可以再放一个字符到中心。 先取偶数对、再决定中心，保证长度最大且构造存在。 一个合法的回文字符串，最多存在一个出现奇数次数的字符，其余字符出现次数均为偶数。 因此，我们可以先遍历字符串 $s$，统计每个字符出现的次数，记录在数组或哈希表 $cnt$ 中。 然后，我们遍历 $cnt$，对于每个次数 $v$，将 $v$ 除以 2 取整，再乘以 2，累加到答案 $ans$ 中。 最后，如果答案小于字符串 $s$ 的长度，则将答案加一，返回 $ans$。
     * 时间复杂度 O(n + ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 为字符串 s 的长度，而 ／\Sigma／ 为字符集大小，在本题中 ／\Sigma／ = 128。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0409.Longest%20Palindrome/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestPalindrome(String s) {
                int[] cnt = new int[128];
                int n = s.length();
                for (int i = 0; i < n; ++i) {
                    // cnt 以 s.charAt(i) 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[s.charAt(i)];
                }
                int ans = 0;
                for (int v : cnt) {
                    ans += v / 2 * 2;
                }
                ans += ans < n ? 1 : 0;
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 位运算 + 计数
     * 方法一先完整计数再求和。也可以边扫边用异或标记每个字符的奇偶，并维护奇数种类数 $cnt$：答案为 $n-cnt+1$（留一个中心）或 $n$。 少一次对频次数组的二次遍历，空间仍是字符集大小。 我们可以使用一个数组或哈希表 $odd$ 记录字符串 $s$ 中每个字符是否出现奇数次，用一个整型变量 $cnt$ 记录出现奇数次的字符个数。 遍历字符串 $s$，对于每个字符 $c$，将 $odd[c]$ 取反，即 $0 \rightarrow 1$, $1 \rightarrow 0$。如果 $odd[c]$ 由 $0$ 变为 $1$，则 $cnt$ 加一；如果 $odd[c]$ 由 $1$ 变为 $0$，则 $cnt$ 减一。 最后，如果 $cnt$ 大于 $0$，答案为 $n - cnt + 1$，否则答案为 $n$。
     * 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 为字符串 s 的长度，而 ／\Sigma／ 为字符集大小，在本题中 ／\Sigma／ = 128。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0409.Longest%20Palindrome/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int longestPalindrome(String s) {
                int[] odd = new int[128];
                int n = s.length();
                int cnt = 0;
                for (int i = 0; i < n; ++i) {
                    odd[s.charAt(i)] ^= 1;
                    // 样例 1 中，观察本行执行后 cnt 的变化（节选）  1 → 2 → 3 → 2。
                    cnt += odd[s.charAt(i)] == 1 ? 1 : -1;
                }
                return cnt > 0 ? n - cnt + 1 : n;
            }
        }
    }

    /**
     * 解法 3 · 哈希集合
     * Instead of counting exact frequencies, we only need to know if a character has been seen an odd number of times. A set works perfectly: add a character when first seen, remove it when seen again (forming a pair). Each removal represents a pair. At the end, if the set is non-empty, we can use one character as the center.
     * 时间: O(n) 空间: O(m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-palindrome.md
     */
    public static class Method3 {
        public static class Solution {
            public int longestPalindrome(String s) {
                Set<Character> seen = new HashSet<>();
                int res = 0;

                for (char c : s.toCharArray()) {
                    if (seen.contains(c)) {
                        seen.remove(c);
                        // 1. 本轮对 res 的贡献是 2。手推时保留累加前后的两个值，检查是否多算了一次。
                        res += 2;
                    } else {
                        // 2. 样例 1 中，观察本行执行后 seen 的变化（节选）  [a] → [a,b] → [a,b,c] → [a,b,c]。
                        seen.add(c);
                    }
                }

                return seen.isEmpty() ? res : res + 1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(409, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":409,\"name\":\"longestPalindrome\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abccccdd\"],\"expected\":7},{\"inputs\":[\"a\"],\"expected\":1}]}";
}
