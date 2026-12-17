package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;
import java.util.HashSet;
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
 * LeetCode 3606 · 优惠券校验器 / Coupon Code Validator · Easy
 * 配套笔记  ../LT_3606_字符串专项_优惠券校验器.md
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1679
 * https://leetcode.cn/problems/coupon-code-validator/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3606.Coupon%20Code%20Validator/README.md
 */
public class LT3606CouponCodeValidator {
    public List<String> validateCoupons(String[] code, String[] businessLine, boolean[] isActive) {
        return new Method1.Solution().validateCoupons(code, businessLine, isActive);
    }

    /**
     * 解法 1 · 模拟
     * $n≤ 100$，直接按规则过滤即可，无需更复杂的索引结构。有效券须标识符非空且仅含字母、数字与下划线，业务属于给定四类，且处于激活状态。 先收集满足条件的下标，再按 $(businessLine,code)$ 排序，最后按下标取出标识符。排序键与题目的类别优先级、字典序要求一致。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是优惠券的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3606.Coupon%20Code%20Validator/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> validateCoupons(String[] code, String[] businessLine, boolean[] isActive) {
                List<Integer> idx = new ArrayList<>();
                Set<String> bs
                    = new HashSet<>(Arrays.asList("electronics", "grocery", "pharmacy", "restaurant"));

                for (int i = 0; i < code.length; i++) {
                    if (isActive[i] && bs.contains(businessLine[i]) && check(code[i])) {
                        // 样例 1 中，观察本行执行后 idx 的变化（节选）  [0] → [0,2]。
                        idx.add(i);
                    }
                }

                idx.sort((i, j) -> {
                    int cmp = businessLine[i].compareTo(businessLine[j]);
                    if (cmp != 0) {
                        return cmp;
                    }
                    return code[i].compareTo(code[j]);
                });

                List<String> ans = new ArrayList<>();
                for (int i : idx) {
                    ans.add(code[i]);
                }
                return ans;
            }

            private boolean check(String s) {
                if (s.isEmpty()) {
                    return false;
                }
                for (char c : s.toCharArray()) {
                    if (!Character.isLetterOrDigit(c) && c != '_') {
                        return false;
                    }
                }
                return true;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 技巧： 1. 用一个哈希表保存类别到类别编号（$0,1,2,3$）的映射，方便把答案分组，顺带可以判断类别是否合法（是否在哈希表中）。 2. 创建四个列表，把相同类别的优惠码加到同一个列表中，这样我们只需对列表中的优惠码排序。
     * 时间复杂度：O(Llog n)，其中 n 是 code 的长度，L 是 code[i] 的长度之和。瓶颈在排序上。 空间复杂度：O(n) 或 O(L)，取决于编程语言保存的是字符串的引用还是拷贝。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/457/a/README.md
     */
    public static class Method2 {
        public static class Solution {
            private static final Map<String, Integer> BUSINESS_LINE_TO_CATEGORY = Map.of(
                "electronics", 0,
                "grocery", 1,
                "pharmacy", 2,
                "restaurant", 3
            );

            public List<String> validateCoupons(String[] code, String[] businessLine, boolean[] isActive) {
                List<String>[] groups = new ArrayList[BUSINESS_LINE_TO_CATEGORY.size()];
                Arrays.setAll(groups, unusedKey -> new ArrayList<>());
                for (int i = 0; i < code.length; i++) {
                    // 样例 1 中，观察本行执行后 s 的变化（节选）  "SAVE20" → "" → "PHARMA5"。
                    String s = code[i];
                    Integer category = BUSINESS_LINE_TO_CATEGORY.get(businessLine[i]);
                    if (category != null && isActive[i] && isValid(s)) {
                        groups[category].add(s); // 相同类别的优惠码分到同一组
                    }
                }

                List<String> ans = new ArrayList<>();
                for (List<String> g : groups) {
                    Collections.sort(g); // 每一组内部排序
                    ans.addAll(g);
                }
                return ans;
            }

            // 检查字符串是否非空，只包含字母、数字和下划线
            private boolean isValid(String s) {
                for (char c : s.toCharArray()) {
                    if (c != '_' && !Character.isLetterOrDigit(c)) {
                        return false;
                    }
                }
                return !s.isEmpty();
            }
        }
    }


    /**
     * 解法 3 · 哈希集合、排序
     * 与首解相比，省去字符排序键、递归调用。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+K)。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3601_3700/s3606_coupon_code_validator/Solution.java
     */
    public static class Method3 {
        @SuppressWarnings("java:S135")
        public static class Solution {
            public List<String> validateCoupons(String[] code, String[] businessLine, boolean[] isActive) {
                List<String> lt = new ArrayList<>();
                List<List<String>> lst = new ArrayList<>();
                HashSet<String> hs = new HashSet<>();
                hs.add("electronics");
                hs.add("grocery");
                hs.add("pharmacy");
                hs.add("restaurant");
                int n = code.length;
                for (int i = 0; i < n; i++) {
                    if (!isActive[i]) {
                        continue;
                    }
                    // 样例 1 中，观察本行执行后 s 的变化（节选）  "restaurant" → "grocery" → "pharmacy" → "restaurant"。
                    String s = businessLine[i];
                    if (!hs.contains(s)) {
                        continue;
                    }
                    String st = code[i];
                    if (st.isEmpty()) {
                        continue;
                    }
                    int a = 0;
                    for (int j = 0; j < st.length(); j++) {
                        char ch = st.charAt(j);
                        if (!((ch == '_')
                                || (ch >= 'a' && ch <= 'z')
                                || (ch >= 'A' && ch <= 'Z')
                                || (ch >= '0' && ch <= '9'))) {
                            a = 1;
                            break;
                        }
                    }
                    if (a == 0) {
                        List<String> lst2 = new ArrayList<>();
                        lst2.add(code[i]);
                        lst2.add(businessLine[i]);
                        lst.add(lst2);
                    }
                }
                lst.sort(
                        (l, m) -> {
                            if (!(l.get(1).equals(m.get(1)))) {
                                return l.get(1).compareTo(m.get(1));
                            } else {
                                return l.get(0).compareTo(m.get(0));
                            }
                        });
                for (List<String> strings : lst) {
                    lt.add(strings.get(0));
                }
                return lt;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3606, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3606,\"name\":\"validateCoupons\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"SAVE20\",\"\",\"PHARMA5\",\"SAVE@20\"],[\"restaurant\",\"grocery\",\"pharmacy\",\"restaurant\"],[true,true,true,true]],\"expected\":[\"PHARMA5\",\"SAVE20\"]},{\"inputs\":[[\"GROCERY15\",\"ELECTRONICS_50\",\"DISCOUNT10\"],[\"grocery\",\"electronics\",\"invalid\"],[false,true,true]],\"expected\":[\"ELECTRONICS_50\"]}]}";
}
