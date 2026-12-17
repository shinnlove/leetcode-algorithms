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
 * LeetCode 1108 · IP 地址无效化 / Defanging an IP Address · Easy
 * 配套笔记  ../LT_1108_字符串专项_IP_地址无效化.md
 * 手算样例 1（参数列表 → 参考结果）  ["1.1.1.1"] → "1[.]1[.]1[.]1"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #656
 * https://leetcode.cn/problems/defanging-an-ip-address/
 * 直接替换
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1108.Defanging%20an%20IP%20Address/README.md
 */
public class LT1108DefangingAnIpAddress {
    public String defangIPaddr(String address) {
        return new Method1.Solution().defangIPaddr(address);
    }

    /**
     * 解法 1 · 直接替换
     * 题目只要求把每个 `.` 换成 `[.]`，并不需要校验或拆分各段。一次线性替换（或库函数 `replace`）即可，时间与地址长度成正比。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1108.Defanging%20an%20IP%20Address/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String defangIPaddr(String address) {
                return address.replace(".", "[.]");
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1108, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1108,\"name\":\"defangIPaddr\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"1.1.1.1\"],\"expected\":\"1[.]1[.]1[.]1\"},{\"inputs\":[\"255.100.50.0\"],\"expected\":\"255[.]100[.]50[.]0\"}]}";
}
