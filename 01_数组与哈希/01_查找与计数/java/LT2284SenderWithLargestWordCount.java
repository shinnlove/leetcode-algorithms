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
 * LeetCode 2284 · 最多单词数的发件人 / Sender With Largest Word Count · Medium
 * 配套笔记  ../LT_2284_数组与哈希_最多单词数的发件人.md
 * 手算样例 2（参数列表 → 参考结果）  [["How is leetcode for everyone","Leetcode is useful for practice"],["Bob","Charlie"]] → "Charlie"
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1925
 * https://leetcode.cn/problems/sender-with-largest-word-count/
 * 哈希表 + 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2284.Sender%20With%20Largest%20Word%20Count/README.md
 */
public class LT2284SenderWithLargestWordCount {
    public String largestWordCount(String[] messages, String[] senders) {
        return new Method1.Solution().largestWordCount(messages, senders);
    }

    /**
     * 解法 1 · 哈希表 + 枚举
     * 统计每人发出的单词总数，取最大者；并列时取字典序更大的名字。消息数 $10^4$，按空格切分即可，不必建复杂结构。 单词数等于空格数加一。哈希表累加后遍历，同时用当前最优名字做并列比较。
     * 时间复杂度 O(n + L)，空间复杂度 O(n)。其中 n 是消息的数量，而 L 是所有消息的总长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2284.Sender%20With%20Largest%20Word%20Count/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String largestWordCount(String[] messages, String[] senders) {
                Map<String, Integer> cnt = new HashMap<>(senders.length);
                for (int i = 0; i < messages.length; ++i) {
                    int v = 1;
                    for (int j = 0; j < messages[i].length(); ++j) {
                        if (messages[i].charAt(j) == ' ') {
                            ++v;
                        }
                    }
                    cnt.merge(senders[i], v, Integer::sum);
                }
                String ans = senders[0];
                for (var e : cnt.entrySet()) {
                    String k = e.getKey();
                    int v = e.getValue();
                    if (cnt.get(ans) < v || (cnt.get(ans) == v && ans.compareTo(k) < 0)) {
                        ans = k;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2284, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2284,\"name\":\"largestWordCount\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"Hello userTwooo\",\"Hi userThree\",\"Wonderful day Alice\",\"Nice day userThree\"],[\"Alice\",\"userTwo\",\"userThree\",\"Alice\"]],\"expected\":\"Alice\"},{\"inputs\":[[\"How is leetcode for everyone\",\"Leetcode is useful for practice\"],[\"Bob\",\"Charlie\"]],\"expected\":\"Charlie\"}]}";
}
