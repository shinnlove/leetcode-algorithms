package com.shinnlove.springall.algorithm.leetcode.dp_11.mask;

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
 * LeetCode 691 · 贴纸拼词 / Stickers to Spell Word · Hard
 * 配套笔记  ../LT_0691_动态规划_贴纸拼词.md
 * 手算样例 1（参数列表 → 参考结果）  [["with","example","science"],"thehat"] → 3
 * 自测  为每一位写出对应对象。用只有一个置位的状态检验加入、移出或覆盖操作。
 * 11_动态规划 / 12_状态压缩 · 全局 #1424
 * https://leetcode.cn/problems/stickers-to-spell-word/
 * BFS + 状态压缩、动态规划 (自顶向下) - I、动态规划 (自顶向下) - II
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0691.Stickers%20to%20Spell%20Word/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stickers-to-spell-word.md
 */
public class LT0691StickersToSpellWord {
    public int minStickers(String[] stickers, String target) {
        return new Method1.Solution().minStickers(stickers, target);
    }

    public int minStickersV2(String[] stickers, String target) {
        return new Method2.Solution().minStickers(stickers, target);
    }

    public int minStickersV3(String[] stickers, String target) {
        return new Method3.Solution().minStickers(stickers, target);
    }

    /**
     * 解法 1 · BFS + 状态压缩
     * $target$ 长度 $≤ 15$，每张贴纸可重复使用。对贴纸次数做搜索会重复同一「已拼出集合」。 用二进制表示 $target$ 各位是否已覆盖。从 $0$ 做 BFS，每层尝试每张贴纸把未覆盖字母尽量填上。到达全集的层数即最少贴纸数。
     * 时间复杂度 O(2^n m(l + n))，空间复杂度 O(2^n)。其中 n 是字符串 target 的长度，而 m 和 l 分别是贴纸的数量和贴纸的平均长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0691.Stickers%20to%20Spell%20Word/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minStickers(String[] stickers, String target) {
                int n = target.length();
                Deque<Integer> q = new ArrayDeque<>();
                q.offer(0);
                boolean[] vis = new boolean[1 << n];
                vis[0] = true;
                for (int ans = 0; !q.isEmpty(); ++ans) {
                    for (int m = q.size(); m > 0; --m) {
                        int cur = q.poll();
                        if (cur == (1 << n) - 1) {
                            return ans;
                        }
                        for (String s : stickers) {
                            int[] cnt = new int[26];
                            // 1. 样例 1 中，观察本行执行后 nxt 的变化（节选）  0 → 0 → 0 → 3。
                            int nxt = cur;
                            for (char c : s.toCharArray()) {
                                ++cnt[c - 'a'];
                            }
                            for (int i = 0; i < n; ++i) {
                                int j = target.charAt(i) - 'a';
                                if ((cur >> i & 1) == 0 && cnt[j] > 0) {
                                    --cnt[j];
                                    // 2. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                                    nxt |= 1 << i;
                                }
                            }
                            if (!vis[nxt]) {
                                vis[nxt] = true;
                                q.offer(nxt);
                            }
                        }
                    }
                }
                return -1;
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (自顶向下) - I
     * We need to find the minimum number of stickers to spell the target string, where each sticker can be used multiple times. This is a classic memoization problem where we track which characters from the target still need to be covered. At each step, we pick a sticker that can help (contains the first remaining character) and recursively solve for the remaining characters.
     * 时间: O(m * k *2 ^ n) 空间: O(m * k + 2 ^ n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stickers-to-spell-word.md
     */
    public static class Method2 {
        public static class Solution {
            private List<Map<Character, Integer>> stickCount;
            private Map<String, Integer> dp;

            public int minStickers(String[] stickers, String target) {
                stickCount = new ArrayList<>();
                dp = new HashMap<>();

                for (String s : stickers) {
                    Map<Character, Integer> countMap = new HashMap<>();
                    for (char c : s.toCharArray()) {
                        // 1. 查 countMap 时，键 c 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        countMap.put(c, countMap.getOrDefault(c, 0) + 1);
                    }
                    stickCount.add(countMap);
                }

                int res = dfs(target, new HashMap<>());
                return res == Integer.MAX_VALUE ? -1 : res;
            }

