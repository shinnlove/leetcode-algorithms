// LeetCode 3583 · 统计特殊三元组 / Count Special Triplets · Medium
// 01_数组与哈希 / 01_查找与计数 · 全局 #1473
// https://leetcode.cn/problems/count-special-triplets/
// 枚举中间数字 + 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3583.Count%20Special%20Triplets/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举中间数字 + 哈希表
// 特殊三元组满足 $nums[i]=nums[k]=2· nums[j]$。枚举两端为 $O(n^2)$；改为枚举中间 $j$，左右 $2x$ 的出现次数之积即贡献。 先把全体计入 $right$，从左扫 $x$：先从右侧减去当前，累加 $left[2x]·right[2x]$，再把 $x$ 加入左侧。模 $10^9+7$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3583.Count%20Special%20Triplets/README.md
namespace method1 {
class Solution {
public:
    int specialTriplets(vector<int>& nums) {
        unordered_map<int, int> left, right;
        for (int x : nums) {
            right[x]++;
        }
        long long ans = 0;
        const int mod = 1e9 + 7;
        for (int x : nums) {
            right[x]--;
            ans = (ans + 1LL * left[x * 2] * right[x * 2] % mod) % mod;
            left[x]++;
        }
        return (int) ans;
    }
};
}

// 解法 2 · 动态规划
// 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-special-triplets.cpp
namespace method2 {
// Time:  O(n)
// Space: O(n)

// dp
class Solution {
public:
    int specialTriplets(vector<int>& nums) {
        static const int MOD = 1e9 + 7;

        int result = 0;
        vector<unordered_map<int, int>> dp(2);
        for (const auto& x : nums) {
            if (x % 2 == 0 && dp[1].count(x / 2)) {
                result = (result + dp[1][x / 2]) % MOD;
            }
            if (dp[0].count(2 * x)) {
                // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
                dp[1][x] = (dp[1][x] + dp[0][2 * x]) % MOD;
            }
            dp[0][x] = (dp[0][x] + 1) % MOD;
        }
        return result;
    }
};
}

using Solution = method1::Solution;
