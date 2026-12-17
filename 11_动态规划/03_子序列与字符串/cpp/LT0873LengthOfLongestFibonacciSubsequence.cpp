// LeetCode 873 · 最长的斐波那契子序列的长度 / Length of Longest Fibonacci Subsequence · Medium
// 配套笔记  ../LT_0873_动态规划_最长的斐波那契子序列的长度.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6,7,8]] → 5
// 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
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
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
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
                    // 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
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
            // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for (int j = i + 1; j < A.size(); ++j) {
                int  x = A[i], y = A[j], l = 2;
                while (lookup.count(x + y)) {
                    y = x + y, x = y - x, ++l;
                }
                // 2. result 是滚动维护的历史最大值。新候选 l 不能改进时保留原值。
                result = max(result, l);
            }
        }
        return result > 2 ? result : 0;
    }
};
}

using Solution = method1::Solution;
