package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;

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
 * LeetCode 327 · 区间和的个数 / Count of Range Sum · Hard
 * 配套笔记  ../LT_0327_前后缀与差分_区间和的个数.md
 * 手算样例 1（参数列表 → 参考结果）  [[-2,5,-1],-2,2] → 3
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #545
 * https://leetcode.cn/problems/count-of-range-sum/
 * 前缀和 + 树状数组、前缀和、分治
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0327.Count%20of%20Range%20Sum/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/327.%20Count%20of%20Range%20Sum
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-of-range-sum.cpp
 */
public class LT0327CountOfRangeSum {
    public int countRangeSum(int[] nums, int lower, int upper) {
        return new Method1.Solution().countRangeSum(nums, lower, upper);
    }

    public int countRangeSumV2(int[] nums, int lower, int upper) {
        return new Method2.Solution().countRangeSum(nums, lower, upper);
    }

    public int countRangeSumV3(int[] nums, int lower, int upper) {
        return new Method3.Solution().countRangeSum(nums, lower, upper);
    }

    /**
     * 解法 1 · 前缀和 + 树状数组
     * 统计和落在 $[lower,upper]$ 的子数组个数。子数组和为前缀差，枚举两端为 $O(n^2)$。对当前前缀 $x$，需要已知前缀中有多少落在 $[x-upper,x-lower]$。 把所有 $x$、 $x-lower$、 $x-upper$ 离散化，树状数组维护已出现前缀的频次。先查询区间个数，再插入当前 $x$，保证只用到左侧前缀。 题目要求区间和，因此我们可以先求出前缀和数组 $s$，其中 $s[i]$ 表示 $nums$ 中前 $i$ 个元素的和。那么对于任意的 $i \lt j$， $s[j+1] - s[i]$ 就是 $nums$ 中下标在 $[i, j]$ 的元素之和。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0327.Count%20of%20Range%20Sum/README.md
     */
    public static class Method1 {
        public static class BinaryIndexedTree {
            private int n;
            private int[] c;

            public BinaryIndexedTree(int n) {
                this.n = n;
                this.c = new int[n + 1];
            }

            public void update(int x, int v) {
                // 统计和落在 [lower,upper] 的子数组个数。子数组和为前缀差，枚举两端为 O(n^2)。对当前前缀 x，需要已知前缀中有多少落在 [x-upper,x-lower]。 把所有 x、 x-lower、 x-upper 离散化，树状数组维护已出现前缀的频次。先查询区间个数，再插入当前 x，保证只用到左侧前缀。
                while (x <= n) {
                    c[x] += v;
                    x += x & -x;
                }
            }

            public int query(int x) {
                int s = 0;
                while (x != 0) {
                    // 1. 本轮对 s 的贡献是 c[x]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += c[x];
                    x -= x & -x;
                }
                return s;
            }
        }

        public static class Solution {
            public int countRangeSum(int[] nums, int lower, int upper) {
                int n = nums.length;
                long[] s = new long[n + 1];
                for (int i = 0; i < n; ++i) {
                    s[i + 1] = s[i] + nums[i];
                }
                long[] arr = new long[n * 3 + 3];
                for (int i = 0, j = 0; i <= n; ++i, j += 3) {
                    arr[j] = s[i];
                    arr[j + 1] = s[i] - lower;
                    arr[j + 2] = s[i] - upper;
                }
                // 2. 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(arr);
                int m = 0;
                for (int i = 0; i < arr.length; ++i) {
                    if (i == 0 || arr[i] != arr[i - 1]) {
                        arr[m++] = arr[i];
                    }
                }
                BinaryIndexedTree tree = new BinaryIndexedTree(m);
                int ans = 0;
                for (long x : s) {
                    int l = search(arr, m, x - upper);
                    int r = search(arr, m, x - lower);
                    ans += tree.query(r) - tree.query(l - 1);
                    tree.update(search(arr, m, x), 1);
                }
                return ans;
            }

