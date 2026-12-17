// LeetCode 3732 · 一次替换后的三元素最大乘积 / Maximum Product of Three Elements After One Replacement · Medium
// 配套笔记  ../LT_3732_贪心_一次替换后的三元素最大乘积.md
// 手算样例 1（参数列表 → 参考结果）  [[-5,7,0]] → 3500000
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1878
// https://leetcode.cn/problems/maximum-product-of-three-elements-after-one-replacement/
// 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3732.Maximum%20Product%20of%20Three%20Elements%20After%20One%20Replacement/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 必须改恰好一个元素，替换值可取到 $\pm 10^5$。乘积最大只可能来自「两个最小负数再乘 $10^5$」「两个最大正数再乘 $10^5$」或「最小与最大再乘 $-10^5$」。排序后这四个端点即可比较。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3732.Maximum%20Product%20of%20Three%20Elements%20After%20One%20Replacement/README.md
namespace method1 {
class Solution {
public:
    long long maxProduct(vector<int>& nums) {
        // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(nums.begin(), nums.end());
        int n = nums.size();
        long long a = nums[0], b = nums[1];
        long long c = nums[n - 2], d = nums[n - 1];
        const int x = 100000;
        return max({a * b * x, c * d * x, -a * d * x});
    }
};
}

// 解法 2 · 贪心
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-product-of-three-elements-after-one-replacement.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

// greedy
class Solution {
public:
    long long maxProduct(vector<int>& nums) {
        static const int L = 2;

        vector<int> top(L);
        for (auto x : nums) {
            x = abs(x);
            for (auto& y: top) {
                // 边界自测  令 x 恰好等于 y，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (x > y) {
                    swap(x, y);
                }
            }
        }
        return 1e5 * top[0] * top[1];
    }
};
}

using Solution = method1::Solution;
