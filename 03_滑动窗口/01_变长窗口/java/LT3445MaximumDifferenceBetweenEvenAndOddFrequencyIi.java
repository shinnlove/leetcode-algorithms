package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;
import java.util.Arrays;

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
 * LeetCode 3445 · 奇偶频次间的最大差值 II / Maximum Difference Between Even and Odd Frequency II · Hard
 * 配套笔记  ../LT_3445_滑动窗口_奇偶频次间的最大差值_II.md
 * 手算样例 1（参数列表 → 参考结果）  ["12233",4] → -1
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1108
 * https://leetcode.cn/problems/maximum-difference-between-even-and-odd-frequency-ii/
 * 枚举字符对 + 滑动窗口 + 前缀状态压缩、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3445.Maximum%20Difference%20Between%20Even%20and%20Odd%20Frequency%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3445.%20Maximum%20Difference%20Between%20Even%20and%20Odd%20Frequency%20II
 */
public class LT3445MaximumDifferenceBetweenEvenAndOddFrequencyIi {
    public int maxDifference(String S, int k) {
        return new Method1.Solution().maxDifference(S, k);
    }

    public int maxDifferenceV2(String s, int k) {
        return new Method2.Solution().maxDifference(s, k);
    }

    /**
     * 解法 1 · 枚举字符对 + 滑动窗口 + 前缀状态压缩
     * 与 I 不同，这里要在长度至少为 $k$ 的子串上最大化「奇数频次 $a$ 减偶数频次 $b$」。字符只有五种，但子串有 $O(n^2)$ 个。 差 $f_a-f_b$ 是前缀计数之差。奇偶约束把前缀状态压成两位，滑动左端即可查询最小的 $preA-preB$。 枚举有序对 $(a,b)$，右端前进并在长度与 $b$ 的次数足够时收左端，用 $t[2][2]$ 存各奇偶的最小前缀差，再与当前 $curA-curB$ 组合。
     * 时间复杂度 O(n／\Sigma／^2)，空间复杂度 O(1)。其中 n 为字符串 s 的长度，而 ／\Sigma／ 为字符集大小（本题为 5）。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3445.Maximum%20Difference%20Between%20Even%20and%20Odd%20Frequency%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxDifference(String S, int k) {
                char[] s = S.toCharArray();
                int n = s.length;
                final int inf = Integer.MAX_VALUE / 2;
                // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ans = -inf;
                for (int a = 0; a < 5; ++a) {
                    for (int b = 0; b < 5; ++b) {
                        if (a == b) {
                            continue;
                        }
                        int curA = 0, curB = 0;
                        int preA = 0, preB = 0;
                        int[][] t = {{inf, inf}, {inf, inf}};
                        for (int l = -1, r = 0; r < n; ++r) {
                            curA += s[r] == '0' + a ? 1 : 0;
                            curB += s[r] == '0' + b ? 1 : 0;
                            // 2. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
                            while (r - l >= k && curB - preB >= 2) {
                                t[preA & 1][preB & 1] = Math.min(t[preA & 1][preB & 1], preA - preB);
                                ++l;
                                // 3. 样例 1 中，观察本行执行后 preA 的变化（节选）  0 → 0 → 0 → 0。
                                preA += s[l] == '0' + a ? 1 : 0;
                                preB += s[l] == '0' + b ? 1 : 0;
                            }
                            // 4. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                            ans = Math.max(ans, curA - curB - t[curA & 1 ^ 1][curB & 1]);
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 时间 O(20n) = O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3445.%20Maximum%20Difference%20Between%20Even%20and%20Odd%20Frequency%20II
     */
    public static class Method2 {
        public static class Solution {
          public int maxDifference(String s, int k) {
            // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int ans = Integer.MIN_VALUE;

            for (Pair<Character, Character> pair : getPermutations()) {
              final char a = pair.getKey();
              final char b = pair.getValue();

              // minDiff[parityA][parityB] := min(a - b) of all valid windows with
              // parityA and parityB
              int[][] minDiff = new int[2][2];
              Arrays.stream(minDiff).forEach(A -> Arrays.fill(A, Integer.MAX_VALUE / 2));
              // prefixA[i] := the number of 'a's in s[0..i)
              List<Integer> prefixA = new ArrayList<>(List.of(0));
              // prefixB[i] := the number of 'b's in s[0..i)
              List<Integer> prefixB = new ArrayList<>(List.of(0));
              for (int l = 0, r = 0; r < s.length(); ++r) {
                // 2. 样例 1 中，观察本行执行后 prefixA 的变化（节选）  [0,0] → [0,0,0] → [0,0,0,0] → [0,0,0,0,0]。
                prefixA.add(prefixA.get(prefixA.size() - 1) + (s.charAt(r) == a ? 1 : 0));
                prefixB.add(prefixB.get(prefixB.size() - 1) + (s.charAt(r) == b ? 1 : 0));
                // 3. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                while (r - l + 1 >= k &&                                   // the window size >= k
                       prefixA.get(l) < prefixA.get(prefixA.size() - 1) && // the number of 'a's > 0
                       prefixB.get(l) < prefixB.get(prefixB.size() - 1)) { // the number of 'b's > 0
                  minDiff[prefixA.get(l) % 2][prefixB.get(l) % 2] = Math.min(
                      minDiff[prefixA.get(l) % 2][prefixB.get(l) % 2], prefixA.get(l) - prefixB.get(l));
                  ++l;
                }
                // 4. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = Math.max(ans, (prefixA.get(prefixA.size() - 1) - prefixB.get(prefixB.size() - 1)) -
                                        minDiff[1 - prefixA.get(prefixA.size() - 1) % 2]
                                               [prefixB.get(prefixB.size() - 1) % 2]);
              }
            }

