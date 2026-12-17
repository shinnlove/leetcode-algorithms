// LeetCode 873 · 最长的斐波那契子序列的长度 / Length of Longest Fibonacci Subsequence · Medium
// 11_动态规划 / 03_子序列与字符串 · 全局 #1088
// https://leetcode.cn/problems/length-of-longest-fibonacci-subsequence/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0873.Length%20of%20Longest%20Fibonacci%20Subsequence/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 在严格递增数组中找最长斐波那契子序列。 $n≤ 1000$，枚举前两项再向后跳可行，但对同一对结尾会重复。 令 $f[i][j]$ 为以 $arr[j],arr[i]$ 结尾的最长长度。若 $arr[i]-arr[j]$ 出现在 $j$ 之前，则可接在那对后面。长度至少为 $3$ 才更新答案。
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是数组 arr 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0873.Length%20of%20Longest%20Fibonacci%20Subsequence/README.md
namespace method1 {
class Solution {
public:
    int lenLongestFibSubseq(vector<int>& arr) {
        int n = arr.size();
        int f[n][n];
        memset(f, 0, sizeof(f));
        unordered_map<int, int> d;
        for (int i = 0; i < n; ++i) {
            d[arr[i]] = i;
            for (int j = 0; j < i; ++j) {
                f[i][j] = 2;
            }
        }

        int ans = 0;
        for (int i = 2; i < n; ++i) {
            for (int j = 1; j < i; ++j) {
                int t = arr[i] - arr[j];
                auto it = d.find(t);
                if (it != d.end() && it->second < j) {
                    int k = it->second;
                    f[i][j] = max(f[i][j], f[j][k] + 1);
                    ans = max(ans, f[i][j]);
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希集合
// 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n^2)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/length-of-longest-fibonacci-subsequence.cpp
namespace method2 {
// Time:  O(n^2)
// Space: O(n)

class Solution {
public:
    int lenLongestFibSubseq(vector<int>& A) {
        unordered_set<int> lookup(A.cbegin(), A.cend());
        int result = 0;
        for (int i = 0; i < A.size(); ++i) {
            for (int j = i + 1; j < A.size(); ++j) {
                int  x = A[i], y = A[j], l = 2;
                while (lookup.count(x + y)) {
                    y = x + y, x = y - x, ++l;
                }
                result = max(result, l);
            }
        }
        return result > 2 ? result : 0;
    }
};
}

using Solution = method1::Solution;
