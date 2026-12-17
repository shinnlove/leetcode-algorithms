package com.shinnlove.springall.algorithm.leetcode.heap_09.topk;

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
 * LeetCode 3081 · 替换字符串中的问号使分数最小 / Replace Question Marks in String to Minimize Its Value · Medium
 * 配套笔记  ../LT_3081_堆与TopK_替换字符串中的问号使分数最小.md
 * 手算样例 1（参数列表 → 参考结果）  ["???"] → "abc"
 * 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
 * 09_堆与TopK / 01_TopK与选择 · 全局 #1671
 * https://leetcode.cn/problems/replace-question-marks-in-string-to-minimize-its-value/
 * 贪心 + 优先队列、贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3081.Replace%20Question%20Marks%20in%20String%20to%20Minimize%20Its%20Value/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/126/c/README.md
 */
public class LT3081ReplaceQuestionMarksInStringToMinimizeItsValue {
    public String minimizeStringValue(String s) {
        return new Method1.Solution().minimizeStringValue(s);
    }

    public String minimizeStringValueV2(String S) {
        return new Method2.Solution().minimizeStringValue(S);
    }

    /**
     * 解法 1 · 贪心 + 优先队列
     * 把 `?` 换成小写字母，使 $\sum freq(freq-1)/2$ 最小，且结果字典序尽量小。 $n ≤ 10^5$。 该平方和在频次越均衡时越小，因此每次应把一个 `?` 给当前出现次数最少的字母。得到的字母多重集再按字典序填回 `?` 的位置。 小根堆维护 $26$ 个 $(cnt,c)$，弹出写入列表后排序，再按原串顺序替换问号。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3081.Replace%20Question%20Marks%20in%20String%20to%20Minimize%20Its%20Value/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String minimizeStringValue(String s) {
                int[] cnt = new int[26];
                int n = s.length();
                int k = 0;
                char[] cs = s.toCharArray();
                for (char c : cs) {
                    if (c == '?') {
                        ++k;
                    } else {
                        // 1. cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        ++cnt[c - 'a'];
                    }
                }
                PriorityQueue<int[]> pq
                    = new PriorityQueue<>((a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
                for (int i = 0; i < 26; ++i) {
                    pq.offer(new int[] {cnt[i], i});
                }
                int[] t = new int[k];
                for (int j = 0; j < k; ++j) {
                    int[] p = pq.poll();
                    t[j] = p[1];
                    pq.offer(new int[] {p[0] + 1, p[1]});
                }
                // 2. 先确定 t 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
                Arrays.sort(t);

                for (int i = 0, j = 0; i < n; ++i) {
                    if (cs[i] == '?') {
                        cs[i] = (char) (t[j++] + 'a');
                    }
                }
                return new String(cs);
            }
        }
    }

    /**
     * 解法 2 · 贪心
     * - 时间复杂度：$O(nlog n + nlog |\Sigma|)$，其中 $n$ 为 $s$ 的长度，$|\Sigma|$ 为字符集合的大小，本题字符均为小写字母，所以 $|\Sigma|=26$。 - 空间复杂度：$O(n + |\Sigma|)$。 下面介绍更快的做法，时间复杂度可以视作线性。 举例说明。为方便描述，假设字母表只有 $`a'$ 到 $`d'$ 四种字母。 1. 统计每种字母的出现次数 $freq$，假设为 $[6,8,4,2]$。 2. 复制一份 $f = freq$，将 $f$ 从小到大排序，得 $f=[2,4,6,8]$。 3. 设问号的个数 $q=5$。按照方法一的做法，我们实际上要找到一个最小的数 $limit$，把小于 $limit$ 的出现次数改成 $limit$。
     * 时间复杂度：O(n + ／\Sigma／log ／\Sigma／)，其中 n 为 s 的长度，／\Sigma／ 为字符集合的大小，本题字符均为小写字母，所以 ／\Sigma／=26。 空间复杂度：O(n + ／\Sigma／)，或者 O(／\Sigma／)，如果可以像 C++ 那样原地修改的话。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/126/c/README.md
     */
    public static class Method2 {
        public static class Solution {
            public String minimizeStringValue(String S) {
                char[] s = S.toCharArray();
                int[] freq = new int[27];
                freq[26] = Integer.MAX_VALUE / 26; // 哨兵
                int q = 0;
                for (char c : s) {
                    if (c != '?') {
                        // 1. freq 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        freq[c - 'a']++;
                    } else {
                        // 2. 样例 1 中，观察本行执行后 q 的变化（节选）  1 → 2 → 3。
                        q++;
                    }
                }

                int[] f = freq.clone();
                // 3. 先确定 f 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
                Arrays.sort(f);

                int limit, extra;
                for (int i = 1; ; i++) {
                    int sum = i * (f[i] - f[i - 1]);
                    if (q <= sum) {
                        limit = f[i - 1] + q / i;
                        extra = q % i;
                        break;
                    }
                    q -= sum;
                }

                int[] target = freq.clone();
                for (int j = 0; j < 26; j++) {
                    if (freq[j] > limit) {
                        continue;
                    }
                    target[j] = limit;
                    if (extra > 0) { // 还可以多分配一个
                        extra--;
                        // 4. target 以 j 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        target[j]++;
                    }
                }

                int j = 0;
                for (int i = 0; i < s.length; i++) {
                    if (s[i] != '?') {
                        continue;
                    }
                    while (freq[j] == target[j]) {
                        j++;
                    }
                    freq[j]++;
                    s[i] = (char) ('a' + j);
                }
                return new String(s);
            }
        }
    }


    /**
     * 解法 3 · 计数表
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3001_3100/s3081_replace_question_marks_in_string_to_minimize_its_value/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public String minimizeStringValue(String s) {
                int n = s.length();
                int time = 0;
                int[] count = new int[26];
                int[] res = new int[26];
                char[] str = s.toCharArray();
                for (char c : str) {
                    if (c != '?') {
                        // 1. count 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        count[c - 'a']++;
                    } else {
                        // 2. 样例 1 中，观察本行执行后 time 的变化（节选）  1 → 2 → 3。
                        time++;
                    }
                }
                // 3. 给 minTime 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int minTime = Integer.MAX_VALUE;
                for (int i = 0; i < 26; i++) {
                    // 4. minTime 是滚动维护的历史最小值。新候选 count[i] 不能改进时保留原值。
                    minTime = Math.min(minTime, count[i]);
                }
                while (time > 0) {
                    for (int j = 0; j < 26; j++) {
                        if (count[j] == minTime) {
                            res[j]++;
                            count[j]++;
                            time--;
                        }
                        if (time == 0) {
                            break;
                        }
                    }
                    minTime++;
                }
                int start = 0;
                for (int i = 0; i < n; i++) {
                    if (str[i] == '?') {
                        while (res[start] == 0) {
                            start++;
                        }
                        str[i] = (char) ('a' + start);
                        res[start]--;
                    }
                }
                return new String(str);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3081, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3081,\"name\":\"minimizeStringValue\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"???\"],\"expected\":\"abc\"},{\"inputs\":[\"a?a?\"],\"expected\":\"abac\"}]}";
}
