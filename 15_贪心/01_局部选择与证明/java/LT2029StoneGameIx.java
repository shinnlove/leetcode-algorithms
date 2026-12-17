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
 * LeetCode 2029 · 石子游戏 IX / Stone Game IX · Medium
 * 配套笔记  ../LT_2029_贪心_石子游戏_IX.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,1]] → true
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1342
 * https://leetcode.cn/problems/stone-game-ix/
 * 贪心 + 分情况讨论、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2029.Stone%20Game%20IX/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2029.%20Stone%20Game%20IX
 */
public class LT2029StoneGameIx {
    public boolean stoneGameIX(int[] stones) {
        return new Method1.Solution().stoneGameIX(stones);
    }

    public boolean stoneGameIXV2(int[] stones) {
        return new Method2.Solution().stoneGameIX(stones);
    }

    /**
     * 解法 1 · 贪心 + 分情况讨论
     * 胜负只与价值和模 $3$ 有关， $n ≤ 10^5$ 不能模拟到取完。余 $0$ 不改变当前模，可穿插使用；先手第一枚不能取 $0$。 先手选 $1$ 后，最优序列为 $1,1,2,1,2,\ldots$（对称地从 $2$ 开始）。把余 $0$ 的个数计入回合长度后，若总回合为奇数且两种非零余数尚未耗尽成平局，则先手胜。 对 $cnt$ 与对调后的 $(cnt[0],cnt[2],cnt[1])$ 各判定一次，存在一种开局即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 stones 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2029.Stone%20Game%20IX/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean stoneGameIX(int[] stones) {
                int[] c1 = new int[3];
                for (int x : stones) {
                    // 1. c1 以 x % 3 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    c1[x % 3]++;
                }
                int[] c2 = {c1[0], c1[2], c1[1]};
                return check(c1) || check(c2);
            }

            private boolean check(int[] cnt) {
                if (--cnt[1] < 0) {
                    return false;
                }
                int r = 1 + Math.min(cnt[1], cnt[2]) * 2 + cnt[0];
                if (cnt[1] > cnt[2]) {
                    // 2. cnt 以 1 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    --cnt[1];
                    ++r;
                }
                return r % 2 == 1 && cnt[1] != cnt[2];
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 时间 O(n)，空间 O(3) = O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2029.%20Stone%20Game%20IX
     */
    public static class Method2 {
        public static class Solution {
          public boolean stoneGameIX(int[] stones) {
            int[] count = new int[3];

            for (final int stone : stones)
              // count 以 stone % 3 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
              ++count[stone % 3];

            if (count[0] % 2 == 0)
              return Math.min(count[1], count[2]) > 0;
            return Math.abs(count[1] - count[2]) > 2;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2029, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2029,\"name\":\"stoneGameIX\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1]],\"expected\":true},{\"inputs\":[[2]],\"expected\":false},{\"inputs\":[[5,1,2,4,3]],\"expected\":false}]}";
}
