package com.shinnlove.springall.algorithm.leetcode.sorting_21.sort;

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
 * LeetCode 179 · 最大数 / Largest Number · Medium
 * 配套笔记  ../LT_0179_排序与分治_最大数.md
 * 字符串拼接比较 ab 和 ba，而非数值直接比较。
 * 手算样例 1（参数列表 → 参考结果）  [[10,2]] → "210"
 * 自测  当两个排序键相等时，检查是否还要保留原来的相对顺序或增加第二个比较条件。
 * 21_排序与分治 / 01_排序实现与比较器 · 全局 #223
 * https://leetcode.cn/problems/largest-number/
 * 自定义排序、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0179.Largest%20Number/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-number.md
 */
public class LT0179LargestNumber {
    public String largestNumber(int[] nums) {
        return new Method1.Solution().largestNumber(nums);
    }

    public String largestNumberV2(int[] nums) {
        return new Method2.Solution().largestNumber(nums);
    }

    /**
     * 解法 1 · 自定义排序
     * 拼接出一个最大整数。按数值或普通字典序排序都不对： $9$ 应排在 $98$ 前面，因为 $998>989$。 $n≤ 100$。比较 $a+b$ 与 $b+a$ 即可决定两串的先后，整体按这个比较排序再拼接；若最高位是 $0$，说明全是 $0$，返回 $"0"$。 先转成字符串列表，再对字符串列表进行字典序降序排列。最后将列表所有字符串拼接即可。
     * 时间 O(n d log n)，辅助空间 O(n d)，d 为单个整数最多位数，包含字符串与排序缓冲。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0179.Largest%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String largestNumber(int[] nums) {
                // 拼接出一个最大整数。按数值或普通字典序排序都不对： 9 应排在 98 前面，因为 998>989。 n\le 100。比较 a+b 与 b+a 即可决定两串的先后，整体按这个比较排序再拼接；若最高位是 0，说明全是 0，返回 \texttt{"0"}。
                List<String> vs = new ArrayList<>();
                for (int v : nums) {
                    // 样例 1 中，观察本行执行后 vs 的变化（节选）  ["10"] → ["10","2"]。
                    vs.add(v + "");
                }
                vs.sort((a, b) -> (b + a).compareTo(a + b));
                if ("0".equals(vs.get(0))) {
                    return "0";
                }
                return String.join("", vs);
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * To form the largest number, we need to decide the order of numbers such that when concatenated, they produce the maximum value. The key insight is that comparing two numbers `a` and `b` requires checking which concatenation is larger: `a + b` or `b + a`. For example, given `9` and `34`, we compare `"934"` vs `"349"` and pick the order that gives the larger result. The brute force approach repeatedly finds the "best" number …
     * 时间: O(n * N) 空间: O(N)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-number.md
     */
    public static class Method2 {
        public static class Solution {
            public String largestNumber(int[] nums) {
                List<String> arr = new ArrayList<>();
                for (int num : nums) {
                    // 样例 1 中，观察本行执行后 arr 的变化（节选）  ["10"] → ["10","2"]。
                    arr.add(String.valueOf(num));
                }

                StringBuilder res = new StringBuilder();
                while (!arr.isEmpty()) {
                    int maxi = 0;
                    for (int i = 1; i < arr.size(); i++) {
                        if ((arr.get(i) + arr.get(maxi)).compareTo(arr.get(maxi) + arr.get(i)) > 0) {
                            maxi = i;
                        }
                    }
                    res.append(arr.get(maxi));
                    arr.remove(maxi);
                }

                String result = res.toString();
                return result.charAt(0) == '0' ? "0" : result;
            }
        }
    }


    /**
     * 解法 3 · 排序
     * n 个数字、每个至多 L 位。拼接比较 O(L)，排序 O(n log n·L)，字符串与输出占 O(nL)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_179.java
     */
    public static class Method3 {
        public static class Solution {
        public String largestNumber(int[] num) {
            if (num.length == 0) {
                return "";
            }
            if (num.length == 1) {
                return Integer.toString(num[0]);
            }
            String[] str = new String[num.length];
            for (int i = 0; i < num.length; i++) {
                str[i] = Integer.toString(num[i]);
            }
            // 直接重排 str 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            Arrays.sort(str, new StringComparator());
            StringBuilder sb = new StringBuilder("");
            for (int i = num.length - 1; i >= 0; i--) {
                sb.append(str[i]);
            }
            if (sb.charAt(0) == '0') {
                return "0";
            }
            return sb.toString();
        }

        public static class StringComparator implements Comparator<String> {
            public int compare(String s1, String s2) {
                if (s1.length() == 0 && s2.length() == 0) {
                    return 0;
                }
                if (s2.length() == 0) {
                    return 1;
                }
                if (s1.length() == 0) {
                    return -1;
                }
                for (int i = 0; i < s1.length() && i < s2.length(); i++) {
                    if (s1.charAt(i) > s2.charAt(i)) {
                        return 1;
                    } else if (s1.charAt(i) < s2.charAt(i)) {
                        return -1;
                    }
                }
                if (s1.length() == s2.length()) {
                    return 0;
                }
                if (s1.length() > s2.length()) {
                    if (s1.charAt(0) < s1.charAt(s2.length())) {
                        return 1;
                    } else if (s1.charAt(0) > s1.charAt(s2.length())) {
                        return -1;
                    } else {
                        return compare(s1.substring(s2.length()), s2);
                    }
                } else {
                    if (s2.charAt(0) < s2.charAt(s1.length())) {
                        return -1;
                    } else if (s2.charAt(0) > s2.charAt(s1.length())) {
                        return 1;
                    } else {
                        return compare(s1, s2.substring(s1.length()));
                    }
                }
            }
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(179, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":179,\"name\":\"largestNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[10,2]],\"expected\":\"210\"},{\"inputs\":[[3,30,34,5,9]],\"expected\":\"9534330\"}]}";
}
