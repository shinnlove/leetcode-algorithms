package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.parsing;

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
 * LeetCode 2345 · 寻找可见山的数量 / Finding the Number of Visible Mountains · Medium
 * 配套笔记  ../LT_2345_栈与队列_寻找可见山的数量.md
 * 手算样例 1（参数列表 → 参考结果）  [[[2,2],[6,3],[5,4]]] → 2
 * 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
 * 06_栈与队列 / 01_栈队列与解析 · 全局 #1742
 * https://leetcode.cn/problems/finding-the-number-of-visible-mountains/
 * 区间排序 + 遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2345.Finding%20the%20Number%20of%20Visible%20Mountains/README.md
 */
public class LT2345FindingTheNumberOfVisibleMountains {
    public int visibleMountains(int[][] peaks) {
        return new Method1.Solution().visibleMountains(peaks);
    }

    /**
     * 解法 1 · 区间排序 + 遍历
     * 一座山可见当且仅当它不被另一座完全包含。峰 $(x,y)$ 覆盖区间 $(x-y,x+y)$。完全重合的峰互相遮挡，均不可见。 按左端升序、右端降序排列后扫一遍：右端无法超过当前最右则被包含。仅当该区间出现一次且扩张了最右边界时计入。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为山的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2345.Finding%20the%20Number%20of%20Visible%20Mountains/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int visibleMountains(int[][] peaks) {
                int n = peaks.length;
                int[][] arr = new int[n][2];
                for (int i = 0; i < n; ++i) {
                    int x = peaks[i][0], y = peaks[i][1];
                    arr[i] = new int[] {x - y, x + y};
                }
                Arrays.sort(arr, (a, b) -> a[0] == b[0] ? b[1] - a[1] : a[0] - b[0]);
                int ans = 0;
                // 1. 给 cur 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int cur = Integer.MIN_VALUE;
                for (int i = 0; i < n; ++i) {
                    // 2. 样例 1 中，观察本行执行后 l 的变化（节选）  0 → 1 → 3。
                    int l = arr[i][0], r = arr[i][1];
                    if (r <= cur) {
                        continue;
                    }
                    cur = r;
                    if (!(i < n - 1 && arr[i][0] == arr[i + 1][0] && arr[i][1] == arr[i + 1][1])) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2345, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2345,\"name\":\"visibleMountains\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[2,2],[6,3],[5,4]]],\"expected\":2},{\"inputs\":[[[1,3],[1,3]]],\"expected\":0}]}";
}
