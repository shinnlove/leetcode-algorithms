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
 * LeetCode 330 · 按要求补齐数组 / Patching Array · Hard
 * 配套笔记  ../LT_0330_贪心_按要求补齐数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3],6] → 1
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #934
 * https://leetcode.cn/problems/patching-array/
 * 贪心、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0330.Patching%20Array/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/330.%20Patching%20Array
 */
public class LT0330PatchingArray {
    public int minPatches(int[] nums, int n) {
        return new Method1.Solution().minPatches(nums, n);
    }

    public int minPatchesV2(int[] nums, int n) {
        return new Method2.Solution().minPatches(nums, n);
    }

    /**
     * 解法 1 · 贪心
     * 已有升序数组，可插入若干正整数，使 $[1,n]$ 均可被子集和表示。若对每个缺口暴力搜索插入值，状态过多。 设当前已覆盖 $[1,x)$。若下一项 $nums[i]≤ x$，则并入后覆盖扩到 $[1,x+nums[i])$；否则贪心插入 $x$ 本身，覆盖翻倍。插入更小的数覆盖更窄，因此每次补当前缺口最优。直到 $x>n$。 我们假设数字 $x$ 是最小的不能表示的正整数，那么 $[1,..x-1]$ 的这些数都是可以表示的。为了能表示数字 $x$，我们需要添加一个小于等于 $x$ 的数： - 如果添加的数等于 $x$，由于 $[1,..x-1]$ 的数都可以表示，添加 $x$ 后，区间 $[1,..2x-1]$ 内的数都可以表示，最小的不能表示的正整数变成了 $2x$。
     * 时间复杂度 O(m + log n)，空间复杂度 O(1)。其中 m 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0330.Patching%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minPatches(int[] nums, int n) {
                // 已有升序数组，可插入若干正整数，使 [1,n] 均可被子集和表示。若对每个缺口暴力搜索插入值，状态过多。 设当前已覆盖 [1,x)。若下一项 nums[i]\le x，则并入后覆盖扩到 [1,x+nums[i])；否则贪心插入 x 本身，覆盖翻倍。插入更小的数覆盖更窄，因此每次补当前缺口最优。直到 x>n。
                long x = 1;
                int ans = 0;
                for (int i = 0; x <= n;) {
                    if (i < nums.length && nums[i] <= x) {
                        x += nums[i++];
                    } else {
                        ++ans;
                        x <<= 1;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/330.%20Patching%20Array
     */
    public static class Method2 {
        public static class Solution {
          public int minPatches(int[] nums, int n) {
            int ans = 0;
            int i = 0;     // nums' index
            long miss = 1; // the minimum sum in [1, n] we might miss

            // 1. 边界自测  令 miss 恰好等于 n，仍会进入循环体。若改变比较符号，最小反例是什么？
            while (miss <= n)
              if (i < nums.length && nums[i] <= miss) {
                // 2. 样例 1 中，观察本行执行后 miss 的变化（节选）  2 → 7。
                miss += nums[i++];
              } else {
                // Greedily add `miss` itself to increase the range from
                // [1, miss) to [1, 2 * miss).
                miss += miss;
                ++ans;
              }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(330, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":330,\"name\":\"minPatches\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3],6],\"expected\":1},{\"inputs\":[[1,5,10],20],\"expected\":2},{\"inputs\":[[1,2,2],5],\"expected\":0}]}";
}
