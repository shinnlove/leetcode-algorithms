// LeetCode 2144 · 打折购买糖果的最小开销 / Minimum Cost of Buying Candies With Discount · Easy
// 配套笔记  ../LT_2144_贪心_打折购买糖果的最小开销.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 5
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1246
// https://leetcode.cn/problems/minimum-cost-of-buying-candies-with-discount/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2144.Minimum%20Cost%20of%20Buying%20Candies%20With%20Discount/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 每买两颗可免费获得一颗不超过二者较便宜者的糖。为让免费糖尽可能贵，应优先把贵的糖放进付费位置。枚举分组是多余的。 按价格降序排列后，每三颗中的第三颗免费，总开销为全部价格减去这些位置。 排序后用切片 $cost[2::3]$ 求和并从总和中减去。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是糖果数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2144.Minimum%20Cost%20of%20Buying%20Candies%20With%20Discount/README.md
namespace method1 {
class Solution {
public:
    int minimumCost(vector<int>& cost) {
        sort(cost.rbegin(), cost.rend());
        int ans = 0;
        for (int i = 0; i < cost.size(); i += 3) {
            // 1. 本轮对 ans 的贡献是 cost[i]。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += cost[i];
            if (i < cost.size() - 1) {
                // 2. 本轮对 ans 的贡献是 cost[i + 1]。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += cost[i + 1];
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
