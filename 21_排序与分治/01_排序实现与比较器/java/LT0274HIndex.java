package com.shinnlove.springall.algorithm.leetcode.sorting_21.sort;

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
 * LeetCode 274 · H 指数 / H-Index · Medium
 * 配套笔记  ../LT_0274_排序与分治_H_指数.md
 * 排序或桶计数后找满足数量阈值的 H 指数。
 * 手算样例 1（参数列表 → 参考结果）  [[3,0,6,1,5]] → 3
 * 自测  当两个排序键相等时，检查是否还要保留原来的相对顺序或增加第二个比较条件。
 * 21_排序与分治 / 01_排序实现与比较器 · 全局 #197
 * https://leetcode.cn/problems/h-index/
 * 排序、计数 + 求和、二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0274.H-Index/README.md
 */
public class LT0274HIndex {
    public int hIndex(int[] citations) {
        return new Method1.Solution().hIndex(citations);
    }

    public int hIndexV2(int[] citations) {
        return new Method2.Solution().hIndex(citations);
    }

    public int hIndexV3(int[] citations) {
        return new Method3.Solution().hIndex(citations);
    }

    /**
     * 解法 1 · 排序
     * $h$ 指数是最大的 $h$ 使得至少 $h$ 篇论文引用不少于 $h$。降序排序后， $citations[h-1]≥ h$ 即满足，从大到小找第一个即可。 我们可以先对数组 $citations$ 按照元素值从大到小进行排序。然后我们从大到小枚举 $h$ 值，如果某个 $h$ 值满足 $citations[h-1] ≥ h$，则说明有至少 $h$ 篇论文分别被引用了至少 $h$ 次，直接返回 $h$ 即可。如果没有找到这样的 $h$ 值，说明所有的论文都没有被引用，返回 $0$。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 citations 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0274.H-Index/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int hIndex(int[] citations) {
                // h 指数是最大的 h 使得至少 h 篇论文引用不少于 h。降序排序后， citations[h-1]\ge h 即满足，从大到小找第一个即可。
                // 直接重排 citations 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(citations);
                int n = citations.length;
                for (int h = n; h > 0; --h) {
                    if (citations[n - h] >= h) {
                        return h;
                    }
                }
                return 0;
            }
        }
    }

    /**
     * 解法 2 · 计数 + 求和
     * 排序为 $O(n log n)$。 $h$ 不超过 $n$，可把引用次数封顶为 $n$ 后计数，从大到小累加篇数，第一次 $s≥ h$ 即答案。 我们可以使用一个长度为 $n+1$ 的数组 $cnt$，其中 $cnt[i]$ 表示引用次数为 $i$ 的论文的篇数。我们遍历数组 `citations`，将引用次数大于 $n$ 的论文都当作引用次数为 $n$ 的论文，然后将每篇论文的引用次数作为下标，将 $cnt$ 中对应的元素值加 $1$。这样我们就统计出了每个引用次数对应的论文篇数。 接下来，我们从大到小枚举 $h$ 值，将 $cnt$ 中下标为 $h$ 的元素值加到变量 $s$ 中，其中 $s$ 表示引用次数大于等于 $h$ 的论文篇数。如果 $s ≥ h$，说明至少有 $h$ 篇论文分别被引用了至少 $h$ 次，直接返回 $h$ 即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 citations 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0274.H-Index/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int hIndex(int[] citations) {
                // 排序为 O(n \log n)。 h 不超过 n，可把引用次数封顶为 n 后计数，从大到小累加篇数，第一次 s\ge h 即答案。
                int n = citations.length;
                int[] cnt = new int[n + 1];
                for (int x : citations) {
                    // 1. cnt 以 Math.min(x, n) 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[Math.min(x, n)];
                }
                for (int h = n, s = 0;; --h) {
                    // 2. 本轮对 s 的贡献是 cnt[h]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += cnt[h];
                    if (s >= h) {
                        return h;
                    }
                }
            }
        }
    }

    /**
     * 解法 3 · 二分查找
     * “至少 $h$ 篇引用 $≥ h$”对 $h$ 单调，可二分最大可行 $h$。每次统计 $≥ mid$ 的篇数以决定收缩哪一侧。 我们注意到，如果存在一个 $h$ 值满足至少有 $h$ 篇论文至少被引用 $h$ 次，那么对于任意一个 $h' \lt h$，都有至少 $h'$ 篇论文至少被引用 $h'$ 次。因此我们可以使用二分查找的方法，找到最大的 $h$ 值，使得至少有 $h$ 篇论文至少被引用 $h$ 次。 我们定义二分查找的左边界 $l=0$，右边界 $r=n$。每次我们取 $mid = ⌊ \frac{l + r + 1}{2} ⌋$，其中 $⌊ x ⌋$ 表示对 $x$ 向下取整。然后我们统计数组 `citations` 中大于等于 $mid$ 的元素的个数，记为 $s$。
     * 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 是数组 citations 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0274.H-Index/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int hIndex(int[] citations) {
                // “至少 h 篇引用 \ge h”对 h 单调，可二分最大可行 h。每次统计 \ge mid 的篇数以决定收缩哪一侧。
                int l = 0, r = citations.length;
                // 当 l 和 r 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
                while (l < r) {
                    int mid = (l + r + 1) >> 1;
                    int s = 0;
                    for (int x : citations) {
                        if (x >= mid) {
                            ++s;
                        }
                    }
                    if (s >= mid) {
                        l = mid;
                    } else {
                        r = mid - 1;
                    }
                }
                return l;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(274, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":274,\"name\":\"hIndex\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,0,6,1,5]],\"expected\":3},{\"inputs\":[[1,3,1]],\"expected\":1}]}";
}
