package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;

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
 * LeetCode 2785 · 将字符串中的元音字母排序 / Sort Vowels in a String · Medium
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1205
 * https://leetcode.cn/problems/sort-vowels-in-a-string/
 * 排序、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2785.Sort%20Vowels%20in%20a%20String/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/109/b/README.md
 */
public class LT2785SortVowelsInAString {
    public String sortVowels(String s) {
        return new Method1.Solution().sortVowels(s);
    }

    public String sortVowelsV2(String S) {
        return new Method2.Solution().sortVowels(S);
    }

    /**
     * 解法 1 · 排序
     * 只对元音按 ASCII 排序，辅音位置不动。把整串排序会打乱辅音。 抽出全部元音排序，再按原串从左到右把元音位依次写回。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2785.Sort%20Vowels%20in%20a%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String sortVowels(String s) {
                List<Character> vs = new ArrayList<>();
                char[] cs = s.toCharArray();
                for (char c : cs) {
                    char d = Character.toLowerCase(c);
                    if (d == 'a' || d == 'e' || d == 'i' || d == 'o' || d == 'u') {
                        vs.add(c);
                    }
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Collections.sort(vs);
                for (int i = 0, j = 0; i < cs.length; ++i) {
                    char d = Character.toLowerCase(cs[i]);
                    if (d == 'a' || d == 'e' || d == 'i' || d == 'o' || d == 'u') {
                        cs[i] = vs.get(j++);
                    }
                }
                return String.valueOf(cs);
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * - 时间复杂度：$O(nlog n)$，其中 $n$ 是 $s$ 的长度。 - 空间复杂度：$O(n)$。
     * 排序主导 O(n log n) 时间，计数、结果缓冲与排序工作空间保守上界 O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/109/b/README.md
     */
    public static class Method2 {
        public static class Solution {
            public String sortVowels(String S) {
                final int VOWEL_MASK = 0x208222;

                char[] s = S.toCharArray();
                int[] cnt = new int['u' + 1];
                for (char ch : s) {
                    if ((VOWEL_MASK >> (ch & 31) & 1) > 0) {
                        cnt[ch]++;
                    }
                }

                int j = 'A';
                for (int i = 0; i < s.length; i++) {
                    if ((VOWEL_MASK >> (s[i] & 31) & 1) == 0) {
                        continue;
                    }
                    // 找下一个出现次数大于 0 的元音字母
                    while (cnt[j] == 0) {
                        j = j == 'Z' ? 'a' : j + 1;
                    }
                    s[i] = (char) j;
                    cnt[j]--;
                }
                return new String(s);
            }
        }
    }


    /**
     * 解法 3 · 字符编码表实现
     * 代码使用字符编码表。与首解相比，省去排序。 完整实现位于本题的 Java 文件。返回处 `return new String(result)` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2701_2800/s2785_sort_vowels_in_a_string/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public String sortVowels(String s) {
                int[] vowelCount = new int[11];
                int[] countIndexMap = new int[128];
                char[] result = s.toCharArray();
                char[] charMap = "AEIOUaeiou".toCharArray();
                for (int i = 0; i < charMap.length; i++) {
                    countIndexMap[charMap[i]] = i + 1;
                }
                for (char c : result) {
                    vowelCount[countIndexMap[c]]++;
                }
                int j = 1;
                int i = 0;
                while (j < vowelCount.length) {
                    if (vowelCount[j] > 0) {
                        while (i < result.length) {
                            if (countIndexMap[result[i]] == 0) {
                                i++;
                            } else {
                                vowelCount[j]--;
                                result[i++] = charMap[j - 1];
                                break;
                            }
                        }
                    } else {
                        j++;
                    }
                }
                return new String(result);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2785, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2785,\"name\":\"sortVowels\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"lEetcOde\"],\"expected\":\"lEOtcede\"},{\"inputs\":[\"lYmpH\"],\"expected\":\"lYmpH\"}]}";
}
