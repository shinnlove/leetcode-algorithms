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
 * LeetCode 768 · 最多能完成排序的块 II / Max Chunks To Make Sorted II · Hard
 * 配套笔记  ../LT_0768_栈与队列_最多能完成排序的块_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,4,3,2,1]] → 1
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #1262
 * https://leetcode.cn/problems/max-chunks-to-make-sorted-ii/
 * 单调栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0768.Max%20Chunks%20To%20Make%20Sorted%20II/README.md
 */
public class LT0768MaxChunksToMakeSortedIi {
    public int maxChunksToSorted(int[] arr) {
        return new Method1.Solution().maxChunksToSorted(arr);
    }

    /**
     * 解法 1 · 单调栈
     * 数组可有重复，求最多切成多少块，使各块分别排序后整体有序。 $n≤ 2000$，枚举切点需快速判断「左侧都 $≤$ 右侧」。 从左到右，已形成的块的最大值应单调不降。新值若小于栈顶，说明它必须并入前面某几块，弹出直到栈顶不大于它，再把原先的块最大值压回。 栈里留下的每个最大值对应一块，栈长即答案。
     * 时间复杂度 O(n)。其中 n 表示 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0768.Max%20Chunks%20To%20Make%20Sorted%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxChunksToSorted(int[] arr) {
                Deque<Integer> stk = new ArrayDeque<>();
                for (int v : arr) {
                    if (stk.isEmpty() || stk.peek() <= v) {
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
        ExampleRunner.run(768, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":768,\"name\":\"maxChunksToSorted\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,4,3,2,1]],\"expected\":1},{\"inputs\":[[2,1,3,4,4]],\"expected\":4}]}";
}
