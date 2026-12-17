package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 299 · 猜数字游戏 / Bulls and Cows · Medium
 * 配套笔记  ../LT_0299_数组与哈希_猜数字游戏.md
 * 手算样例 1（参数列表 → 参考结果）  ["1807","7810"] → "1A3B"
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #592
 * https://leetcode.cn/problems/bulls-and-cows/
 * 计数、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0299.Bulls%20and%20Cows/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/299.%20Bulls%20and%20Cows
 */
public class LT0299BullsAndCows {
    public String getHint(String secret, String guess) {
        return new Method1.Solution().getHint(secret, guess);
    }

    public String getHintV2(String secret, String guess) {
        return new Method2.Solution().getHint(secret, guess);
    }

    /**
     * 解法 1 · 计数
     * 公牛是同位置同数字，母牛是数字出现但位置不同。先统计同位置匹配数 $x$，对其余位置分别计数。 每个数字对母牛的贡献为两侧计数的最小值，求和得 $y$。 我们创建两个计数器 $cnt1$ 和 $cnt2$，分别用来统计秘密数字和朋友猜测的数字中每个数字出现的次数。同时，我们创建一个变量 $x$ 来统计公牛的数量。 然后我们遍历秘密数字和朋友猜测的数字，如果当前数字相同，我们就将 $x$ 加一。否则，我们分别将秘密数字和朋友猜测的数字中的当前数字的计数加一。 最后，我们遍历 $cnt1$ 中的每个数字，取 $cnt1$ 和 $cnt2$ 中当前数字的计数的最小值，然后将这个最小值加到变量 $y$ 中。 最后，我们返回 $x$ 和 $y$ 的值。
     * 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是秘密数字和朋友猜测的数字的长度，而 ／\Sigma／ 是字符集的大小，本题中字符集为数字，所以 ／\Sigma／ = 10。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0299.Bulls%20and%20Cows/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String getHint(String secret, String guess) {
                // 公牛是同位置同数字，母牛是数字出现但位置不同。先统计同位置匹配数 x，对其余位置分别计数。 每个数字对母牛的贡献为两侧计数的最小值，求和得 y。
                int x = 0, y = 0;
                int[] cnt1 = new int[10];
                int[] cnt2 = new int[10];
                for (int i = 0; i < secret.length(); ++i) {
                    int a = secret.charAt(i) - '0', b = guess.charAt(i) - '0';
                    if (a == b) {
                        ++x;
                    } else {
                        // cnt1 以 a 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        ++cnt1[a];
                        ++cnt2[b];
                    }
                }
                for (int i = 0; i < 10; ++i) {
                    y += Math.min(cnt1[i], cnt2[i]);
                }
                return String.format("%dA%dB", x, y);
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * 时间 O(n)，空间 O(10)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/299.%20Bulls%20and%20Cows
     */
    public static class Method2 {
        public static class Solution {
          public String getHint(String secret, String guess) {
            int A = 0;
            int B = 0;
            int[] count1 = new int[10];
            int[] count2 = new int[10];

            for (int i = 0; i < secret.length(); ++i)
              if (secret.charAt(i) == guess.charAt(i))
                ++A;
              else {
                // count1 以 secret.charAt(i) - '0' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                ++count1[secret.charAt(i) - '0'];
                ++count2[guess.charAt(i) - '0'];
              }

            for (int i = 0; i < 10; ++i)
              B += Math.min(count1[i], count2[i]);

            return String.valueOf(A) + "A" + String.valueOf(B) + "B";
          }
        }
    }


    /**
     * 解法 3 · 哈希表
     * L 为所有输入字符总数。字符频次或映射的处理通常期望 O(L)，辅助最多 O(L)；对每条字符串排序的实现可用 O(L log(L+1)) 作上界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_299.java
     */
    public static class Method3 {
        public static class Solution {
        public String getHint(String secret, String guess) {
            int[] secretCows = new int[10];
            int[] guessCows = new int[10];
            int bulls = 0;
            for (int i = 0; i < secret.length(); i++) {
                if (guess.charAt(i) == secret.charAt(i)) {
                    bulls++;
                } else {
                    secretCows[Character.getNumericValue(secret.charAt(i))]++;
                    guessCows[Character.getNumericValue(guess.charAt(i))]++;
                }
            }
            int cows = 0;
            for (int i = 0; i < 10; i++) {
                // 样例 1 中，观察本行执行后 cows 的变化（节选）  1 → 2 → 2 → 2。
                cows += Math.min(secretCows[i], guessCows[i]);
            }
            return bulls + "A" + cows + "B";
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(299, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":299,\"name\":\"getHint\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"1807\",\"7810\"],\"expected\":\"1A3B\"},{\"inputs\":[\"1123\",\"0111\"],\"expected\":\"1A1B\"}]}";
}
