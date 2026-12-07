package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 3545 · 不同字符数量最多为 K 时的最少删除数 / Minimum Deletions for At Most K Distinct Characters · Easy
 * 15_贪心 / 01_局部选择与证明 · 全局 #1161
 * https://leetcode.cn/problems/minimum-deletions-for-at-most-k-distinct-characters/
 * 计数 + 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3545.Minimum%20Deletions%20for%20At%20Most%20K%20Distinct%20Characters/README.md
 */
public class LT3545MinimumDeletionsForAtMostKDistinctCharacters {
    public int minDeletion(String s, int k) {
        return new Method1.Solution().minDeletion(s, k);
    }

    /**
     * 解法 1 · 计数 + 贪心
     * 至多保留 $k$ 种不同字符，删除次数等于丢掉的那些字符的出现次数之和。为使删除最少，应丢掉频次最小的若干种。 计数后将频次数组排序，累加除最大 $k$ 个以外的值。字符集大小为 $26$，排序可视为常数。
     * 时间复杂度 O(／\Sigma／ log ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 ／\Sigma／ 是字符集的大小，本题中 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3545.Minimum%20Deletions%20for%20At%20Most%20K%20Distinct%20Characters/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minDeletion(String s, int k) {
                int[] cnt = new int[26];
                for (char c : s.toCharArray()) {
                    ++cnt[c - 'a'];
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(cnt);
                int ans = 0;
                for (int i = 0; i + k < 26; ++i) {
                    ans += cnt[i];
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 排序、哈希计数
     * 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 O(n)，空间 O(26) = O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3545.%20Minimum%20Deletions%20for%20At%20Most%20K%20Distinct%20Characters
     */
    public static class Method2 {
        public static class Solution {
          public int minDeletion(String s, int k) {
            Map<Character, Integer> count = new HashMap<>();

            for (final char c : s.toCharArray())
              count.merge(c, 1, Integer::sum);

            if (count.size() <= k)
              return 0;

            List<Integer> freqs = new ArrayList<>(count.values());
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            Collections.sort(freqs);
            return freqs.subList(0, freqs.size() - k).stream().mapToInt(Integer::intValue).sum();
          }
        }
    }

    /**
     * 解法 3 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return count` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3501_3600/s3545_minimum_deletions_for_at_most_k_distinct_characters/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int minDeletion(String s, int k) {
                int n = s.length();
                int count = 0;
                int[] carr = new int[26];
                for (int i = 0; i < n; i++) {
                    char ch = s.charAt(i);
                    carr[ch - 'a']++;
                }
                int dischar = 0;
                for (int i = 0; i < 26; i++) {
                    if (carr[i] > 0) {
                        dischar++;
                    }
                }
                while (dischar > k) {
                    int minF = Integer.MAX_VALUE;
                    int idx = -1;
                    for (int i = 0; i < 26; i++) {
                        if ((carr[i] > 0) && minF > carr[i]) {
                            minF = carr[i];
                            idx = i;
                        }
                    }
                    count += minF;
                    carr[idx] = 0;
                    dischar--;
                }
                return count;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3545, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3545,\"name\":\"minDeletion\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abc\",2],\"expected\":1},{\"inputs\":[\"aabb\",2],\"expected\":0},{\"inputs\":[\"yyyzz\",1],\"expected\":2}]}";
}
