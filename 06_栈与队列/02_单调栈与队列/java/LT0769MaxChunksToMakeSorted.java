package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.monotonic;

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
 * LeetCode 769 · 最多能完成排序的块 / Max Chunks To Make Sorted · Medium
 * 配套笔记  ../LT_0769_栈与队列_最多能完成排序的块.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,3,2,1,0]] → 1
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #700
 * https://leetcode.cn/problems/max-chunks-to-make-sorted/
 * 贪心 + 一次遍历、单调栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0769.Max%20Chunks%20To%20Make%20Sorted/README.md
 */
public class LT0769MaxChunksToMakeSorted {
    public int maxChunksToSorted(int[] arr) {
        return new Method1.Solution().maxChunksToSorted(arr);
    }

    public int maxChunksToSortedV2(int[] arr) {
        return new Method2.Solution().maxChunksToSorted(arr);
    }

    /**
     * 解法 1 · 贪心 + 一次遍历
     * 数组是 $0..n-1$ 的排列，切块分别排序后应还原。能在 $i$ 切开，当且仅当前 $i+1$ 个数恰好是 $0..i$。 这等价于前缀最大值等于 $i$。一遍维护 $mx$，相等则多一块。 由于 $arr$ 是 $[0,..,n-1]$ 的一个排列，若已遍历过的数中的最大值 $mx$ 与当前遍历到的下标 $i$ 相等，说明可以进行一次分割，累加答案。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0769.Max%20Chunks%20To%20Make%20Sorted/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxChunksToSorted(int[] arr) {
                // 数组是 0..n-1 的排列，切块分别排序后应还原。能在 i 切开，当且仅当前 i+1 个数恰好是 0..i。 这等价于前缀最大值等于 i。一遍维护 mx，相等则多一块。
                int ans = 0, mx = 0;
                for (int i = 0; i < arr.length; ++i) {
                    // mx 是滚动维护的历史最大值。新候选 arr[i] 不能改进时保留原值。
                    mx = Math.max(mx, arr[i]);
                    if (i == mx) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 单调栈
     * 方法一用到了「值等于下标」这一排列性质，有重复时失效。块最大值单调栈与 768 相同，不依赖值域。 新值小于栈顶则合并前面的块，最后栈长为块数。 方法一的解法有一定的局限性，若数组中存在重复元素，就无法得到正确的答案。 根据题目，我们可以发现，从左到右，每个分块都有一个最大值，并且这些分块的最大值呈单调递增。我们可以用一个栈来存储这些分块的最大值。最后得到的栈的大小，也就是题目所求的最多能完成排序的块。 以上这种解法，不仅可以解决本题，也可以解决 768. 最多能完成排序的块 II 这道困难题。大家可以自行尝试。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0769.Max%20Chunks%20To%20Make%20Sorted/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxChunksToSorted(int[] arr) {
                // 方法一用到了「值等于下标」这一排列性质，有重复时失效。块最大值单调栈与 768 相同，不依赖值域。 新值小于栈顶则合并前面的块，最后栈长为块数。
                Deque<Integer> stk = new ArrayDeque<>();
                for (int v : arr) {
                    if (stk.isEmpty() || v >= stk.peek()) {
                        stk.push(v);
                    } else {
                        int mx = stk.pop();
                        // 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                        while (!stk.isEmpty() && stk.peek() > v) {
                            stk.pop();
                        }
                        stk.push(mx);
                    }
                }
                return stk.size();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(769, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":769,\"name\":\"maxChunksToSorted\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,3,2,1,0]],\"expected\":1},{\"inputs\":[[1,0,2,3,4]],\"expected\":4}]}";
}
