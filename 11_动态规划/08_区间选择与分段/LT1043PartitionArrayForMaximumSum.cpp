// LeetCode 1043 · 分隔数组以得到最大和 / Partition Array for Maximum Sum · Medium
// 11_动态规划 / 08_区间选择与分段 · 全局 #427
// https://leetcode.cn/problems/partition-array-for-maximum-sum/
// 动态规划、递归、动态规划 (自顶向下)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1043.Partition%20Array%20for%20Maximum%20Sum/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/partition-array-for-maximum-sum.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 划分方案数为指数， $n≤ 500$、 $k≤ n$ 不能枚举全部切法。最后一段长度至多为 $k$，其贡献等于该段最大值乘长度，之前的部分是规模更小的同类问题。 令 $f[i]$ 为前 $i$ 个元素的最大和。从 $i$ 往左枚举最后一段起点 $j$，同时维护段内最大值 $mx$，用 $f[j-1]+mx·(i-j+1)$ 更新。 按 $i$ 递增填表，答案为 $f[n]$。 我们定义 $f[i]$ 表示将数组的前 $i$ 个元素分隔成若干个子数组，最终的最大元素和。初始时 $f[i]=0$，答案为 $f[n]$。 我们考虑如何计算 $f[i]$，其中 $i ≥ 1$。 对于 $f[i]$，它的最后一个元素是 $arr[i-1]$。
// 时间复杂度 O(nk)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1043.Partition%20Array%20for%20Maximum%20Sum/README.md
namespace method1 {
class Solution {
public:
    int maxSumAfterPartitioning(vector<int>& arr, int k) {
        int n = arr.size();
        int f[n + 1];
        memset(f, 0, sizeof(f));
        for (int i = 1; i <= n; ++i) {
            int mx = 0;
            for (int j = i; j > max(0, i - k); --j) {
                mx = max(mx, arr[j - 1]);
                f[i] = max(f[i], f[j - 1] + mx * (i - j + 1));
            }
        }
        return f[n];
    }
};
}

// 解法 2 · 递归
// We need to partition the array into subarrays of length at most k, where each element in a subarray becomes the maximum value of that subarray. The goal is to maximize the total sum after this transformation. At each position, we have a choice: end the current subarray at any of the next k positions. For each choice, we calculate the contribution (maximum element times subarray length) and recursively solve the remaining ar…
// 时间: O(k ^ n) 空间: O(n) for recursion stack.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/partition-array-for-maximum-sum.md
namespace method2 {
class Solution {
public:
    int maxSumAfterPartitioning(vector<int>& arr, int k) {
        return dfs(0, arr, k);
    }

private:
    int dfs(int i, vector<int>& arr, int k) {
        if (i >= arr.size()) {
            return 0;
        }

        int cur_max = 0, res = 0;
        for (int j = i; j < min((int)arr.size(), i + k); j++) {
            cur_max = max(cur_max, arr[j]);
            int window_size = j - i + 1;
            res = max(res, dfs(j + 1, arr, k) + cur_max * window_size);
        }

        return res;
    }
};
}

// 解法 3 · 动态规划 (自顶向下)
// The recursive solution has overlapping subproblems. When we compute the maximum sum starting from index `i`, we might need this value multiple times from different partition choices. By caching results, we avoid redundant calculations. This is the memoized version of the recursive approach. We store computed results in a cache and return them directly when we encounter the same subproblem again.
// 时间: O(n * k) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/partition-array-for-maximum-sum.md
namespace method3 {
class Solution {
public:
    int maxSumAfterPartitioning(vector<int>& arr, int k) {
        vector<int> cache(arr.size() + 1, -1);
        cache[arr.size()] = 0;
        return dfs(0, arr, k, cache);
    }

private:
    int dfs(int i, vector<int>& arr, int k, vector<int>& cache) {
        if (cache[i] != -1) {
            return cache[i];
        }

        int cur_max = 0, res = 0;
        for (int j = i; j < min((int)arr.size(), i + k); j++) {
            cur_max = max(cur_max, arr[j]);
            int window_size = j - i + 1;
            res = max(res, dfs(j + 1, arr, k, cache) + cur_max * window_size);
        }

        return cache[i] = res;
    }
};
}

using Solution = method1::Solution;
