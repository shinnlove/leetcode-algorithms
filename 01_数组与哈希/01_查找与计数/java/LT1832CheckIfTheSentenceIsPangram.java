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
 * LeetCode 1832 · 判断句子是否为全字母句 / Check if the Sentence Is Pangram · Easy
 * 配套笔记  ../LT_1832_数组与哈希_判断句子是否为全字母句.md
 * 手算样例 1（参数列表 → 参考结果）  ["thequickbrownfoxjumpsoverthelazydog"] → true
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #702
 * https://leetcode.cn/problems/check-if-the-sentence-is-pangram/
 * 数组或哈希表、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1832.Check%20if%20the%20Sentence%20Is%20Pangram/README.md
 */
public class LT1832CheckIfTheSentenceIsPangram {
    public boolean checkIfPangram(String sentence) {
        return new Method1.Solution().checkIfPangram(sentence);
    }

    public boolean checkIfPangramV2(String sentence) {
        return new Method2.Solution().checkIfPangram(sentence);
    }

    /**
     * 解法 1 · 数组或哈希表
     * 判断句子是否包含全部 $26$ 个小写字母。线性扫描即可，关键是如何记录出现过的字母。 把字符放入集合，最后看大小是否为 $26$。集合去重后长度恰好对应字母种类。 遍历字符串 `sentence`，用数组或哈希表记录出现过的字母，最后判断数组或哈希表中是否有 $26$ 个字母即可。
     * 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 为字符串 sentence 的长度，而 C 为字符集大小。本题中 C = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1832.Check%20if%20the%20Sentence%20Is%20Pangram/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean checkIfPangram(String sentence) {
                boolean[] vis = new boolean[26];
                for (int i = 0; i < sentence.length(); ++i) {
                    vis[sentence.charAt(i) - 'a'] = true;
                }
                for (boolean v : vis) {
                    if (!v) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 位运算
     * 方法一使用哈希集合，额外空间随字符集变化。字母只有 $26$ 个，可用整数 $mask$ 的第 $i$ 位标记字母 $i$ 是否出现，最后判断是否等于 $2^{26}-1$，空间降为常数。 我们也可以用一个整数 $mask$ 记录出现过的字母，其中 $mask$ 的第 $i$ 位表示第 $i$ 个字母是否出现过。 最后判断 $mask$ 的二进制表示中是否有 $26$ 个 $1$，也即判断 $mask$ 是否等于 $2^{26} - 1$。若是，返回 `true`，否则返回 `false`。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 sentence 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1832.Check%20if%20the%20Sentence%20Is%20Pangram/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean checkIfPangram(String sentence) {
                int mask = 0;
                for (int i = 0; i < sentence.length(); ++i) {
                    // 样例 1 中，观察本行执行后 mask 的变化（节选）  524288 → 524416 → 524432 → 589968。
                    mask |= 1 << (sentence.charAt(i) - 'a');
                }
                return mask == (1 << 26) - 1;
            }
        }
    }


    /**
     * 解法 3 · Bit
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1832.%20Check%20if%20the%20Sentence%20Is%20Pangram
     */
    public static class Method3 {
        public static class Solution {
          public boolean checkIfPangram(String sentence) {
            Set<Character> seen = new HashSet<>();

            for (final char c : sentence.toCharArray())
              seen.add(c);

            return seen.size() == 26;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1832, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1832,\"name\":\"checkIfPangram\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"thequickbrownfoxjumpsoverthelazydog\"],\"expected\":true},{\"inputs\":[\"leetcode\"],\"expected\":false}]}";
}
