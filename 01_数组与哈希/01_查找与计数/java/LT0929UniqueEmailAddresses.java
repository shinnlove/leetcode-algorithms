package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.HashSet;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 929 · 独特的电子邮件地址 / Unique Email Addresses · Easy
 * 配套笔记  ../LT_0929_数组与哈希_独特的电子邮件地址.md
 * 手算样例 2（参数列表 → 参考结果）  [["a@leetcode.com","b@leetcode.com","c@leetcode.com"]] → 3
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1244
 * https://leetcode.cn/problems/unique-email-addresses/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0929.Unique%20Email%20Addresses/README.md
 */
public class LT0929UniqueEmailAddresses {
    public int numUniqueEmails(String[] emails) {
        return new Method1.Solution().numUniqueEmails(emails);
    }

    /**
     * 解法 1 · 哈希表
     * 规则只作用于 `@` 左侧：忽略 `.`，并丢掉第一个 `+` 及其后内容。规范化后相同的地址应只计一次。对每个邮箱按规则改写本地名，再与域名拼回，放入集合，集合大小即为答案。
     * 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 为所有电子邮件地址的长度之和。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0929.Unique%20Email%20Addresses/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numUniqueEmails(String[] emails) {
                Set<String> s = new HashSet<>();
                for (String email : emails) {
                    String[] parts = email.split("@");
                    // 样例 1 中，观察本行执行后 local 的变化（节选）  "test.email+alex" → "test.e.mail+bob.cathy" → "testemail+david"。
                    String local = parts[0];
                    String domain = parts[1];
                    StringBuilder t = new StringBuilder();
                    for (char c : local.toCharArray()) {
                        if (c == '.') {
                            continue;
                        }
                        if (c == '+') {
                            break;
                        }
                        t.append(c);
                    }
                    s.add(t.toString() + "@" + domain);
                }
                return s.size();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(929, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":929,\"name\":\"numUniqueEmails\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"test.email+alex@leetcode.com\",\"test.e.mail+bob.cathy@leetcode.com\",\"testemail+david@lee.tcode.com\"]],\"expected\":2},{\"inputs\":[[\"a@leetcode.com\",\"b@leetcode.com\",\"c@leetcode.com\"]],\"expected\":3}]}";
}
