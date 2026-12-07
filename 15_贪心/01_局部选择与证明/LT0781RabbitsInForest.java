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
 * LeetCode 781 · 森林中的兔子 / Rabbits in Forest · Medium
 * 15_贪心 / 01_局部选择与证明 · 全局 #734
 * https://leetcode.cn/problems/rabbits-in-forest/
 * 贪心 + 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0781.Rabbits%20in%20Forest/README.md
 */
public class LT0781RabbitsInForest {
    public int numRabbits(int[] answers) {
        return new Method1.Solution().numRabbits(answers);
    }

    /**
     * 解法 1 · 贪心 + 哈希表
     * 回答 $x$ 表示该颜色共有 $x+1$ 只。不同回答不能同色；相同回答可以分到若干组，每组最多 $x+1$ 只。 要人数最少，同答 $x$ 的 $v$ 只兔子应尽量填满大小为 $x+1$ 的组，组数为 $⌈ v/(x+1)⌉$。 计数后对每种 $x$ 累加组数乘组大小。 根据题目描述，回答相同的兔子，可能属于同一种颜色，而回答不同的兔子，不可能属于同一种颜色。 因此，我们用一个哈希表 $cnt$ 记录每种回答出现的次数。对于每种回答 $x$ 及其出现次数 $v$，我们按照每种颜色有 $x + 1$ 只兔子的原则，计算出兔子的最少数量，并将其加入答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 answers 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0781.Rabbits%20in%20Forest/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numRabbits(int[] answers) {
                // 回答 x 表示该颜色共有 x+1 只。不同回答不能同色；相同回答可以分到若干组，每组最多 x+1 只。 要人数最少，同答 x 的 v 只兔子应尽量填满大小为 x+1 的组，组数为 \lceil v/(x+1)\rceil。 计数后对每种 x 累加组数乘组大小。
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int x : answers) {
                    cnt.merge(x, 1, Integer::sum);
                }
                int ans = 0;
                for (Map.Entry<Integer,Integer> e : cnt.entrySet()) {
                    int group = e.getKey() + 1;
                    ans += (e.getValue() + group - 1) / group * group;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希计数
     * 完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。
     * 时间 O(n)，空间 O(1000) = O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/781.%20Rabbits%20in%20Forest
     */
    public static class Method2 {
        public static class Solution {
          public int numRabbits(int[] answers) {
            int ans = 0;
            int[] count = new int[1000];

            for (final int answer : answers) {
              if (count[answer] % (answer + 1) == 0)
                ans += answer + 1;
              ++count[answer];
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(781, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":781,\"name\":\"numRabbits\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,2]],\"expected\":5},{\"inputs\":[[10,10,10]],\"expected\":11}]}";
}