            return ans;
          }

          private List<Pair<Character, Character>> getPermutations() {
            List<Pair<Character, Character>> permutations = new ArrayList<>();
            for (final char a : "01234".toCharArray())
              for (final char b : "01234".toCharArray())
                if (a != b)
                  permutations.add(new Pair<>(a, b));
            return permutations;
          }
        }
    }


    /**
     * 解法 3 · 二维状态表、递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3401_3500/s3445_maximum_difference_between_even_and_odd_frequency_ii/Solution.java
     */
    public static class Method3 {
        @SuppressWarnings("java:S135")
        public static class Solution {
            public int maxDifference(String s, int k) {
                int n = s.length();
                int[][] pre = new int[5][n];
                int[][] closestRight = new int[5][n];
                for (int x = 0; x < 5; x++) {
                    Arrays.fill(closestRight[x], n);
                    for (int i = 0; i < n; i++) {
                        // 1. 样例 1 中，观察本行执行后 num 的变化（节选）  1 → 2 → 2 → 3。
                        int num = s.charAt(i) - '0';
                        pre[x][i] = (num == x) ? 1 : 0;
                        if (i > 0) {
                            pre[x][i] += pre[x][i - 1];
                        }
                    }
                    for (int i = n - 1; i >= 0; i--) {
                        int num = s.charAt(i) - '0';
                        if (i < n - 1) {
                            closestRight[x][i] = closestRight[x][i + 1];
                        }
                        if (num == x) {
                            closestRight[x][i] = i;
                        }
                    }
                }
                // 2. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ans = Integer.MIN_VALUE;
                for (int a = 0; a <= 4; a++) {
                    for (int b = 0; b <= 4; b++) {
                        if (a != b) {
                            // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                            ans = Math.max(ans, go(k, a, b, pre, closestRight, n));
                        }
                    }
                }
                return ans;
            }

            private int go(int k, int odd, int even, int[][] pre, int[][] closestRight, int n) {
                int[][][] suf = new int[2][2][n];
                for (int[][] arr2D : suf) {
                    for (int[] arr : arr2D) {
                        Arrays.fill(arr, Integer.MIN_VALUE);
                    }
                }
                for (int endIdx = 0; endIdx < n; endIdx++) {
                    int oddParity = pre[odd][endIdx] % 2;
                    int evenParity = pre[even][endIdx] % 2;
                    if (pre[odd][endIdx] > 0 && pre[even][endIdx] > 0) {
                        suf[oddParity][evenParity][endIdx] = pre[odd][endIdx] - pre[even][endIdx];
                    }
                }
                for (int oddParity = 0; oddParity < 2; oddParity++) {
                    for (int evenParity = 0; evenParity < 2; evenParity++) {
                        for (int endIdx = n - 2; endIdx >= 0; endIdx--) {
                            suf[oddParity][evenParity][endIdx] =
                                    Math.max(
                                            suf[oddParity][evenParity][endIdx],
                                            suf[oddParity][evenParity][endIdx + 1]);
                        }
                    }
                }
                int ans = Integer.MIN_VALUE;
                for (int startIdx = 0; startIdx < n; startIdx++) {
                    int minEndIdx = startIdx + k - 1;
                    if (minEndIdx >= n) {
                        break;
                    }
                    int oddBelowI = (startIdx == 0 ? 0 : pre[odd][startIdx - 1]);
                    int evenBelowI = (startIdx == 0 ? 0 : pre[even][startIdx - 1]);
                    int goodOddParity = (oddBelowI + 1) % 2;
                    int goodEvenParity = evenBelowI % 2;
                    int query =
                            Math.max(
                                    Math.max(startIdx + k - 1, closestRight[odd][startIdx]),
                                    closestRight[even][startIdx]);
                    if (query >= n) {
                        continue;
                    }
                    int val = suf[goodOddParity][goodEvenParity][query];
                    if (val == Integer.MIN_VALUE) {
                        continue;
                    }
                    ans = Math.max(ans, val - oddBelowI + evenBelowI);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3445, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3445,\"name\":\"maxDifference\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"12233\",4],\"expected\":-1},{\"inputs\":[\"1122211\",3],\"expected\":1},{\"inputs\":[\"110\",3],\"expected\":-1}]}";
}
