package com.shinnlove.springall.algorithm.leetcode.string_17.encoding;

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
 * LeetCode 68 · 文本左右对齐 / Text Justification · Hard
 * 配套笔记  ../LT_0068_字符串专项_文本左右对齐.md
 * 非末行平均分配空格，余数放左侧；末行左对齐。
 * 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
 * 17_字符串专项 / 03_解析与编码 · 全局 #133
 * https://leetcode.cn/problems/text-justification/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0068.Text%20Justification/README.md
 */
public class LT0068TextJustification {
    public List<String> fullJustify(String[] words, int maxWidth) {
        return new Method1.Solution().fullJustify(words, maxWidth);
    }

    /**
     * 解法 1 · 模拟
     * 题目要求尽可能多地往每一行放置单词，再用空格补齐到 $maxWidth$。单词数不超过 $300$、行宽不超过 $100$，从左到右贪心取词即可，不必回溯。 复杂度并不构成瓶颈，需要仔细处理的是空格分配：最后一行以及只含一个单词的行必须左对齐；其余行应将多余空格尽量均分，不能均分时左侧间隙多放一格。因此先取出本行能放下的单词，再按是否为末行、单词数是否为 $1$ 分成两种排版。 根据题意模拟即可，注意，如果是最后一行，或者这一行只有一个单词，那么要左对齐，否则要均匀分配空格。
     * 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 为所有单词的长度之和。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0068.Text%20Justification/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> fullJustify(String[] words, int maxWidth) {
                // 题目要求尽可能多地往每一行放置单词，再用空格补齐到 maxWidth。单词数不超过 300、行宽不超过 100，从左到右贪心取词即可，不必回溯。 复杂度并不构成瓶颈，需要仔细处理的是空格分配：最后一行以及只含一个单词的行必须左对齐；其余行应将多余空格尽量均分，不能均分时左侧间隙多放一格。因此先取出本行能放下的单词，再按是否为末行、单词数是否为 1 分成两种排版。
                List<String> ans = new ArrayList<>();
                for (int i = 0, n = words.length; i < n;) {
                    List<String> t = new ArrayList<>();
                    t.add(words[i]);
                    // 样例 1 中，观察本行执行后 cnt 的变化（节选）  4 → 7 → 14。
                    int cnt = words[i].length();
                    ++i;
                    while (i < n && cnt + 1 + words[i].length() <= maxWidth) {
                        cnt += 1 + words[i].length();
                        t.add(words[i++]);
                    }
                    if (i == n || t.size() == 1) {
                        String left = String.join(" ", t);
                        String right = String.join("", Collections.nCopies(maxWidth - left.length(), " "));
                        ans.add(left + right);
                        continue;
                    }
                    int spaceWidth = maxWidth - (cnt - t.size() + 1);
                    int w = spaceWidth / (t.size() - 1);
                    int m = spaceWidth % (t.size() - 1);
                    StringBuilder row = new StringBuilder();
                    for (int j = 0; j < t.size() - 1; ++j) {
                        row.append(t.get(j));
                        row.append(String.join("", Collections.nCopies(w + (j < m ? 1 : 0), " ")));
                    }
                    row.append(t.get(t.size() - 1));
                    ans.add(row.toString());
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希集合
     * Text justification requires packing words into lines of fixed width, distributing extra spaces as evenly as possible between words. The challenge is handling three distinct cases: regular lines with multiple words (distribute spaces evenly, with extra spaces going to the left gaps), single-word lines (pad with trailing spaces), and the last line (left-justified with trailing spaces). The key is to greedily fit as many words…
     * 时间: O(n * m) 空间: O(n * m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/text-justification.md
     */
    public static class Method2 {
        public static class Solution {
            public List<String> fullJustify(String[] words, int maxWidth) {
                List<String> res = new ArrayList<>();
                List<String> line = new ArrayList<>();
                int length = 0, i = 0;

                // 1. 边界自测  令 i 恰好等于 words.length，不会进入循环体。若改变比较符号，最小反例是什么？
                while (i < words.length) {
                    // If the current word can fit in the line
                    if (length + words[i].length() + line.size() <= maxWidth) {
                        // 2. 样例 1 中，观察本行执行后 line 的变化（节选）  ["This"] → ["This","is"] → ["This","is","an"] → ["example"]。
                        line.add(words[i]);
                        length += words[i].length();
                        i++;
                    } else {
                        // Line complete
                        int extra_space = maxWidth - length;
                        int remainder = extra_space % Math.max(1, (line.size() - 1));
                        int space = extra_space / Math.max(1, (line.size() - 1));

                        for (int j = 0; j < Math.max(1, line.size() - 1); j++) {
                            line.set(j, line.get(j) + " ".repeat(space));
                            if (remainder > 0) {
                                line.set(j, line.get(j) + " ");
                                remainder--;
                            }
                        }

                        res.add(String.join("", line));
                        line.clear();
                        length = 0;
                    }
                }

                // Handling last line
                String last_line = String.join(" ", line);
                int trail_space = maxWidth - last_line.length();
                res.add(last_line + " ".repeat(trail_space));

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(68, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":68,\"name\":\"fullJustify\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"This\",\"is\",\"an\",\"example\",\"of\",\"text\",\"justification.\"],16],\"expected\":[\"This    is    an\",\"example  of text\",\"justification.  \"]},{\"inputs\":[[\"What\",\"must\",\"be\",\"acknowledgment\",\"shall\",\"be\"],16],\"expected\":[\"What   must   be\",\"acknowledgment  \",\"shall be        \"]},{\"inputs\":[[\"Science\",\"is\",\"what\",\"we\",\"understand\",\"well\",\"enough\",\"to\",\"explain\",\"to\",\"a\",\"computer.\",\"Art\",\"is\",\"everything\",\"else\",\"we\",\"do\"],20],\"expected\":[\"Science  is  what we\",\"understand      well\",\"enough to explain to\",\"a  computer.  Art is\",\"everything  else  we\",\"do                  \"]}]}";
}
