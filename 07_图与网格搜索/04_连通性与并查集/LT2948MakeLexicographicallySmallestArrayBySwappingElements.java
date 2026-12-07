package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;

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
 * LeetCode 2948 · 交换得到字典序最小的数组 / Make Lexicographically Smallest Array by Swapping Elements · Medium
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #853
 * https://leetcode.cn/problems/make-lexicographically-smallest-array-by-swapping-elements/
 * 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2948.Make%20Lexicographically%20Smallest%20Array%20by%20Swapping%20Elements/README.md
 */
public class LT2948MakeLexicographicallySmallestArrayBySwappingElements {
    public int[] lexicographicallySmallestArray(int[] nums, int limit) {
        return new Method1.Solution().lexicographicallySmallestArray(nums, limit);
    }

    /**
     * 解法 1 · 排序
     * 差值不超过 $limit$ 的元素可交换，传递后形成一个连通块。排序后相邻差 $≤ limit$ 的一段即可两两到达，块与块之间不能交换。 每个块内的值可任意重排到该块原下标上。将 $(\text{值},\text{下标})$ 排序后切块，再把块内下标排序，按值从小到大填回，即得全局字典序最小。 $n ≤ 10^5$。 根据题目描述，排序后的数组 $nums$ 可以划分成若干个子数组，使得每个子数组中的相邻元素之差不超过 $limit$。 那么，可以通过交换得到的字典序最小的数组就是将每个子数组中的元素排序后，依次填入原数组所在位置得到的数组。 我们首先将数组 $nums$ 中的元素和它们的下标组成一个二元组数组，并按照元素的值进行排序。然后，我们遍历排序后的二元组数组，找到每个子数组的范围，并将子数组中的元素按照下标进行排序后，填入原数组所在位置得到最终的结果。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2948.Make%20Lexicographically%20Smallest%20Array%20by%20Swapping%20Elements/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] lexicographicallySmallestArray(int[] nums, int limit) {
                // 差值不超过 limit 的元素可交换，传递后形成一个连通块。排序后相邻差 \le limit 的一段即可两两到达，块与块之间不能交换。 每个块内的值可任意重排到该块原下标上。将 (值,下标) 排序后切块，再把块内下标排序，按值从小到大填回，即得全局字典序最小。 n \le 10^5。
                int n = nums.length;
                Integer[] idx = new Integer[n];
                Arrays.setAll(idx, i -> i);
                // 此处排序会修改被排序数组；若它直接引用入参，需留意调用方是否要求保留原顺序。
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(idx, (i, j) -> nums[i] - nums[j]);
                int[] ans = new int[n];
                for (int i = 0; i < n;) {
                    int j = i + 1;
                    while (j < n && nums[idx[j]] - nums[idx[j - 1]] <= limit) {
                        ++j;
                    }
                    Integer[] t = Arrays.copyOfRange(idx, i, j);
                    // 此处排序会修改被排序数组；若它直接引用入参，需留意调用方是否要求保留原顺序。
                    Arrays.sort(t, (x, y) -> x - y);
                    for (int k = i; k < j; ++k) {
                        ans[t[k - i]] = nums[idx[k]];
                    }
                    i = j;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 广度优先搜索、排序
     * 记录每段的元素到 $groups[i]$ 中，其中 $groups[i]$ 表示段 $i$ 的元素（升序），用队列保存，方便从小到大取出。 记录 $nums$ 的下标 $0,1,2,\ldots,n-1$ 分别属于哪个段。定义 $belong[i]$ 表示 $nums$ 下标 $i$ 属于编号为 $belong[i]$ 的段。 最后遍历 $belong$，取出 $groups[belong[i]]$ 的队首，即为 $ans[i]$。
     * 时间复杂度：O(nlog n)，其中 n 是 nums 的长度。瓶颈在排序上。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/373/c/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] lexicographicallySmallestArray(int[] nums, int limit) {
                int n = nums.length;
                Integer[] pos = new Integer[n];
                Arrays.setAll(pos, i -> i); // 初始化 pos[i] = i
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(pos, (i, j) -> nums[i] - nums[j]);
                // 排序后，nums[pos[i]] 是递增的

                ArrayList<ArrayDeque<Integer>> groups = new ArrayList<>();
                int[] belong = new int[n];
                for (int i = 0; i < n; i++) {
                    int p = pos[i];
                    if (i == 0 || nums[p] - nums[pos[i - 1]] > limit) {
                        groups.add(new ArrayDeque<>()); // 新的段
                    }
                    // 保存同一段内的数据，同时记录 pos[i] 属于哪一段
                    groups.getLast().add(nums[p]);
                    belong[p] = groups.size() - 1;
                }

                int[] ans = new int[n];
                for (int i = 0; i < n; i++) {
                    // 从队首取出待扩展状态；新发现的状态从队尾加入。
                    ans[i] = groups.get(belong[i]).poll();
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2948, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2948,\"name\":\"lexicographicallySmallestArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,5,3,9,8],2],\"expected\":[1,3,5,8,9]},{\"inputs\":[[1,7,6,18,2,1],3],\"expected\":[1,6,7,18,1,2]},{\"inputs\":[[1,7,28,19,10],3],\"expected\":[1,7,28,19,10]}]}";
}
