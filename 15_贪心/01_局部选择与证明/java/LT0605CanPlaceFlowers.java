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
 * LeetCode 605 · 种花问题 / Can Place Flowers · Easy
 * 配套笔记  ../LT_0605_贪心_种花问题.md
 * 当前位置和两邻位都空才种花。
 * 手算样例 1（参数列表 → 参考结果）  [[1,0,0,0,1],1] → true
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #151
 * https://leetcode.cn/problems/can-place-flowers/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0605.Can%20Place%20Flowers/README.md
 */
public class LT0605CanPlaceFlowers {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        return new Method1.Solution().canPlaceFlowers(flowerbed, n);
    }

    /**
     * 解法 1 · 贪心
     * 花不能与已有花相邻，且需判断能否放下 $n$ 朵。枚举所有放置子集时，花坛长度可达 $2× 10^4$，不可行。 能放则尽早放不会妨碍后面更多位置。两端补 $0$ 后，连续三位和为 $0$ 即可种下；种完看剩余 $n$ 是否非正。 我们直接遍历数组 $flowerbed$，对于每个位置 $i$，如果 $flowerbed[i]=0$，并且其左右相邻位置都为 $0$，则我们可以在该位置种花，否则不能。最后我们统计可以种下的花的数量，如果其不小于 $n$，则返回 $true$，否则返回 $false$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 flowerbed 的长度。我们只需要遍历数组一次。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0605.Can%20Place%20Flowers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canPlaceFlowers(int[] flowerbed, int n) {
                int m = flowerbed.length;
                for (int i = 0; i < m; ++i) {
                    // 样例 1 中，观察本行执行后 l 的变化（节选）  0 → 1 → 0 → 1。
                    int l = i == 0 ? 0 : flowerbed[i - 1];
                    int r = i == m - 1 ? 0 : flowerbed[i + 1];
                    if (l + flowerbed[i] + r == 0) {
                        flowerbed[i] = 1;
                        --n;
                    }
                }
                return n <= 0;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(605, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":605,\"name\":\"canPlaceFlowers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,0,0,0,1],1],\"expected\":true},{\"inputs\":[[1,0,0,0,1],2],\"expected\":false}]}";
}