            private int search(long[] nums, int r, long x) {
                int l = 0;
                while (l < r) {
                    // 3. 样例 1 中，观察本行执行后 mid 的变化（节选）  4 → 2 → 1 → 0。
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
     * 解法 2 · 前缀和
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/327.%20Count%20of%20Range%20Sum
     */
    public static class Method2 {
        public static class Solution {
          public int countRangeSum(int[] nums, int lower, int upper) {
            final int n = nums.length;
            long[] prefix = new long[n + 1];

            for (int i = 0; i < n; ++i)
              prefix[i + 1] = (long) nums[i] + prefix[i];

            mergeSort(prefix, 0, n, lower, upper);
            return ans;
          }

          private int ans = 0;

          private void mergeSort(long[] prefix, int l, int r, int lower, int upper) {
            if (l >= r)
              return;

            final int m = (l + r) / 2;
            mergeSort(prefix, l, m, lower, upper);
            mergeSort(prefix, m + 1, r, lower, upper);
            merge(prefix, l, m, r, lower, upper);
          }

          private void merge(long[] prefix, int l, int m, int r, int lower, int upper) {
            int lo = m + 1; // the first index s.t. prefix[lo] - prefix[i] >= lower
            int hi = m + 1; // the first index s.t. prefix[hi] - prefix[i] > upper

            // For each index i in range [l, m], add hi - lo to `ans`.
            for (int i = l; i <= m; ++i) {
              while (lo <= r && prefix[lo] - prefix[i] < lower)
                ++lo;
              while (hi <= r && prefix[hi] - prefix[i] <= upper)
                ++hi;
              // 本轮对 ans 的贡献是 hi - lo。手推时保留累加前后的两个值，检查是否多算了一次。
              ans += hi - lo;
            }

            long[] sorted = new long[r - l + 1];
            int k = 0;     // sorted's index
            int i = l;     // left's index
            int j = m + 1; // right's index

            while (i <= m && j <= r)
              if (prefix[i] < prefix[j])
                sorted[k++] = prefix[i++];
              else
                sorted[k++] = prefix[j++];

            // Put the possible remaining left part into the sorted array.
            while (i <= m)
              sorted[k++] = prefix[i++];

            // Put the possible remaining right part into the sorted array.
            while (j <= r)
              sorted[k++] = prefix[j++];

            System.arraycopy(sorted, 0, prefix, l, sorted.length);
          }
        }
    }

    /**
     * 解法 3 · 分治
     * 时间 O(nlogn)，空间 O(n)
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0301_0400/s0327_count_of_range_sum/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int countRangeSum(int[] nums, int lower, int upper) {
                int n = nums.length;
                long[] sums = new long[n + 1];
                for (int i = 0; i < n; i++) {
                    sums[i + 1] = sums[i] + nums[i];
                }
                return countWhileMergeSort(sums, 0, n + 1, lower, upper);
            }

            private int countWhileMergeSort(long[] sums, int start, int end, int lower, int upper) {
                if (end - start <= 1) {
                    return 0;
                }
                // 1. 样例 1 中，观察本行执行后 mid 的变化（节选）  2 → 1 → 3。
                int mid = (start + end) / 2;
                int count =
                        countWhileMergeSort(sums, start, mid, lower, upper)
                                + countWhileMergeSort(sums, mid, end, lower, upper);
                int j = mid;
                int k = mid;
                int t = mid;
                long[] cache = new long[end - start];
                int r = 0;
                for (int i = start; i < mid; i++) {
                    while (k < end && sums[k] - sums[i] < lower) {
                        k++;
                    }
                    while (j < end && sums[j] - sums[i] <= upper) {
                        j++;
                    }
                    while (t < end && sums[t] < sums[i]) {
                        cache[r++] = sums[t++];
                    }
                    cache[r] = sums[i];
                    // 2. 本轮对 count 的贡献是 j - k。手推时保留累加前后的两个值，检查是否多算了一次。
                    count += j - k;
                    r++;
                }
                System.arraycopy(cache, 0, sums, start, t - start);
                return count;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(327, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":327,\"name\":\"countRangeSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[-2,5,-1],-2,2],\"expected\":3},{\"inputs\":[[0],0,0],\"expected\":1},{\"inputs\":[[-1,3,1,-1,6,-1,4,-4,8,-1,5,7,0],4,10],\"expected\":32},{\"inputs\":[[-4,-1,-2,-5,-8,-1,-5,5],-6,11],\"expected\":12},{\"inputs\":[[2,-2],-4,2],\"expected\":3},{\"inputs\":[[-4,3,-1,-4,-5,0,-5,-6,-8,-6,-4,8,-5],-3,-3],\"expected\":0},{\"inputs\":[[-5,-7],-1,12],\"expected\":0},{\"inputs\":[[-5,1,-5,-6,-1,8,7,5,-4,6,5,-7,4],-1,3],\"expected\":10},{\"inputs\":[[0,4,-7,-5,8],-3,3],\"expected\":6},{\"inputs\":[[5,-4,8,-5,5,6,6,6,1,-8,-8,3],-6,10],\"expected\":36},{\"inputs\":[[3,8,1,-7,3,-6,-6,-8,-6,-7,7],5,11],\"expected\":7},{\"inputs\":[[7,3,-6,1,5,-1,3,5,4,-4,1,2,-8,0],4,4],\"expected\":3},{\"inputs\":[[-2,8,-4],5,6],\"expected\":1},{\"inputs\":[[0,-3,8],-7,4],\"expected\":3},{\"inputs\":[[-7,4],-10,-4],\"expected\":1},{\"inputs\":[[8,8,2,-4],-10,8],\"expected\":6},{\"inputs\":[[-8,-6,6,-2,6,6],-7,-1],\"expected\":4},{\"inputs\":[[-2,8,-5,6,-1,0],1,7],\"expected\":10},{\"inputs\":[[2,3,-6],4,11],\"expected\":1},{\"inputs\":[[6,-5],-7,9],\"expected\":3},{\"inputs\":[[-3,7,4,-7,6,-4,-4],-5,4],\"expected\":18},{\"inputs\":[[-3,-4,-3,4,-4],0,11],\"expected\":3},{\"inputs\":[[1,-1,-2,-1,-6,0,-2,5,-5,0,-1,-7],-2,8],\"expected\":22},{\"inputs\":[[7,2],-5,10],\"expected\":3},{\"inputs\":[[5,8,5,5,4,5,-3],-9,-8],\"expected\":0},{\"inputs\":[[-6,-2,3,-8,3,2,0,0,-3],-5,12],\"expected\":34},{\"inputs\":[[-7,-8,-1],-6,10],\"expected\":1},{\"inputs\":[[-7,-8,-5,-4,6,0,1,0,-3],-4,7],\"expected\":25},{\"inputs\":[[1,8,6],1,9],\"expected\":4},{\"inputs\":[[8,1,8,2,-7,-6,3,6,-1,-1],-3,10],\"expected\":37},{\"inputs\":[[-8,7],-1,10],\"expected\":2},{\"inputs\":[[-2,3,-6,-1,-6,8,-8,-8,2,-5,-8,-1,-5,0,7],2,3],\"expected\":4},{\"inputs\":[[-2,1,3,-2,-2,5],5,5],\"expected\":2},{\"inputs\":[[7,-6,-6,-2,-7,1,6,1,3,-7,5,0,-6,5],0,7],\"expected\":34},{\"inputs\":[[5,6,-7,3,-5,1,-7,8,5,4,3,6,-2],5,6],\"expected\":8},{\"inputs\":[[1,8,-2,6,6,4,-2,-7,-5,4,5,-5],-1,4],\"expected\":18},{\"inputs\":[[1,-8,-5,-3,-5,-6,7,-7,3,6,-5],-2,5],\"expected\":12},{\"inputs\":[[0,-4,-6,-8,8,4,4,3],0,7],\"expected\":11},{\"inputs\":[[2,5,6,0,2],4,6],\"expected\":3},{\"inputs\":[[-8,6,-6,4,7,-6,-5,-8,2,0,3,-7,7,-6,8],3,9],\"expected\":20},{\"inputs\":[[-8,4,6,2,1,2,-6,8,-1,-2,8,-5,3,-8],-2,2],\"expected\":21},{\"inputs\":[[-2,-7,2,-4,-3,5,4,-1,-5,8,4,-6],2,4],\"expected\":16}]}";
}
