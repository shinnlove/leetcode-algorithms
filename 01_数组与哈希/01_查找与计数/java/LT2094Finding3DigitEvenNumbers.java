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
 * LeetCode 2094 · 找出 3 位偶数 / Finding 3-Digit Even Numbers · Easy
 * 配套笔记  ../LT_2094_数组与哈希_找出_3_位偶数.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,1,3,0]] → [102,120,130,132,210,230,302,310,312,320]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #819
 * https://leetcode.cn/problems/finding-3-digit-even-numbers/
 * 计数 + 枚举、暴力枚举、回溯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2094.Finding%203-Digit%20Even%20Numbers/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/270/a/2094.md
 */
public class LT2094Finding3DigitEvenNumbers {
    public int[] findEvenNumbers(int[] digits) {
        return new Method1.Solution().findEvenNumbers(digits);
    }

    public int[] findEvenNumbersV2(int[] digits) {
        return new Method2.Solution().findEvenNumbers(digits);
    }

    public int[] findEvenNumbersV3(int[] digits) {
        return new Method3.Solution().findEvenNumbers(digits);
    }

    /**
     * 解法 1 · 计数 + 枚举
     * 用 $digits$ 中的数字组成无前导零的三位偶数，并去重排序。三位偶数只有 $450$ 个，枚举它们再核对频次，比排列数字更直接。 先统计 $digits$ 的 $0..9$ 次数，对 $[100,998]$ 的偶数拆位比较计数。
     * 时间复杂度 O(k 10^k)，空间复杂度 O(1)。其中 k 是目标偶数的位数，本题中 k = 3。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2094.Finding%203-Digit%20Even%20Numbers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] findEvenNumbers(int[] digits) {
                int[] cnt = new int[10];
                for (int x : digits) {
                    // 1. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[x];
                }
                List<Integer> ans = new ArrayList<>();
                for (int x = 100; x < 1000; x += 2) {
                    int[] cnt1 = new int[10];
                    for (int y = x; y > 0; y /= 10) {
                        // 2. cnt1 以 y % 10 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        ++cnt1[y % 10];
                    }
                    boolean ok = true;
                    for (int i = 0; i < 10 && ok; ++i) {
                        // 3. 样例 1 中，观察本行执行后 ok 的变化（节选）  false → true → true → true。
                        ok = cnt[i] >= cnt1[i];
                    }
                    if (ok) {
                        ans.add(x);
                    }
                }
                return ans.stream().mapToInt(i -> i).toArray();
            }
        }
    }

    /**
     * 解法 2 · 暴力枚举
     * 枚举三位偶数或三个数位；值域固定为 100…998。按输入频次验算时 O(n+1000·3)，辅助 O(10+结果数)；枚举输入下标的基线最多 O(n³)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/270/a/2094.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] findEvenNumbers(int[] digits) {
                int[] cnt = new int[10];
                for (int d : digits) {
                    // 1. cnt 以 d 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    cnt[d]++;
                }

                List<Integer> ans = new ArrayList<>();
                next:
                for (int i = 100; i < 1000; i += 2) { // 枚举所有三位数偶数 i
                    int[] c = new int[10];
                    for (int x = i; x > 0; x /= 10) { // 枚举 i 的每一位 d
                        int d = x % 10;
                        // 如果 i 中 d 的个数比 digits 中的还多，那么 i 无法由 digits 中的数字组成
                        if (++c[d] > cnt[d]) { 
                            continue next; // 枚举下一个偶数
                        }
                    }
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  [102] → [102,120] → [102,120,130] → [102,120,130,132]。
                    ans.add(i);
                }
                return ans.stream().mapToInt(i -> i).toArray();
            }
        }
    }

    /**
     * 解法 3 · 回溯
     * - 时间复杂度：$O(n + k 10^k)$，其中 $n$ 是 $digits$ 的长度，$k=3$。 - 空间复杂度：$O(1)$。返回值不计入。$cnt$ 的大小视作 $O(1)$。 前置知识：回溯【基础算法精讲 14】 换一个角度，枚举百位数填什么，十位数填什么，个位数填什么。 - 百位数不能填 $0$。 - 十位数随便填。 - 个位数只能填偶数。 用回溯实现上述枚举，注意填的数字个数必须有剩余，或者说不能超过 $digits$ 中的数字个数。
     * 枚举三位偶数或三个数位；值域固定为 100…998。按输入频次验算时 O(n+1000·3)，辅助 O(10+结果数)；枚举输入下标的基线最多 O(n³)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/270/a/2094.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] findEvenNumbers(int[] digits) {
                int[] cnt = new int[10];
                for (int d : digits) {
                    // 1. cnt 以 d 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    cnt[d]++;
                }

                List<Integer> ans = new ArrayList<>();
                dfs(0, 0, cnt, ans);
                return ans.stream().mapToInt(i -> i).toArray();
            }

            // i=0 百位，i=1 十位，i=2 个位，x 表示当前正在构造的数字
            private void dfs(int i, int x, int[] cnt, List<Integer> ans) {
                if (i == 3) {
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  [102] → [102,120] → [102,120,130] → [102,120,130,132]。
                    ans.add(x);
                    return;
                }
                for (int d = 0; d < 10; d++) {
                    if (cnt[d] > 0 && (i == 0 && d > 0 || i == 1 || i == 2 && d % 2 == 0)) {
                        cnt[d]--; // 消耗一个数字 d
                        dfs(i + 1, x * 10 + d, cnt, ans);
                        cnt[d]++; // 复原
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2094, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2094,\"name\":\"findEvenNumbers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,3,0]],\"expected\":[102,120,130,132,210,230,302,310,312,320]},{\"inputs\":[[2,2,8,8,2]],\"expected\":[222,228,282,288,822,828,882]},{\"inputs\":[[3,7,5]],\"expected\":[]}]}";
}