            private int dfs(String t, Map<Character, Integer> stick) {
                if (t.isEmpty()) return 0;
                if (dp.containsKey(t)) return dp.get(t);

                // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  0 → 1 → 1 → 1。
                int res = stick.isEmpty() ? 0 : 1;
                StringBuilder remainT = new StringBuilder();

                for (char c : t.toCharArray()) {
                    if (stick.containsKey(c) && stick.get(c) > 0) {
                        stick.put(c, stick.get(c) - 1);
                    } else {
                        remainT.append(c);
                    }
                }

                if (remainT.length() > 0) {
                    // 3. 给 used 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                    int used = Integer.MAX_VALUE;
                    for (Map<Character, Integer> s : stickCount) {
                        if (!s.containsKey(remainT.charAt(0))) continue;
                        int curr = dfs(remainT.toString(), new HashMap<>(s));
                        if (curr != Integer.MAX_VALUE) {
                            // 4. used 是滚动维护的历史最小值。新候选 curr 不能改进时保留原值。
                            used = Math.min(used, curr);
                        }
                    }
                    dp.put(remainT.toString(), used);
                    if (used != Integer.MAX_VALUE && res != Integer.MAX_VALUE) {
                        res += used;
                    } else {
                        res = Integer.MAX_VALUE;
                    }
                }

                return res;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下) - II
     * This approach improves on the previous one by sorting the target string. When we sort the target, strings with the same character composition map to the same state, reducing the number of unique states. Instead of tracking the exact order of remaining characters, we only care about which characters and how many of each are needed.
     * 时间: O(m * k *2 ^ n) 空间: O(m * k + 2 ^ n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stickers-to-spell-word.md
     */
    public static class Method3 {
        public static class Solution {
            private Map<String, Integer> dp = new HashMap<>();
            private List<Map<Character, Integer>> stickCount = new ArrayList<>();

            public int minStickers(String[] stickers, String target) {
                dp.put("", 0);
                for (String s : stickers) {
                    Map<Character, Integer> counter = new HashMap<>();
                    for (char c : s.toCharArray()) {
                        // 1. 查 counter 时，键 c 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        counter.put(c, counter.getOrDefault(c, 0) + 1);
                    }
                    stickCount.add(counter);
                }
                char[] targetArray = target.toCharArray();
                // 2. 直接重排 targetArray 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(targetArray);
                target = new String(targetArray);

                int ans = dfs(target);
                return ans == Integer.MAX_VALUE ? -1 : ans;
            }

            private int dfs(String t) {
                if (dp.containsKey(t)) {
                    return dp.get(t);
                }

                Map<Character, Integer> tarMp = new HashMap<>();
                for (char c : t.toCharArray()) {
                    // 3. 查 tarMp 时，键 c 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    tarMp.put(c, tarMp.getOrDefault(c, 0) + 1);
                }

                int res = Integer.MAX_VALUE;
                for (Map<Character, Integer> s : stickCount) {
                    if (!s.containsKey(t.charAt(0))) {
                        continue;
                    }

                    StringBuilder remainT = new StringBuilder();
                    for (Map.Entry<Character, Integer> entry : tarMp.entrySet()) {
                        char c = entry.getKey();
                        // 4. 样例 1 中，观察本行执行后 need 的变化（节选）  0 → 2 → -1 → 2。
                        int need = entry.getValue() - s.getOrDefault(c, 0);
                        for (int i = 0; i < Math.max(0, need); i++) {
                            remainT.append(c);
                        }
                    }
                    char[] remainArray = remainT.toString().toCharArray();
                    Arrays.sort(remainArray);
                    int cur = dfs(new String(remainArray));
                    if (cur == Integer.MAX_VALUE) cur--;
                    res = Math.min(res, 1 + cur);
                }

                dp.put(t, res);
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(691, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":691,\"name\":\"minStickers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"with\",\"example\",\"science\"],\"thehat\"],\"expected\":3},{\"inputs\":[[\"notice\",\"possible\"],\"basicbasic\"],\"expected\":-1}]}";
}
