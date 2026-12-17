// LeetCode 3020 · 子集中元素的最大数量 / Find the Maximum Number of Elements in Subset · Medium
// 配套笔记  ../LT_3020_数组与哈希_子集中元素的最大数量.md
// 手算样例 1（参数列表 → 参考结果）  [[5,4,1,2,2]] → 3
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #747
// https://leetcode.cn/problems/find-the-maximum-number-of-elements-in-subset/
// 哈希表 + 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3020.Find%20the%20Maximum%20Number%20of%20Elements%20in%20Subset/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 枚举
// 子集须排成 $x, x^2, x^4, \ldots, x^{2^{k}}, \ldots, x^4, x^2, x$，长度为奇数， $n ≤ 10^5$。枚举所有子集不可行。 链由反复平方确定，中间元素只出现一次，其余每个值需要偶数次。从每个 $x$ 沿平方走，直到次数不足 $2$。 $x=1$ 的平方链退化，单独按「尽量取奇数长度」处理。哈希表提供 $O(1)$ 次数查询。 我们用一个哈希表 $cnt$ 记录数组 $nums$ 中每个元素出现的次数。对于每个元素 $x$，我们可以将其不断平方，直到其值在哈希表 $cnt$ 中的出现次数小于 $2$ 为止。此时，我们判断 $x$ 在哈希表 $cnt$ 中的出现次数是否为 $1$，如果是则说明 $x$ 仍然可以被选入子集中，否则我们需要从子集中删除一个元素，确保子集个数为奇数。然后我们更新答案。继续枚举下一个元素。 注意我们需要特殊处理 $x = 1$ 的情况。
// 时间复杂度 O(n log log M)，空间复杂度 O(n)。其中 n 和 M 分别是数组 nums 的长度和数组 nums 中的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3020.Find%20the%20Maximum%20Number%20of%20Elements%20in%20Subset/README.md
namespace method1 {
class Solution {
public:
    int maximumLength(vector<int>& nums) {
        unordered_map<long long, int> cnt;
        for (int x : nums) {
            // 1. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[x];
        }
        int ans = cnt[1] - (cnt[1] % 2 ^ 1);
        cnt.erase(1);
        for (auto [v, _] : cnt) {
            int t = 0;
            long long x = v;
            while (cnt.count(x) && cnt[x] > 1) {
                x = x * x;
                t += 2;
            }
            t += cnt.count(x) ? 1 : -1;
            // 2. ans 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
            ans = max(ans, t);
        }
        return ans;
    }
};
}

// 解法 2 · 频数表, 动态规划
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-maximum-number-of-elements-in-subset.cpp
namespace method2 {
// Time:  O(n)
// Space: O(n)

// freq table, dp
class Solution {
public:
    int maximumLength(vector<int>& nums) {
        unordered_map<int64_t, int> cnt;
        for (const auto& x : nums) {
            // 1. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[x];
        }
        unordered_map<int64_t, int> dp;
        int result = 0;
        for (const auto& k_v : cnt) {
            int64_t x = k_v.first;
            if (x == 1) {
                // 2. result 是滚动维护的历史最大值。新候选 cnt[x] - (cnt[x] % 2 == 0 ? 1 : 0) 不能改进时保留原值。
                result = max(result, cnt[x] - (cnt[x] % 2 == 0 ? 1 : 0));
                continue;
            }
            vector<int> stk;
            for (; !dp.count(x) && cnt.count(x) && cnt[x] >= 2; x *= x) {
                stk.emplace_back(x);
            }
            if (!dp.count(x)) {
                if (!cnt.count(x)) {
                    x = stk.back(); stk.pop_back();
                }
                dp[x] = 1;
            }
            int l = dp[x];
            while (!empty(stk)) {
                l += 2;
                dp[stk.back()] = l; stk.pop_back();
            }
            // 3. result 是滚动维护的历史最大值。新候选 l 不能改进时保留原值。
            result = max(result, l);
        }
        return result;
    }
};
}

using Solution = method1::Solution;
