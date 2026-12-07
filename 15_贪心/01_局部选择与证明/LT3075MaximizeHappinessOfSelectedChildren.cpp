// LeetCode 3075 · 幸福值最大化的选择方案 / Maximize Happiness of Selected Children · Medium
// 15_贪心 / 01_局部选择与证明 · 全局 #1461
// https://leetcode.cn/problems/maximize-happiness-of-selected-children/
// 贪心 + 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3075.Maximize%20Happiness%20of%20Selected%20Children/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 排序
// 每次选一个孩子，其余未选者幸福值减 $1$（不低于 $0$）。 $n ≤ 2 × 10^5$，选 $k$ 个。 后选的人会被前面的选择连减多次，因此应先选当前幸福值更大者，第 $i$ 个被选者实际贡献 $max(h-i,0)$。 降序排序后取前 $k$ 项按上式求和。
// 时间复杂度 O(n log n + k)，空间复杂度 O(log n)。其中 n 是数组 happiness 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3075.Maximize%20Happiness%20of%20Selected%20Children/README.md
namespace method1 {
class Solution {
public:
    long long maximumHappinessSum(vector<int>& happiness, int k) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(happiness.rbegin(), happiness.rend());
        long long ans = 0;
        for (int i = 0, n = happiness.size(); i < k; ++i) {
            int x = happiness[i] - i;
            ans += max(x, 0);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
