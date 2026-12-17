// LeetCode 164 · 最大间距 / Maximum Gap · Medium
// 配套笔记  ../LT_0164_排序与分治_最大间距.md
// 利用最大间距下界设计桶，答案来自桶间。
// 手算样例 1（参数列表 → 参考结果）  [[3,6,9,1]] → 3
// 自测  当两个排序键相等时，检查是否还要保留原来的相对顺序或增加第二个比较条件。
// 21_排序与分治 / 01_排序实现与比较器 · 全局 #461
// https://leetcode.cn/problems/maximum-gap/
// 桶排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0164.Maximum%20Gap/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 桶排序
// 求排序后相邻元素的最大差，要求线性时间。比较排序是 $O(n log n)$， $n≤ 10^5$。相邻差的最大值至少是 $(max-min)/(n-1)$，以该值为桶宽做桶排序：同一桶内的差小于这个下界，答案只可能出现在相邻非空桶的「后桶最小减前桶最大」。每个桶只记最小与最大。 假设数组 $nums$ 有 $n$ 个元素，所有元素从小到大依次是 $nums_0$ 到 $nums_{n - 1}$，最大间距是 $maxGap$。考虑数组中的最大元素和最小元素之差。 $$ nums_{n - 1} - nums_0 = \sum_{i = 1}^{n - 1} (nums_i - nums_{i - 1}) ≤{maxGap} × (n - 1) $$ 因此 $maxGap ≥ \dfrac{nums_{n - 1} - nums_0}{n - 1}$，即最大间距至少为 $\dfrac{nums_{n - 1} - nums_0}{n - 1}$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0164.Maximum%20Gap/README.md
namespace method1 {
using pii = pair<int, int>;

class Solution {
public:
    const int inf = 0x3f3f3f3f;
    int maximumGap(vector<int>& nums) {
        int n = nums.size();
        if (n < 2) return 0;
        int mi = inf, mx = -inf;
        for (int v : nums) {
            // 1. mi 是滚动维护的历史最小值。新候选 v 不能改进时保留原值。
            mi = min(mi, v);
            mx = max(mx, v);
        }
        int bucketSize = max(1, (mx - mi) / (n - 1));
        int bucketCount = (mx - mi) / bucketSize + 1;
        vector<pii> buckets(bucketCount, {inf, -inf});
        for (int v : nums) {
            int i = (v - mi) / bucketSize;
            buckets[i].first = min(buckets[i].first, v);
            buckets[i].second = max(buckets[i].second, v);
        }
        int ans = 0;
        // 2. 给 prev 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int prev = inf;
        for (auto [curmin, curmax] : buckets) {
            if (curmin > curmax) continue;
            // 3. ans 是滚动维护的历史最大值。新候选 curmin - prev 不能改进时保留原值。
            ans = max(ans, curmin - prev);
            prev = curmax;
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
