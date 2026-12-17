package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.Arrays;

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
 * LeetCode 1395 · 统计作战单位数 / Count Number of Teams · Medium
 * 配套笔记  ../LT_1395_数组与哈希_统计作战单位数.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,5,3,4,1]] → 3
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1154
 * https://leetcode.cn/problems/count-number-of-teams/
 * 枚举中间元素、树状数组
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1395.Count%20Number%20of%20Teams/README.md
 */
public class LT1395CountNumberOfTeams {
    public int numTeams(int[] rating) {
        return new Method1.Solution().numTeams(rating);
    }

    public int numTeamsV2(int[] rating) {
        return new Method2.Solution().numTeams(rating);
    }

    /**
     * 解法 1 · 枚举中间元素
     * 统计严格递增或递减的三元组。 $n ≤ 1000$，枚举三个下标为立方级。固定中间士兵 $b$，左边更小个数 $l$ 与右边更大个数 $r$ 的乘积是递增队伍，左边更大与右边更小的乘积是递减队伍。对每个中间位置各扫两侧即可。
     * 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 为数组 rating 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1395.Count%20Number%20of%20Teams/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numTeams(int[] rating) {
                int n = rating.length;
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    int l = 0, r = 0;
                    for (int j = 0; j < i; ++j) {
                        if (rating[j] < rating[i]) {
                            ++l;
                        }
                    }
                    // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; ++j) {
                        if (rating[j] > rating[i]) {
                            ++r;
                        }
                    }
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 0 → 1 → 2。
                    ans += l * r;
                    ans += (i - l) * (n - i - 1 - r);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 树状数组
     * 方法一对每个中点扫描两侧，总时间 $O(n^2)$。值域离散化后，树状数组可以 $O(log n)$ 查询左侧更小、右侧更大的个数：先把全体插入右侧树，扫到 $i$ 时移到左侧树，再查前缀。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 rating 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1395.Count%20Number%20of%20Teams/README.md
     */
    public static class Method2 {
        public static class BinaryIndexedTree {
            private int n;
            private int[] c;

            public BinaryIndexedTree(int n) {
                this.n = n;
                this.c = new int[n + 1];
            }

            public void update(int x, int v) {
                while (x <= n) {
                    c[x] += v;
                    x += x & -x;
                }
            }

            public int query(int x) {
                int s = 0;
                while (x > 0) {
                    // 1. 本轮对 s 的贡献是 c[x]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += c[x];
                    x -= x & -x;
                }
                return s;
            }
        }

        public static class Solution {
            public int numTeams(int[] rating) {
                int n = rating.length;
                int[] nums = rating.clone();
                // 2. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                int m = 0;
                for (int i = 0; i < n; ++i) {
                    if (i == 0 || nums[i] != nums[i - 1]) {
                        nums[m++] = nums[i];
                    }
                }
                BinaryIndexedTree tree1 = new BinaryIndexedTree(m);
                BinaryIndexedTree tree2 = new BinaryIndexedTree(m);
                for (int v : rating) {
                    int x = search(nums, v);
                    tree2.update(x, 1);
                }

                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    int x = search(nums, rating[i]);
                    tree1.update(x, 1);
                    tree2.update(x, -1);
                    int l = tree1.query(x - 1);
                    int r = n - i - 1 - tree2.query(x);
                    ans += l * r;
                    ans += (i - l) * (n - i - 1 - r);
                }
                return ans;
            }

            private int search(int[] nums, int x) {
                int l = 0, r = nums.length;
                while (l < r) {
                    // 3. 样例 1 中，观察本行执行后 mid 的变化（节选）  2 → 1 → 0 → 2。
                    int mid = (l + r) >> 1;
                    if (nums[mid] >= x) {
                        r = mid;
                    } else {
                        l = mid + 1;
                    }
                }
                return l + 1;
            }
        }
    }


    /**
     * 解法 3 · 二分查找、双指针、排序、计数表
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+B log(M+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），B 为对随机访问序列的二分次数，M 为最大搜索范围。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1395_count_number_of_teams/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int numTeams(int[] rating) {
                int[] cp = rating.clone();
                // 1. 先把 cp 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(cp);
                // count i, j such that i<j and rating[i]<rating[j]
                int[][] count = new int[cp.length][2];
                int[] bit = new int[cp.length];
                for (int i = 0; i < rating.length; i++) {
                    count[i][0] = count(bs(cp, rating[i] - 1), bit);
                    count[i][1] = i - count[i][0];
                    add(bs(cp, rating[i]), bit);
                }
                // reverse count from right to left, that i<j and rating[i]>rating[j]
                int[][] reverseCount = new int[cp.length][2];
                int[] reverseBit = new int[cp.length];
                for (int i = cp.length - 1; i >= 0; i--) {
                    reverseCount[i][0] = count(bs(cp, rating[i] - 1), reverseBit);
                    reverseCount[i][1] = cp.length - 1 - i - reverseCount[i][0];
                    add(bs(cp, rating[i]), reverseBit);
                }
                int result = 0;
                for (int i = 0; i < rating.length; i++) {
                    result += count[i][0] * reverseCount[i][1] + count[i][1] * reverseCount[i][0];
                }
                return result;
            }

            private int count(int idx, int[] bit) {
                int sum = 0;
                while (idx >= 0) {
                    // 2. 本轮对 sum 的贡献是 bit[idx]。手推时保留累加前后的两个值，检查是否多算了一次。
                    sum += bit[idx];
                    idx = (idx & (idx + 1)) - 1;
                }
                return sum;
            }

            private void add(int idx, int[] bit) {
                if (idx < 0) {
                    return;
                }
                while (idx < bit.length) {
                    // 3. bit 以 idx 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    bit[idx] += 1;
                    idx = (idx | (idx + 1));
                }
            }

            private int bs(int[] arr, int val) {
                int l = 0;
                int r = arr.length - 1;
                while (l < r) {
                    int m = l + (r - l) / 2;
                    if (arr[m] == val) {
                        return m;
                    } else if (arr[m] < val) {
                        l = m + 1;
                    } else {
                        // 4. 样例 1 中，观察本行执行后 r 的变化（节选）  1 → 1 → 1 → 1。
                        r = m - 1;
                    }
                }
                return arr[l] > val ? l - 1 : l;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1395, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1395,\"name\":\"numTeams\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,5,3,4,1]],\"expected\":3},{\"inputs\":[[2,1,3]],\"expected\":0},{\"inputs\":[[1,2,3,4]],\"expected\":4}]}";
}
