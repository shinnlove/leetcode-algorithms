package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 3160 · 所有球里面不同颜色的数目 / Find the Number of Distinct Colors Among the Balls · Medium
 * 配套笔记  ../LT_3160_数组与哈希_所有球里面不同颜色的数目.md
 * 手算样例 1（参数列表 → 参考结果）  [4,[[1,4],[2,5],[1,3],[3,4]]] → [1,2,2,3]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1611
 * https://leetcode.cn/problems/find-the-number-of-distinct-colors-among-the-balls/
 * 双哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3160.Find%20the%20Number%20of%20Distinct%20Colors%20Among%20the%20Balls/README.md
 */
public class LT3160FindTheNumberOfDistinctColorsAmongTheBalls {
    public int[] queryResults(int limit, int[][] queries) {
        return new Method1.Solution().queryResults(limit, queries);
    }

    /**
     * 解法 1 · 双哈希表
     * 每次给一个球涂色，查询当前不同颜色数。 $limit$ 可达 $10^9$，不能开数组；若每次重扫全部球则过慢。 真正变化的只有被涂的那个球：新颜色计数加一，旧颜色计数减一并在归零时删除。不同颜色数即计数表大小。 用 $g$ 记球到颜色， $cnt$ 记颜色到个数。按询问更新后把 $len(cnt)$ 追加到答案。
     * 时间复杂度 O(m)，空间复杂度 O(m)。其中 m 为数组 queries 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3160.Find%20the%20Number%20of%20Distinct%20Colors%20Among%20the%20Balls/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] queryResults(int limit, int[][] queries) {
                Map<Integer, Integer> g = new HashMap<>();
                Map<Integer, Integer> cnt = new HashMap<>();
                int m = queries.length;
                int[] ans = new int[m];
                for (int i = 0; i < m; ++i) {
                    int x = queries[i][0], y = queries[i][1];
                    // 1. cnt 用 y 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(y, 1, Integer::sum);
                    if (g.containsKey(x) && cnt.merge(g.get(x), -1, Integer::sum) == 0) {
                        cnt.remove(g.get(x));
                    }
                    // 2. 样例 1 中，观察本行执行后 g 的变化（节选）  {1:4} → {1:4,2:5} → {1:3,2:5} → {1:3,2:5,3:4}。
                    g.put(x, y);
                    ans[i] = cnt.size();
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3160, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3160,\"name\":\"queryResults\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4,[[1,4],[2,5],[1,3],[3,4]]],\"expected\":[1,2,2,3]},{\"inputs\":[4,[[0,1],[1,2],[2,2],[3,4],[4,5]]],\"expected\":[1,2,2,3,4]}]}";
}
