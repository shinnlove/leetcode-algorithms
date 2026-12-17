package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 710 · 黑名单中的随机数 / Random Pick with Blacklist · Hard
 * 配套笔记  ../LT_0710_二分查找_黑名单中的随机数.md
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1975
 * https://leetcode.cn/problems/random-pick-with-blacklist/
 * 哈希表、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0710.Random%20Pick%20with%20Blacklist/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/710.%20Random%20Pick%20with%20Blacklist
 */
public class LT0710RandomPickWithBlacklist {
    /**
     * 解法 1 · 哈希表
     * 要从 $[0, n)$ 中等概率抽取不在黑名单中的整数， $n$ 很大而黑名单相对较短，每次现场扫描或拒绝采样都可能反复撞上黑名单。 合法整数恰好有 $k=n-|B|$ 个。若能把 $[0, k)$ 中「被拉黑」的位置一一映射到 $[k, n)$ 中的白名单，则只需在 $[0, k)$ 上均匀取数，再按映射替换即可。 预处理时把黑名单放入集合，从 $i=k$ 起跳过黑名单，将每个小于 $k$ 的黑名单值映到下一个可用的大号。 $pick$ 时取 $x\in[0,k)$，查表得 $d.get(x,x)$。
     * B 个黑名单项。哈希重映射预处理期望 O(B)，pick 期望 O(1)，存储 O(B)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0710.Random%20Pick%20with%20Blacklist/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Map<Integer, Integer> d = new HashMap<>();
            private Random rand = new Random();
            private int k;

            public Solution(int n, int[] blacklist) {
                k = n - blacklist.length;
                int i = k;
                Set<Integer> black = new HashSet<>();
                for (int b : blacklist) {
                    black.add(b);
                }
                for (int b : blacklist) {
                    // 边界自测  令 b 恰好等于 k，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (b < k) {
                        while (black.contains(i)) {
                            ++i;
                        }
                        d.put(b, i++);
                    }
                }
            }

            public int pick() {
                int x = rand.nextInt(k);
                return d.getOrDefault(x, x);
            }
        }

        /**
         * Your Solution object will be instantiated and called as such:
         * Solution obj = new Solution(n, blacklist);
         * int param_1 = obj.pick();
         */
    }

    /**
     * 解法 2 · 哈希计数
     * 时间 Constructor pick(): O(／blacklist／)，空间 O(／blacklist／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/710.%20Random%20Pick%20with%20Blacklist
     */
    public static class Method2 {
        public static class Solution {
          public Solution(int n, int[] blacklist) {
            validRange = n - blacklist.length;

            for (final int b : blacklist)
              map.put(b, -1);

            int maxAvailable = n - 1;

            for (final int b : blacklist)
              // 边界自测  令 b 恰好等于 validRange，不会进入这一分支。若改变比较符号，最小反例是什么？
              if (b < validRange) {
                // Find the slot that haven't been used.
                while (map.containsKey(maxAvailable))
                  --maxAvailable;
                map.put(b, maxAvailable--);
              }
          }

          public int pick() {
            final int num = rand.nextInt(validRange);
            return map.getOrDefault(num, num);
          }

          private int validRange;
          private Map<Integer, Integer> map = new HashMap<>();
          private Random rand = new Random();
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(710, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":710,\"name\":\"Solution\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"Solution\",\"pick\",\"pick\",\"pick\",\"pick\",\"pick\",\"pick\",\"pick\"],[[7,[2,3,5]],[],[],[],[],[],[],[]]],\"expected\":[null,0,4,1,6,1,0,4]}]}";
}
