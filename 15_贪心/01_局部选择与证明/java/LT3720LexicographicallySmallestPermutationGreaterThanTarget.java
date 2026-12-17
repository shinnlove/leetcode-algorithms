package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 3720 · 大于目标字符串的最小字典序排列 / Lexicographically Smallest Permutation Greater Than Target · Medium
 * 配套笔记  ../LT_3720_贪心_大于目标字符串的最小字典序排列.md
 * 手算样例 1（参数列表 → 参考结果）  ["abc","bba"] → "bca"
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1020
 * https://leetcode.cn/problems/lexicographically-smallest-permutation-greater-than-target/
 * 匹配前缀后选择最小较大字符、优化前
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-smallest-permutation-greater-than-target.cpp
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/472/c/README.md
 */
public class LT3720LexicographicallySmallestPermutationGreaterThanTarget {
    public String lexGreaterPermutation(String s, String target) {
        return new Method1.Solution().lexGreaterPermutation(s, target);
    }

    public String lexGreaterPermutationV2(String s, String target) {
        return new Method2.Solution().lexGreaterPermutation(s, target);
    }

    /**
     * 解法 1 · 匹配前缀后选择最小较大字符
     * 严格大于 $target$ 的排列形如「公共前缀 + 更大字母 + 剩余升序」，公共前缀越长字典序越小。先尽量匹配 $target$ 得到最长前缀，再从该处回退，在分歧位换上仍有剩余的最小更大字母。 答案要严格大于 $target$，那么它一定形如：与 $target$ 的某个前缀完全相同，在紧接着的位置放一个比 $target$ 对应字符更大的字符，剩下的字符按升序排列。并且公共前缀越长，得到的排列越小，因此我们希望公共前缀尽可能长。 我们先用 $cnt$ 统计字符串 $s$ 中每个字符的出现次数，然后从左到右尽可能多地匹配 $target$：只要当前字符还有剩余就取出来接到答案后面，直到某个字符不够用为止，这样得到的就是最长的公共前缀。
     * 时间 O(26 * n)，空间 O(26)
     * 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-smallest-permutation-greater-than-target.cpp
     */
    public static class Method1 {
        public static class Solution {
            public String lexGreaterPermutation(String s, String target) {
                // 严格大于 target 的排列形如「公共前缀 + 更大字母 + 剩余升序」，公共前缀越长字典序越小。先尽量匹配 target 得到最长前缀，再从该处回退，在分歧位换上仍有剩余的最小更大字母。
                int[] count = new int[26];
                for (int i = 0; i < s.length(); i++) count[s.charAt(i) - 'a']++;
                int matched = 0, n = target.length();
                while (matched < n && count[target.charAt(matched) - 'a'] > 0) {
                    count[target.charAt(matched) - 'a']--;
                    matched++;
                }
                for (int i = matched; i >= 0; i--) {
                    if (i < n) {
                        for (int c = target.charAt(i) - 'a' + 1; c < 26; c++) {
                            if (count[c] == 0) continue;
                            // count 以 c 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                            count[c]--;
                            StringBuilder ans = new StringBuilder(target.substring(0, i));
                            ans.append((char) ('a' + c));
                            // 分歧位已严格变大，后缀取升序，才能得到最小合法答案。
                            for (int d = 0; d < 26; d++)
                                for (int t = 0; t < count[d]; t++) ans.append((char) ('a' + d));
                            return ans.toString();
                        }
                    }
                    // 当前分歧位置失败，归还前一位，使下一轮可以改变它。
                    if (i > 0) count[target.charAt(i - 1) - 'a']++;
                }
                return "";
            }
        }
    }

