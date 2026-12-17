package com.shinnlove.springall.algorithm.leetcode.heap_09.greedy;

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
 * LeetCode 767 · 重构字符串 / Reorganize String · Medium
 * 配套笔记  ../LT_0767_堆与TopK_重构字符串.md
 * 当前最高频字符不能与上一个相同，用堆或隔位填充。
 * 手算样例 1（参数列表 → 参考结果）  ["aab"] → "aba"
 * 自测  加入一个新候选后，若资源限制被打破，应当舍弃哪一个？用两个优先级相反的候选检验。
 * 09_堆与TopK / 04_堆辅助贪心 · 全局 #371
 * https://leetcode.cn/problems/reorganize-string/
 * 哈希表、贪心 + 哈希表 + 优先队列（大根堆）、Frequency Count
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0767.Reorganize%20String/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reorganize-string.md
 */
public class LT0767ReorganizeString {
    public String reorganizeString(String s) {
        return new Method1.Solution().reorganizeString(s);
    }

    public String reorganizeStringV2(String s) {
        return new Method2.Solution().reorganizeString(s);
    }

    public String reorganizeStringV3(String s) {
        return new Method3.Solution().reorganizeString(s);
    }

    /**
     * 解法 1 · 哈希表
     * 重排使相邻字符不同。若某字符超过 $⌈ n/2⌉$ 次则不可能。长度有限，先判断再隔位填充。 出现最多的字符先放在偶数下标，放满后从下标 $1$ 继续。这样最高频字符被尽量隔开。 按频次从大到小写入答案数组，越界则改到奇数位。 利用哈希表 cnt 统计字符串 s 中每个字符出现的次数。 若最大的出现次数 mx 大于 `(n + 1) / 2`，说明一定会存在两个相同字符相邻，直接返回 ''。 否则，按字符出现频率从大到小遍历，依次间隔 1 个位置填充字符。若位置大于等于 n，则重置为 1 继续填充。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
     * 时间 O(n+Σ log Σ)，辅助空间 O(n+Σ)，含构造用字符数组；Σ=26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0767.Reorganize%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String reorganizeString(String s) {
                // 重排使相邻字符不同。若某字符超过 \lceil n/2\rceil 次则不可能。长度有限，先判断再隔位填充。 出现最多的字符先放在偶数下标，放满后从下标 1 继续。这样最高频字符被尽量隔开。 按频次从大到小写入答案数组，越界则改到奇数位。
                int[] cnt = new int[26];
                int mx = 0;
                for (char c : s.toCharArray()) {
                    int t = c - 'a';
                    // cnt 以 t 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[t];
                    mx = Math.max(mx, cnt[t]);
                }
                int n = s.length();
                if (mx > (n + 1) / 2) {
                    return "";
                }
                int k = 0;
                for (int v : cnt) {
                    if (v > 0) {
                        ++k;
                    }
                }
                int[][] m = new int[k][2];
                k = 0;
                for (int i = 0; i < 26; ++i) {
                    if (cnt[i] > 0) {
                        m[k++] = new int[] {cnt[i], i};
                    }
                }
                Arrays.sort(m, (a, b) -> b[0] - a[0]);
                k = 0;
                StringBuilder ans = new StringBuilder(s);
                for (int[] e : m) {
                    int v = e[0], i = e[1];
                    while (v-- > 0) {
                        ans.setCharAt(k, (char) ('a' + i));
                        k += 2;
                        if (k >= n) {
                            k = 1;
                        }
                    }
                }
                return ans.toString();
            }
        }
    }

    /**
     * 解法 2 · 贪心 + 哈希表 + 优先队列（大根堆）
     * 隔位填充依赖「最多隔一个」这一特解。写成与「间隔 $k$」相同的堆+冷却队列，可复用到 $k=2$。 每次取当前剩余最多的字符，用过后进入长度为 $k$ 的队列，出队后再回堆。拼不出全长则失败。 先用哈希表 `cnt` 统计每个字母出现的次数，然后构建一个大根堆 `pq`，其中每个元素是一个 `(v, c)` 的元组，其中 `c` 是字母，`v` 是字母出现的次数。 重排字符串时，我们每次从堆顶弹出一个元素 `(v, c)`，将 `c` 添加到结果字符串中，并将 `(v-1, c)` 放入队列 `q` 中。当队列 `q` 的长度达到 $k$ （本题中 $k$ 为 2）及以上时，弹出队首元素，若此时 `v` 大于 0，则将队首元素放入堆中。循环，直至堆为空。 最后判断结果字符串的长度，若与 `s` 长度相等，则返回结果字符串，否则返回空串。
     * 时间复杂度 O(n log n)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0767.Reorganize%20String/README.md
     */
    public static class Method2 {
        public static class Solution {
            public String reorganizeString(String s) {
                // 隔位填充依赖「最多隔一个」这一特解。写成与「间隔 k」相同的堆+冷却队列，可复用到 k=2。 每次取当前剩余最多的字符，用过后进入长度为 k 的队列，出队后再回堆。拼不出全长则失败。
                return rearrangeString(s, 2);
            }

