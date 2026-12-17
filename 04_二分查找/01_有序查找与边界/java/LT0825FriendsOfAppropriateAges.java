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
 * LeetCode 825 · 适龄的朋友 / Friends Of Appropriate Ages · Medium
 * 配套笔记  ../LT_0825_二分查找_适龄的朋友.md
 * 手算样例 1（参数列表 → 参考结果）  [[16,16]] → 2
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1138
 * https://leetcode.cn/problems/friends-of-appropriate-ages/
 * 计数 + 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0825.Friends%20Of%20Appropriate%20Ages/README.md
 */
public class LT0825FriendsOfAppropriateAges {
    public int numFriendRequests(int[] ages) {
        return new Method1.Solution().numFriendRequests(ages);
    }

    /**
     * 解法 1 · 计数 + 枚举
     * 好友请求的条件只依赖两个年龄，且年龄范围仅 $1\ldots 120$，而 $n$ 可达 $2· 10^4$。两两枚举人会重复计算相同年龄对。 先计数每个年龄的人数，再枚举年龄对 $(x,y)$ 判断是否满足三个不等式。同一年龄内部要去掉自己给自己发请求，贡献为 $x·(y-[x=y])$。
     * 时间复杂度 O(n + m^2)。其中 n 是数组 ages 的长度，而 m 是年龄的最大值，本题中 m = 121。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0825.Friends%20Of%20Appropriate%20Ages/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numFriendRequests(int[] ages) {
                final int m = 121;
                int[] cnt = new int[m];
                for (int x : ages) {
                    ++cnt[x];
                }
                int ans = 0;
                for (int ax = 1; ax < m; ++ax) {
                    for (int ay = 1; ay < m; ++ay) {
                        if (!(ay <= 0.5 * ax + 7 || ay > ax || (ay > 100 && ax < 100))) {
                            // 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 2 → 2 → 2。
                            ans += cnt[ax] * (cnt[ay] - (ax == ay ? 1 : 0));
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 时间 O(n^2)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/825.%20Friends%20Of%20Appropriate%20Ages
     */
    public static class Method2 {
        public static class Solution {
          public int numFriendRequests(int[] ages) {
            int ans = 0;
            int[] count = new int[121];

            for (final int age : ages)
              ++count[age];

            for (int ageA = 1; ageA <= 120; ++ageA)
              for (int ageB = 1; ageB <= 120; ++ageB) {
                final int countA = count[ageA];
                final int countB = count[ageB];
                if (countA > 0 && countB > 0 && request(ageA, ageB))
                  if (ageA == ageB)
                    ans += countA * (countB - 1);
                  else
                    ans += countA * countB;
              }

            return ans;
          }

          private boolean request(int ageA, int ageB) {
            return !(ageB <= 0.5 * ageA + 7 || ageB > ageA || ageB > 100 && ageA < 100);
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(825, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":825,\"name\":\"numFriendRequests\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[16,16]],\"expected\":2},{\"inputs\":[[16,17,18]],\"expected\":2},{\"inputs\":[[20,30,100,110,120]],\"expected\":3}]}";
}
