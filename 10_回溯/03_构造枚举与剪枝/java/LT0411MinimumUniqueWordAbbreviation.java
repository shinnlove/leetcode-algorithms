package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 411 · 最短独占单词缩写 / Minimum Unique Word Abbreviation · Hard
 * 配套笔记  ../LT_0411_回溯_最短独占单词缩写.md
 * 手算样例 1（参数列表 → 参考结果）  ["apple",["blade"]] → "a4"
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #1843
 * https://leetcode.cn/problems/minimum-unique-word-abbreviation/
 * 位运算
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/411.%20Minimum%20Unique%20Word%20Abbreviation
 */
public class LT0411MinimumUniqueWordAbbreviation {
    public String minAbbreviation(String target, String[] dictionary) {
        return new Method1.Solution().minAbbreviation(target, dictionary);
    }

    /**
     * 解法 1 · 位运算
     * 时间 O(2^m · nm)，空间 O(2^m · m)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/411.%20Minimum%20Unique%20Word%20Abbreviation
     */
    public static class Method1 {
        public static class Solution {
          public String minAbbreviation(String target, String[] dictionary) {
            final int m = target.length();
            List<Integer> masks = new ArrayList<>();

            for (final String word : dictionary) {
              if (word.length() != m)
                continue;
              masks.add(getMask(target, word));
            }

            if (masks.isEmpty())
              return String.valueOf(m);

            List<String> abbrs = new ArrayList<>();

            final int maxCand = (int) Math.pow(2, m);
            // all the candidate representation of the target
            for (int i = 0; i < maxCand; ++i) {
              final int cand = i;
              // All the masks have at lease one bit different from the candidate.
              if (masks.stream().allMatch(mask -> (cand & mask) > 0))
                abbrs.add(getAbbr(target, cand));
            }

            String ans = target;

            for (final String abbr : abbrs)
              if (getAbbrLen(abbr) < getAbbrLen(ans))
                ans = abbr;

            return ans;
          }

          private int getMask(final String target, final String word) {
            final int m = target.length();
            // mask[i] = 0 := target[i] == word[i]
            // mask[i] = 1 := target[i] != word[i]
            // e.g. target = "apple"
            //        word = "blade"
            //        mask =  11110
            int mask = 0;
            for (int i = 0; i < m; ++i)
              if (word.charAt(i) != target.charAt(i))
                mask |= 1 << m - 1 - i;
            return mask;
          }

          String getAbbr(final String target, int cand) {
            final int m = target.length();
            StringBuilder sb = new StringBuilder();
            int replacedCount = 0;
            for (int i = 0; i < m; ++i)
              if ((cand >> m - 1 - i & 1) == 1) {
                // If cand[i] = 1, `abbr` should show the original character.
                // 边界自测  令 replacedCount 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (replacedCount > 0)
                  sb.append(replacedCount);
                sb.append(target.charAt(i));
                replacedCount = 0;
              } else {
                // If cand[i] = 0, `abbr` can be replaced.
                ++replacedCount;
              }
            if (replacedCount > 0)
              sb.append(replacedCount);
            return sb.toString();
          }

          int getAbbrLen(final String abbr) {
            int abbrLen = 0;
            int i = 0;
            int j = 0;
            while (i < abbr.length()) {
              if (Character.isAlphabetic(abbr.charAt(j)))
                ++j;
              else
                while (j < abbr.length() && Character.isDigit(abbr.charAt(j)))
                  ++j;
              ++abbrLen;
              i = j;
            }
            return abbrLen;
          }
        }
    }


    /**
     * 解法 2 · 字典树
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_411.java
     */
    public static class Method2 {
        public static class Solution {
        /*
         * Credit: https://discuss.leetcode.com/topic/61346/trie-bruteforce
         */
        public static class Trie {
            Trie[] children = new Trie[26];
            boolean isWord = false;
        }

        Trie root = new Trie();
        List<String> abbrs;

        public String minAbbreviation(String target, String[] dictionary) {
            for (String s : dictionary) {
                addTrie(s);
            }

            for (int i = 0; i < target.length(); i++) {
                abbrs = new ArrayList<>();
                abbrGenerator(target, 0, "", 0, i + 1);
                for (String s : abbrs) {
                    if (search(s, root, 0, 0) == false) {
                        return s;
                    }
                }
            }
            return "";
        }

        public void addTrie(String s) {
            Trie cur = root;
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (cur.children[c - 'a'] == null) {
                    cur.children[c - 'a'] = new Trie();
                }
                cur = cur.children[c - 'a'];
            }
            cur.isWord = true;
        }

        public boolean search(String target, Trie root, int i, int loop) {
            if (root == null) {
                return false;
            }

            if (loop != 0) {
                for (int a = 0; a < 26; a++) {
                    if (search(target, root.children[a], i, loop - 1)) {
                        return true;
                    }
                }
                return false;
            }
            if (i == target.length()) {
                if (root.isWord) {
                    return true;
                }
                return false;
            }
            if (Character.isDigit(target.charAt(i))) {
                int tmp = 0;
                while (i < target.length() && Character.isDigit(target.charAt(i))) {
                    tmp = tmp * 10 + target.charAt(i) - '0';
                    i++;
                }
                return search(target, root, i, tmp);
            } else {
                return search(target, root.children[target.charAt(i) - 'a'], i + 1, 0);
            }
        }

        public void abbrGenerator(String target, int i, String tmp, int abbr, int num) {
            if (i == target.length()) {
                if (num == 0 && abbr == 0) {
                    abbrs.add(tmp);
                }
                if (num == 1 && abbr != 0) {
                    abbrs.add(tmp + abbr);
                }
                return;
            }
            // 边界自测  令 num 恰好等于 0，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if (num <= 0) {
                return;
            }
            char cur = target.charAt(i);
            abbrGenerator(
                    target,
                    i + 1,
                    abbr == 0 ? tmp + cur : tmp + abbr + cur,
                    0,
                    abbr == 0 ? num - 1 : num - 2);
            abbrGenerator(target, i + 1, tmp, abbr + 1, num);
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(411, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":411,\"name\":\"minAbbreviation\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"apple\",[\"blade\"]],\"expected\":\"a4\"},{\"inputs\":[\"apple\",[\"blade\",\"plain\",\"amber\"]],\"expected\":\"1p3\"}]}";
}
