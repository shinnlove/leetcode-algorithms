package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;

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
 * LeetCode 673 · 最长递增子序列的个数 / Number of Longest Increasing Subsequence · Medium
 * 11_动态规划 / 03_子序列与字符串 · 全局 #401
 * https://leetcode.cn/problems/number-of-longest-increasing-subsequence/
 * 动态规划、树状数组、递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0673.Number%20of%20Longest%20Increasing%20Subsequence/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-longest-increasing-subsequence.md
 */
public class LT0673NumberOfLongestIncreasingSubsequence {
    public int findNumberOfLIS(int[] nums) {
        return new Method1.Solution().findNumberOfLIS(nums);
    }

    public int findNumberOfLISV2(int[] nums) {
        return new Method2.Solution().findNumberOfLIS(nums);
    }

    public int findNumberOfLISV3(int[] nums) {
        return new Method3.Solution().findNumberOfLIS(nums);
    }

    /**
     * 解法 1 · 动态规划
     * 既要 LIS 长度也要条数。只记长度会漏掉并列最长的组合。 $n≤ 2000$，平方 DP 可过。 $f[i]$、 $cnt[i]$ 分别为以 $i$ 结尾的最长长度与条数。 $nums[j]<nums[i]$ 时按 $f[j]+1$ 更新或累加。最后把长度为全局最大的 $cnt$ 相加。 我们定义 $f[i]$ 表示以 $nums[i]$ 结尾的最长递增子序列的长度，定义 $cnt[i]$ 表示以 $nums[i]$ 结尾的最长递增子序列的个数。初始时 $f[i]=1$, $cnt[i]=1$。另外，定义 $mx$ 表示最长递增子序列的长度，定义 $ans$ 表示最长递增子序列的个数。 对于每一个 $nums[i]$，我们枚举 $nums[0:i-1]$ 中的所有元素 $nums[j]$，如果 $nums[j] \lt nums[i]$，则 $nums[i]$ 可以接在 $nums[j]$ 后面，形成一个更长的递增子序列。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0673.Number%20of%20Longest%20Increasing%20Subsequence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findNumberOfLIS(int[] nums) {
                // 既要 LIS 长度也要条数。只记长度会漏掉并列最长的组合。 n\le 2000，平方 DP 可过。 f[i]、 cnt[i] 分别为以 i 结尾的最长长度与条数。 nums[j]<nums[i] 时按 f[j]+1 更新或累加。最后把长度为全局最大的 cnt 相加。
                int n = nums.length;
                int[] f = new int[n];
                int[] cnt = new int[n];
                int mx = 0, ans = 0;
                for (int i = 0; i < n; ++i) {
                    // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                    f[i] = 1;
                    cnt[i] = 1;
                    for (int j = 0; j < i; ++j) {
                        if (nums[j] < nums[i]) {
                            if (f[i] < f[j] + 1) {
                                f[i] = f[j] + 1;
                                cnt[i] = cnt[j];
                            } else if (f[i] == f[j] + 1) {
                                cnt[i] += cnt[j];
                            }
                        }
                    }
                    if (mx < f[i]) {
                        mx = f[i];
                        ans = cnt[i];
                    } else if (mx == f[i]) {
                        ans += cnt[i];
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 树状数组
     * 平方枚举前驱是瓶颈。值域离散后，树状数组按值维护「更小元素上的最长长度与条数」，查询与更新各 $O(log n)$。 我们可以用树状数组维护前缀区间的最长递增子序列的长度和个数。我们将数组 $nums$ 中的元素去重并排序，得到数组 $arr$，然后我们枚举 $nums$ 中的每一个元素 $x$，在数组 $arr$ 中二分查找 $x$ 的位置 $i$，然后查询 $[1,i-1]$ 的最长递增子序列的长度和个数，记为 $v$ 和 $cnt$，然后更新 $[i]$ 的最长递增子序列的长度和个数为 $v+1$ 和 $max(cnt,1)$。最后，我们查询 $[1,m]$ 的最长递增子序列的长度和个数，其中 $m$ 是数组 $arr$ 的长度，即为答案。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0673.Number%20of%20Longest%20Increasing%20Subsequence/README.md
     */
    public static class Method2 {
        public static class BinaryIndexedTree {
            private int n;
            private int[] c;
            private int[] d;

            public BinaryIndexedTree(int n) {
                this.n = n;
                c = new int[n + 1];
                d = new int[n + 1];
            }

            public void update(int x, int v, int cnt) {
                // 平方枚举前驱是瓶颈。值域离散后，树状数组按值维护「更小元素上的最长长度与条数」，查询与更新各 O(\log n)。
                while (x <= n) {
                    if (c[x] < v) {
                        c[x] = v;
                        d[x] = cnt;
                    } else if (c[x] == v) {
                        d[x] += cnt;
                    }
                    x += x & -x;
                }
            }

            public int[] query(int x) {
                int v = 0, cnt = 0;
                while (x > 0) {
                    if (c[x] > v) {
                        v = c[x];
                        cnt = d[x];
                    } else if (c[x] == v) {
                        cnt += d[x];
                    }
                    x -= x & -x;
                }
                return new int[] {v, cnt};
            }
        }

        public static class Solution {
            public int findNumberOfLIS(int[] nums) {
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                int[] arr = Arrays.stream(nums).distinct().sorted().toArray();
                int m = arr.length;
                BinaryIndexedTree tree = new BinaryIndexedTree(m);
                for (int x : nums) {
                    int i = Arrays.binarySearch(arr, x) + 1;
                    int[] t = tree.query(i - 1);
                    int v = t[0];
                    int cnt = t[1];
                    tree.update(i, v + 1, Math.max(cnt, 1));
                }
                return tree.query(m)[1];
            }
        }
    }

    /**
     * 解法 3 · 递归
     * The brute force approach explores every possible increasing subsequence by trying each element as a potential starting point. From each position, we recursively extend the subsequence by considering all future elements that are strictly greater than the current one. As we explore, we track the longest length found so far and count how many subsequences achieve that length. If we find a longer subsequence, we reset the count…
     * 时间: O(n ^ n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-longest-increasing-subsequence.md
     */
    public static class Method3 {
        public static class Solution {
            private int LIS = 0;
            private int res = 0;

            public int findNumberOfLIS(int[] nums) {
                for (int i = 0; i < nums.length; i++) {
                    dfs(nums, i, 1);
                }
                return res;
            }

            private void dfs(int[] nums, int i, int length) {
                if (LIS < length) {
                    LIS = length;
                    res = 1;
                } else if (LIS == length) {
                    res++;
                }

                for (int j = i + 1; j < nums.length; j++) {
                    if (nums[j] <= nums[i]) {
                        continue;
                    }
                    dfs(nums, j, length + 1);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(673, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":673,\"name\":\"findNumberOfLIS\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,5,4,7]],\"expected\":2},{\"inputs\":[[2,2,2,2,2]],\"expected\":5}]}";
}