    /**
     * 解法 2 · 优化前
     * 由于字典序要严格大于 $target$，且字典序越小越好，那么变大更靠右的字母是更优的。 倒着枚举变大的位置 $i$，看看能否把 $target[i]$ 变大。这要求： - $s$ 排列后，前缀 $[0,i-1]$ 和 $target$ 的 $[0,i-1]$ 相等，也就是要有足够的字母。把这部分字母从 $s$ 中消耗掉。 - 消耗之后，在 $[target[i]+1,z]$ 中，必须存在剩余可以用的字母。 - 如果存在，那么可以把 $target[i]$ 变大。 - 剩余字母按照从小到大的顺序排在 $target[i]$ 右边。
     * 时间复杂度：O(n／\Sigma／)，其中 n 是 s 的长度，／\Sigma／=26 是字符集合的大小。 空间复杂度：O(／\Sigma／)。返回值不计入。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/472/c/README.md
     */
    public static class Method2 {
        public static class Solution {
            public String lexGreaterPermutation(String s, String target) {
                char[] t = target.toCharArray();
                int n = t.length;
                int[] left = new int[26];
                for (int i = 0; i < n; i++) {
                    // 1. left 以 s.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    left[s.charAt(i) - 'a']++;
                    left[t[i] - 'a']--; // 消耗 s 中的一个字母 t[i]
                }

                // 从右往左尝试
                next:
                for (int i = n - 1; i >= 0; i--) {
                    int b = t[i] - 'a';
                    left[b]++; // 撤销消耗
                    for (int c : left) {
                        if (c < 0) { // [0,i-1] 无法做到全部一样
                            continue next;
                        }
                    }

                    // 把 target[i] 增大到 j
                    for (int j = b + 1; j < 26; j++) {
                        if (left[j] == 0) {
                            continue;
                        }

                        // 2. left 以 j 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                        left[j]--;
                        StringBuilder ans = new StringBuilder(target.substring(0, i + 1));
                        ans.setCharAt(i, (char) ('a' + j));

                        for (int k = 0; k < 26; k++) {
                            ans.repeat('a' + k, left[k]);
                        }
                        return ans.toString();
                    }
                }
                return "";
            }
        }
    }


    /**
     * 解法 3 · 计数表、递归
     * 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3701_3800/s3720_lexicographically_smallest_permutation_greater_than_target/Solution.java
     */
    public static class Method3 {
        @SuppressWarnings("java:S135")
        public static class Solution {
            public String lexGreaterPermutation(String s, String target) {
                int[] freq = new int[26];
                for (char c : s.toCharArray()) {
                    // 1. freq 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    freq[c - 'a']++;
                }
                StringBuilder sb = new StringBuilder();
                if (dfs(0, freq, sb, target, false)) {
                    return sb.toString();
                }
                return "";
            }

