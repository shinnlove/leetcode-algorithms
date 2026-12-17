package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;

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
 * LeetCode 3170 · 删除星号以后字典序最小的字符串 / Lexicographically Minimum String After Removing Stars · Medium
 * 配套笔记  ../LT_3170_栈与队列_删除星号以后字典序最小的字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["aaba*"] → "aab"
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #863
 * https://leetcode.cn/problems/lexicographically-minimum-string-after-removing-stars/
 * 按字符记录下标、逐项迭代、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3170.Lexicographically%20Minimum%20String%20After%20Removing%20Stars/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3170.%20Lexicographically%20Minimum%20String%20After%20Removing%20Stars
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/400/c/README.md
 */
public class LT3170LexicographicallyMinimumStringAfterRemovingStars {
    public String clearStars(String s) {
        return new Method1.Solution().clearStars(s);
    }

    public String clearStarsV2(String s) {
        return new Method2.Solution().clearStars(s);
    }

    public String clearStarsV3(String S) {
        return new Method3.Solution().clearStars(S);
    }

    /**
     * 解法 1 · 按字符记录下标
     * 每个 `*` 删除自身以及其左侧字典序最小且最靠右的字母。优先队列可以做，但要同时记下落点以便最后重建。 按字母分桶存下标，遇到星号时从 `a` 扫到 `z` 弹出该桶最后一个下标，即最小字母的最右出现。 用 $rem$ 标记删除，最后按原序拼接未删字符。每颗星最多看 $26$ 个桶。 我们定义一个数组 $g$，用于记录每个字符的下标列表，定义一个长度为 $n$ 的布尔数组 $rem$，用于记录每个字符是否需要删除。 遍历字符串 $s$： 如果当前字符是星号，我们就需要删除它，因此我们将 $rem[i]$ 标记为已删除。同时，我们需要删除此时字典序最小且下标最大的字符。我们从小到大遍历 $26$ 个小写字母，如果 $g[a]$ 不为空，我们就删除 $g[a]$ 中的最后一个下标，并将 $rem$ 中对应的下标置为已删除。 如果当前字符不是星号，我们就将当前字符的下标加入 $g$ 中。 最后，我们遍历 $s$，将未删除的字符拼接起来即可。
     * 时间复杂度 O(n／\Sigma／)，空间复杂度 O(n)。其中 n 为字符串 s 的长度，而 ／\Sigma／ 为字符集大小，本题中 ／\Sigma／ = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3170.Lexicographically%20Minimum%20String%20After%20Removing%20Stars/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String clearStars(String s) {
                // 每个 * 删除自身以及其左侧字典序最小且最靠右的字母。优先队列可以做，但要同时记下落点以便最后重建。 按字母分桶存下标，遇到星号时从 a 扫到 z 弹出该桶最后一个下标，即最小字母的最右出现。 用 rem 标记删除，最后按原序拼接未删字符。每颗星最多看 26 个桶。
                Deque<Integer>[] g = new Deque[26];
                Arrays.setAll(g, k -> new ArrayDeque<>());
                int n = s.length();
                boolean[] rem = new boolean[n];
                for (int i = 0; i < n; ++i) {
                    if (s.charAt(i) == '*') {
                        rem[i] = true;
                        for (int j = 0; j < 26; ++j) {
                            if (!g[j].isEmpty()) {
                                rem[g[j].pop()] = true;
                                break;
                            }
                        }
                    } else {
                        g[s.charAt(i) - 'a'].push(i);
                    }
                }
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < n; ++i) {
                    if (!rem[i]) {
                        sb.append(s.charAt(i));
                    }
                }
                return sb.toString();
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3170.%20Lexicographically%20Minimum%20String%20After%20Removing%20Stars
     */
    public static class Method2 {
        public static class Solution {
          public String clearStars(String s) {
            StringBuilder sb = new StringBuilder(s);
            List<Integer>[] buckets = new List[26];

            for (int i = 0; i < 26; ++i)
              buckets[i] = new ArrayList<>();

            for (int i = 0; i < s.length(); ++i)
              if (s.charAt(i) == '*') {
                sb.setCharAt(i, ' ');
                int j = 0;
                while (buckets[j].isEmpty())
                  ++j;
                sb.setCharAt(buckets[j].remove(buckets[j].size() - 1), ' ');
              } else {
                buckets[s.charAt(i) - 'a'].add(i);
              }

            return sb.toString().replaceAll(" ", "");
          }
        }
    }

    /**
     * 解法 3 · 排序
     * 每次操作，我们要去掉 $*$ 左边最小的字母。 如果有多个相同字母，去掉哪个？去掉更靠左的，还是更靠右的？ 比如示例 1，$s=aaba*$： - 去掉 $s[0]$ 或者 $s[1]$，结果为 $aba$。 - 去掉 $s[3]$，结果为 $aab$。 可以发现，如果去掉的字母靠左，那么会让更大的字母往左移，字典序更大；如果去掉的字母靠右，那么前面会保留更多更小的字母，字典序更小。 核心思路：每次操作应当去掉最小字母中靠后的字母。 从左到右遍历 $s$，用 $26$ 个栈记录遍历过的每种字母的下标。 遇到 $*$，弹出最小字母栈（第一个非空栈）的栈顶。 最后把剩余下标对应的字母按顺序串起来，即为答案。
     * 时间复杂度：O(n／\Sigma／ + nlog n)，其中 n 是 s 的长度，／\Sigma／=26 是字符集合的大小。 空间复杂度：O(n+／\Sigma／)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/400/c/README.md
     */
    public static class Method3 {
        public static class Solution {
            public String clearStars(String S) {
                char[] s = S.toCharArray();
                List<Integer>[] stacks = new ArrayList[26];
                Arrays.setAll(stacks, i -> new ArrayList<>());
                for (int i = 0; i < s.length; i++) {
                    if (s[i] != '*') {
                        stacks[s[i] - 'a'].add(i);
                        continue;
                    }
                    // 找第一个非空栈，即为最小字母
                    for (List<Integer> st : stacks) {
                        if (!st.isEmpty()) {
                            st.removeLast();
                            break;
                        }
                    }
                }

                List<Integer> idx = new ArrayList<>();
                for (List<Integer> st : stacks) {
                    idx.addAll(st);
                }
                Collections.sort(idx);

                StringBuilder ans = new StringBuilder(idx.size());
                for (int i : idx) {
                    ans.append(s[i]);
                }
                return ans.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3170, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3170,\"name\":\"clearStars\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aaba*\"],\"expected\":\"aab\"},{\"inputs\":[\"abc\"],\"expected\":\"abc\"}]}";
}