            public String rearrangeString(String s, int k) {
                int n = s.length();
                int[] cnt = new int[26];
                for (char c : s.toCharArray()) {
                    // 1. cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[c - 'a'];
                }
                PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[0] - a[0]);
                for (int i = 0; i < 26; ++i) {
                    if (cnt[i] > 0) {
                        pq.offer(new int[] {cnt[i], i});
                    }
                }
                Deque<int[]> q = new ArrayDeque<>();
                StringBuilder ans = new StringBuilder();
                while (!pq.isEmpty()) {
                    int[] p = pq.poll();
                    int v = p[0], c = p[1];
                    ans.append((char) ('a' + c));
                    q.offer(new int[] {v - 1, c});
                    if (q.size() >= k) {
                        // 2. 样例 1 中，观察本行执行后 p 的变化（节选）  [1,0] → [0,1]。
                        p = q.pollFirst();
                        if (p[0] > 0) {
                            pq.offer(p);
                        }
                    }
                }
                return ans.length() == n ? ans.toString() : "";
            }
        }
    }

    /**
     * 解法 3 · Frequency Count
     * To avoid adjacent duplicates, we should always place the most frequent remaining character, then the second most frequent. This greedy approach works because alternating between the two most common characters maximizes our ability to separate identical characters. If any character appears more than `(n + 1) / 2`, reorganization is impossible.
     * 时间: O(n) 空间:
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reorganize-string.md
     */
    public static class Method3 {
        public static class Solution {
            public String reorganizeString(String s) {
                int[] freq = new int[26];
                for (char c : s.toCharArray()) {
                    // 1. freq 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    freq[c - 'a']++;
                }

                int maxFreq = Arrays.stream(freq).max().getAsInt();
                if (maxFreq > (s.length() + 1) / 2) {
                    return "";
                }

                StringBuilder res = new StringBuilder();
                while (res.length() < s.length()) {
                    int maxIdx = findMaxIndex(freq);
                    char maxChar = (char) (maxIdx + 'a');
                    res.append(maxChar);
                    // 2. freq 以 maxIdx 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    freq[maxIdx]--;

                    if (freq[maxIdx] == 0) {
                        continue;
                    }

                    int tmp = freq[maxIdx];
                    freq[maxIdx] = Integer.MIN_VALUE;
                    int nextMaxIdx = findMaxIndex(freq);
                    char nextMaxChar = (char) (nextMaxIdx + 'a');
                    res.append(nextMaxChar);
                    freq[maxIdx] = tmp;
                    // 3. freq 以 nextMaxIdx 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    freq[nextMaxIdx]--;
                }

                return res.toString();
            }

            private int findMaxIndex(int[] freq) {
                int maxIdx = 0;
                for (int i = 1; i < freq.length; i++) {
                    if (freq[i] > freq[maxIdx]) {
                        maxIdx = i;
                    }
                }
                return maxIdx;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(767, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":767,\"name\":\"reorganizeString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aab\"],\"expected\":\"aba\"},{\"inputs\":[\"aaab\"],\"expected\":\"\"}]}";
}
