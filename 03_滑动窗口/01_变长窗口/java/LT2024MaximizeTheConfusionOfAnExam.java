package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 2024 · 考试的最大困扰度 / Maximize the Confusion of an Exam · Medium
 * 配套笔记  ../LT_2024_滑动窗口_考试的最大困扰度.md
 * 手算样例 1（参数列表 → 参考结果）  ["TTFF",2] → 4
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #916
 * https://leetcode.cn/problems/maximize-the-confusion-of-an-exam/
 * 滑动窗口、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2024.Maximize%20the%20Confusion%20of%20an%20Exam/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2024.%20Maximize%20the%20Confusion%20of%20an%20Exam
 */
public class LT2024MaximizeTheConfusionOfAnExam {
    public int maxConsecutiveAnswers(String answerKey, int k) {
        return new Method1.Solution().maxConsecutiveAnswers(answerKey, k);
    }

    public int maxConsecutiveAnswersV2(String answerKey, int k) {
        return new Method2.Solution().maxConsecutiveAnswers(answerKey, k);
    }

    /**
     * 解法 1 · 滑动窗口
     * 最多改 $k$ 个位置，使最长连续段最大。 $n ≤ 5 × 10^4$，不能枚举每个区间再数修改次数。改成全 `T` 与全 `F` 互不影响，可分别求。 窗口内「异类」个数不超过 $k$ 时，窗口即可变成目标字符。右端右移，超额则左端右移。 两次滑动窗口取较大长度。代码中窗口始终合法，长度为 $n-l$。 我们设计一个函数 $f(c)$，表示最多替换 $k$ 个字符 $c$ 的情况下，最长的连续字符的长度，其中 $c$ 可以是 'T' 或 'F'。答案就是 $max(f('T'), f('F'))$。 我们遍历字符串 $answerKey$，用一个变量 $cnt$ 记录当前窗口内字符 $c$ 的个数，当 $cnt > k$ 时，我们将窗口的左指针右移一位。遍历结束后，窗口的长度即为最大连续字符的长度。 相似题目： - 487. 最大连续 1 的个数 II - 1004. 最大连续 1 的个数 III
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2024.Maximize%20the%20Confusion%20of%20an%20Exam/README.md
     */
    public static class Method1 {
        public static class Solution {
            private char[] s;
            private int k;

            public int maxConsecutiveAnswers(String answerKey, int k) {
                // 最多改 k 个位置，使最长连续段最大。 n \le 5 \times 10^4，不能枚举每个区间再数修改次数。改成全 T 与全 F 互不影响，可分别求。 窗口内「异类」个数不超过 k 时，窗口即可变成目标字符。右端右移，超额则左端右移。 两次滑动窗口取较大长度。代码中窗口始终合法，长度为 n-l。
                s = answerKey.toCharArray();
                this.k = k;
                return Math.max(f('T'), f('F'));
            }

            private int f(char c) {
                int l = 0, cnt = 0;
                for (char ch : s) {
                    cnt += ch == c ? 1 : 0;
                    // 边界自测  令 cnt 恰好等于 k，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (cnt > k) {
                        cnt -= s[l++] == c ? 1 : 0;
                    }
                }
                return s.length - l;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 时间 O(n)，空间 O(2) = O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2024.%20Maximize%20the%20Confusion%20of%20an%20Exam
     */
    public static class Method2 {
        public static class Solution {
          public int maxConsecutiveAnswers(String answerKey, int k) {
            int ans = 0;
            int maxCount = 0;
            int[] count = new int[2];

            for (int l = 0, r = 0; r < answerKey.length(); ++r) {
              maxCount = Math.max(maxCount, ++count[answerKey.charAt(r) == 'T' ? 1 : 0]);
              // 1. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
              while (maxCount + k < r - l + 1)
                --count[answerKey.charAt(l++) == 'T' ? 1 : 0];
              // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2 → 3 → 4。
              ans = Math.max(ans, r - l + 1);
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2024, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2024,\"name\":\"maxConsecutiveAnswers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"TTFF\",2],\"expected\":4},{\"inputs\":[\"TFFT\",1],\"expected\":3},{\"inputs\":[\"TTFTTFTT\",1],\"expected\":5}]}";
}
