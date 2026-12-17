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
 * LeetCode 1773 · 统计匹配检索规则的物品数量 / Count Items Matching a Rule · Easy
 * 配套笔记  ../LT_1773_字符串专项_统计匹配检索规则的物品数量.md
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1317
 * https://leetcode.cn/problems/count-items-matching-a-rule/
 * 计数模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1773.Count%20Items%20Matching%20a%20Rule/README.md
 */
public class LT1773CountItemsMatchingARule {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        return new Method1.Solution().countMatches(items, ruleKey, ruleValue);
    }

    /**
     * 解法 1 · 计数模拟
     * 规则键只有 $type/color/name$ 三种，对应物品三元组的三个下标。扫一遍计数匹配即可。 用键的首字母映射到 $0/1/2$，统计 $v[i]=ruleValue$ 的个数。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为 items 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1773.Count%20Items%20Matching%20a%20Rule/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
                int i = ruleKey.charAt(0) == 't' ? 0 : (ruleKey.charAt(0) == 'c' ? 1 : 2);
                int ans = 0;
                for (var v : items) {
                    if (v.get(i).equals(ruleValue)) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1773, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1773,\"name\":\"countMatches\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"phone\",\"blue\",\"pixel\"],[\"computer\",\"silver\",\"lenovo\"],[\"phone\",\"gold\",\"iphone\"]],\"color\",\"silver\"],\"expected\":1},{\"inputs\":[[[\"phone\",\"blue\",\"pixel\"],[\"computer\",\"silver\",\"phone\"],[\"phone\",\"gold\",\"iphone\"]],\"type\",\"phone\"],\"expected\":2}]}";
}