            private boolean dfs(int i, int[] freq, StringBuilder sb, String target, boolean check) {
                if (i == target.length()) {
                    return check;
                }
                for (int j = 0; j < 26; j++) {
                    if (freq[j] == 0) {
                        continue;
                    }
                    // 2. 样例 1 中，观察本行执行后 can 的变化（节选）  a → b → a → c。
                    char can = (char) ('a' + j);
                    if (!check && can < target.charAt(i)) {
                        continue;
                    }
                    // 3. freq 以 j 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    freq[j]--;
                    sb.append(can);
                    boolean next = check || can > target.charAt(i);
                    if (dfs(i + 1, freq, sb, target, next)) {
                        return true;
                    }
                    sb.deleteCharAt(sb.length() - 1);
                    // 4. freq 以 j 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    freq[j]++;
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3720, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3720,\"name\":\"lexGreaterPermutation\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abc\",\"bba\"],\"expected\":\"bca\"},{\"inputs\":[\"leet\",\"code\"],\"expected\":\"eelt\"},{\"inputs\":[\"baba\",\"bbaa\"],\"expected\":\"\"},{\"inputs\":[\"bab\",\"bca\"],\"expected\":\"\"},{\"inputs\":[\"bcaaacc\",\"ddbdbcb\"],\"expected\":\"\"},{\"inputs\":[\"ccccb\",\"bbabd\"],\"expected\":\"bcccc\"},{\"inputs\":[\"bcabba\",\"dbbdab\"],\"expected\":\"\"},{\"inputs\":[\"aaaacaa\",\"ddabbbc\"],\"expected\":\"\"},{\"inputs\":[\"aacaa\",\"ccccd\"],\"expected\":\"\"},{\"inputs\":[\"babb\",\"cbba\"],\"expected\":\"\"},{\"inputs\":[\"c\",\"a\"],\"expected\":\"c\"},{\"inputs\":[\"bc\",\"dc\"],\"expected\":\"\"},{\"inputs\":[\"cc\",\"cd\"],\"expected\":\"\"},{\"inputs\":[\"bcacba\",\"cdacad\"],\"expected\":\"\"},{\"inputs\":[\"cba\",\"baa\"],\"expected\":\"bac\"},{\"inputs\":[\"b\",\"c\"],\"expected\":\"\"},{\"inputs\":[\"cca\",\"cbc\"],\"expected\":\"cca\"},{\"inputs\":[\"c\",\"a\"],\"expected\":\"c\"},{\"inputs\":[\"bcbbb\",\"adcbb\"],\"expected\":\"bbbbc\"},{\"inputs\":[\"bab\",\"cca\"],\"expected\":\"\"},{\"inputs\":[\"aab\",\"abc\"],\"expected\":\"baa\"},{\"inputs\":[\"aca\",\"dad\"],\"expected\":\"\"},{\"inputs\":[\"b\",\"b\"],\"expected\":\"\"},{\"inputs\":[\"cbbba\",\"adaca\"],\"expected\":\"babbc\"},{\"inputs\":[\"bcbb\",\"addb\"],\"expected\":\"bbbc\"},{\"inputs\":[\"ccba\",\"cdca\"],\"expected\":\"\"},{\"inputs\":[\"ac\",\"cc\"],\"expected\":\"\"},{\"inputs\":[\"bbbab\",\"bcaba\"],\"expected\":\"\"},{\"inputs\":[\"cacbbaa\",\"aababcd\"],\"expected\":\"aabacbc\"},{\"inputs\":[\"bbcbca\",\"bacdca\"],\"expected\":\"bbabcc\"},{\"inputs\":[\"bbbaac\",\"daadba\"],\"expected\":\"\"},{\"inputs\":[\"aaca\",\"aaad\"],\"expected\":\"aaca\"},{\"inputs\":[\"b\",\"d\"],\"expected\":\"\"},{\"inputs\":[\"aabc\",\"cdad\"],\"expected\":\"\"},{\"inputs\":[\"aabba\",\"adabb\"],\"expected\":\"baaab\"},{\"inputs\":[\"ccacaa\",\"cbbbca\"],\"expected\":\"ccaaac\"},{\"inputs\":[\"ccbc\",\"dbdc\"],\"expected\":\"\"},{\"inputs\":[\"acbbcba\",\"dadbdcb\"],\"expected\":\"\"},{\"inputs\":[\"cccaaa\",\"bbccdd\"],\"expected\":\"caaacc\"},{\"inputs\":[\"a\",\"b\"],\"expected\":\"\"},{\"inputs\":[\"acb\",\"baa\"],\"expected\":\"bac\"},{\"inputs\":[\"acbab\",\"baadd\"],\"expected\":\"babac\"},{\"inputs\":[\"bcaa\",\"baaa\"],\"expected\":\"baac\"},{\"inputs\":[\"a\",\"d\"],\"expected\":\"\"},{\"inputs\":[\"cbaacbb\",\"cabdbdc\"],\"expected\":\"cacabbb\"},{\"inputs\":[\"baccaa\",\"dacaaa\"],\"expected\":\"\"},{\"inputs\":[\"cbac\",\"bbac\"],\"expected\":\"bcac\"},{\"inputs\":[\"cbbc\",\"dadb\"],\"expected\":\"\"},{\"inputs\":[\"abc\",\"acd\"],\"expected\":\"bac\"},{\"inputs\":[\"b\",\"d\"],\"expected\":\"\"},{\"inputs\":[\"abacc\",\"abbcc\"],\"expected\":\"abcac\"},{\"inputs\":[\"abbbc\",\"adaac\"],\"expected\":\"babbc\"},{\"inputs\":[\"baa\",\"dad\"],\"expected\":\"\"},{\"inputs\":[\"a\",\"d\"],\"expected\":\"\"},{\"inputs\":[\"bb\",\"da\"],\"expected\":\"\"},{\"inputs\":[\"bccbc\",\"caada\"],\"expected\":\"cbbcc\"},{\"inputs\":[\"c\",\"c\"],\"expected\":\"\"},{\"inputs\":[\"babaab\",\"dababc\"],\"expected\":\"\"},{\"inputs\":[\"bcb\",\"adc\"],\"expected\":\"bbc\"},{\"inputs\":[\"ba\",\"bc\"],\"expected\":\"\"},{\"inputs\":[\"cbcaab\",\"bddcac\"],\"expected\":\"caabbc\"},{\"inputs\":[\"acac\",\"aacc\"],\"expected\":\"acac\"},{\"inputs\":[\"abacbac\",\"bcdadcb\"],\"expected\":\"caaabbc\"},{\"inputs\":[\"ac\",\"db\"],\"expected\":\"\"},{\"inputs\":[\"cbabb\",\"dddac\"],\"expected\":\"\"},{\"inputs\":[\"abbcca\",\"abbbdc\"],\"expected\":\"abbcac\"},{\"inputs\":[\"bbbca\",\"cbbbc\"],\"expected\":\"\"},{\"inputs\":[\"caa\",\"adb\"],\"expected\":\"caa\"},{\"inputs\":[\"aabbc\",\"ddcad\"],\"expected\":\"\"},{\"inputs\":[\"cacab\",\"abadd\"],\"expected\":\"abcac\"},{\"inputs\":[\"cbaaa\",\"bacba\"],\"expected\":\"bcaaa\"},{\"inputs\":[\"acb\",\"dba\"],\"expected\":\"\"},{\"inputs\":[\"ccaacaa\",\"acdcbba\"],\"expected\":\"caaaacc\"},{\"inputs\":[\"aaaca\",\"bccad\"],\"expected\":\"caaaa\"},{\"inputs\":[\"cca\",\"acd\"],\"expected\":\"cac\"},{\"inputs\":[\"babccca\",\"cddbbda\"],\"expected\":\"\"},{\"inputs\":[\"cababb\",\"dadccd\"],\"expected\":\"\"},{\"inputs\":[\"aaabb\",\"cabcb\"],\"expected\":\"\"},{\"inputs\":[\"acccc\",\"ababd\"],\"expected\":\"acccc\"},{\"inputs\":[\"bbb\",\"ada\"],\"expected\":\"bbb\"},{\"inputs\":[\"ccccbcb\",\"adddbdb\"],\"expected\":\"bbccccc\"},{\"inputs\":[\"ca\",\"cc\"],\"expected\":\"\"},{\"inputs\":[\"cb\",\"db\"],\"expected\":\"\"},{\"inputs\":[\"ccabaab\",\"aabdcca\"],\"expected\":\"aacabbc\"},{\"inputs\":[\"ccabb\",\"cdddb\"],\"expected\":\"\"},{\"inputs\":[\"aaa\",\"acd\"],\"expected\":\"\"},{\"inputs\":[\"abbcac\",\"aaaaba\"],\"expected\":\"aabbcc\"},{\"inputs\":[\"bab\",\"bcc\"],\"expected\":\"\"},{\"inputs\":[\"aabc\",\"daca\"],\"expected\":\"\"},{\"inputs\":[\"bbbacb\",\"aaddca\"],\"expected\":\"abbbbc\"},{\"inputs\":[\"cbbaac\",\"ccddcd\"],\"expected\":\"\"},{\"inputs\":[\"cbbcc\",\"babdd\"],\"expected\":\"bbccc\"},{\"inputs\":[\"ca\",\"cb\"],\"expected\":\"\"},{\"inputs\":[\"aba\",\"ada\"],\"expected\":\"baa\"},{\"inputs\":[\"bbccc\",\"cccab\"],\"expected\":\"cccbb\"},{\"inputs\":[\"aacbbb\",\"ccdacd\"],\"expected\":\"\"},{\"inputs\":[\"ca\",\"ac\"],\"expected\":\"ca\"},{\"inputs\":[\"cbaa\",\"acbd\"],\"expected\":\"baac\"},{\"inputs\":[\"bcbb\",\"adbb\"],\"expected\":\"bbbc\"},{\"inputs\":[\"ba\",\"da\"],\"expected\":\"\"},{\"inputs\":[\"baca\",\"acba\"],\"expected\":\"baac\"},{\"inputs\":[\"aaac\",\"dddb\"],\"expected\":\"\"},{\"inputs\":[\"ccbc\",\"cbba\"],\"expected\":\"cbcc\"}]}";
}
