package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 875 · 爱吃香蕉的珂珂 / Koko Eating Bananas · Medium
 * 配套笔记  ../LT_0875_二分查找_爱吃香蕉的珂珂.md
 * 速度越大越容易按时吃完，求最小可行速度。
 * 手算样例 1（参数列表 → 参考结果）  [[3,6,7,11],8] → 4
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #82
 * https://leetcode.cn/problems/koko-eating-bananas/
 * 二分查找、枚举所有候选、反向分配小时数，用堆降低当前最大速度
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0875.Koko%20Eating%20Bananas/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/eating-bananas.md
 * 本版依据题面独立实现
 */
public class LT0875KokoEatingBananas {
    public int minEatingSpeed(int[] piles, int h) {
        return new Method1.Solution().minEatingSpeed(piles, h);
    }

    public int minEatingSpeedV2(int[] piles, int h) {
        return new Method2.Solution().minEatingSpeed(piles, h);
    }

    public int minEatingSpeedV3(int[] piles,int h) {
        return new Method3.Solution().minEatingSpeed(piles, h);
    }

    /**
     * 解法 1 · 二分查找
     * 速度 $k$ 越大，耗时越少，要在 $h$ 小时内吃完的最小 $k$。 $h$ 与堆大小达 $10^9$，枚举 $k$ 不可行，但「能否在 $h$ 小时吃完」对 $k$ 单调。 在 $[1,max piles]$ 上二分，判定函数把每堆按 $k$ 向上取整后求和。第一个使判定为真的速度即答案。 我们注意到，如果珂珂能够以 $k$ 的速度在 $h$ 小时内吃完所有香蕉，那么她也可以以 $k' > k$ 的速度在 $h$ 小时内吃完所有香蕉。这存在着单调性，因此我们可以使用二分查找，找到最小的满足条件的 $k$。 我们定义二分查找的左边界 $l = 1$，右边界 $r = max(piles)$。每一次二分，我们取中间值 $mid = \frac{l + r}{2}$，然后计算以 $mid$ 的速度吃香蕉需要的时间 $s$。
     * 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别是数组 piles 的长度和最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0875.Koko%20Eating%20Bananas/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minEatingSpeed(int[] piles, int h) {
                // 速度 k 越大，耗时越少，要在 h 小时内吃完的最小 k。 h 与堆大小达 10^9，枚举 k 不可行，但「能否在 h 小时吃完」对 k 单调。 在 [1,\max piles] 上二分，判定函数把每堆按 k 向上取整后求和。第一个使判定为真的速度即答案。
                int l = 1, r = (int) 1e9;
                while (l < r) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >> 1;
                    int s = 0;
                    for (int x : piles) {
                        // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  1 → 2 → 3 → 4。
                        s += (x + mid - 1) / mid;
                    }
                    if (s <= h) {
                        // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        r = mid;
                    } else {
                        // 4. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = mid + 1;
                    }
                }
                return l;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * We try every possible eating speed starting from `1`. For each speed, we simulate how many hours it would take to finish all piles. The first speed that finishes within `h` hours is the answer.
     * 时间: O(m * n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/eating-bananas.md
     */
    public static class Method2 {
        public static class Solution {
            public int minEatingSpeed(int[] piles, int h) {
                int speed = 1;
                while (true) {
                    long totalTime = 0;
                    for (int pile : piles) {
                        // 1. 样例 1 中，观察本行执行后 totalTime 的变化（节选）  3 → 9 → 16 → 27。
                        totalTime += (int) Math.ceil((double) pile / speed);
                    }

                    // 2. 边界自测  令 totalTime 恰好等于 h，仍会进入这一分支。若改变比较符号，最小反例是什么？
                    if (totalTime <= h) {
                        return speed;
                    }
                    speed++;
                }
            }
        }
    }

    /**
     * 解法 3 · 反向分配小时数，用堆降低当前最大速度
     * 每堆先分 1 小时，其最低所需速度为 ceil(pile/hours)。只要当前最大值仍大于最优速度，就必须给某个超标堆追加小时。始终处理堆顶，直到预算用完或最大值已为 1。
     * 初始建堆 O(n)，至多分配 h−n 个额外小时，O(n+(h−n)log(n+1)) 时间，O(n) 空间。h 很大时优先提交二分法。
     * 本版依据题面独立实现
     */
    public static class Method3 {
        public static class Solution {
            public int minEatingSpeed(int[] piles,int h){
                PriorityQueue<long[]> q=new PriorityQueue<>((a,b)->Long.compare(b[0],a[0]));
                for(int p:piles)q.add(new long[]{p,p,1});
                for(int left=h-piles.length;left>0&&q.peek()[0]>1;left--){long[] a=q.remove();a[2]++;a[0]=(a[1]+a[2]-1)/a[2];q.add(a);}
                return (int)q.peek()[0];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(875, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":875,\"name\":\"minEatingSpeed\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,6,7,11],8],\"expected\":4},{\"inputs\":[[30,11,23,4,20],5],\"expected\":30},{\"inputs\":[[30,11,23,4,20],6],\"expected\":23}]}";
}
