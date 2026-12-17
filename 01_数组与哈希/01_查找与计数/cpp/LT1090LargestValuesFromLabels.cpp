// LeetCode 1090 · 受标签影响的最大值 / Largest Values From Labels · Medium
// 01_数组与哈希 / 01_查找与计数 · 全局 #1787
// https://leetcode.cn/problems/largest-values-from-labels/
// 贪心 + 排序 + 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1090.Largest%20Values%20From%20Labels/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 排序 + 哈希表
// 子集大小不超过 $numWanted$，同一标签至多 $useLimit$ 次，要值和最大。应优先取数值大的项，并用计数卡住标签配额。 $n≤ 2× 10^4$，排序后线性挑选即可。 把 $(value,label)$ 按值降序，扫描时若该标签未达上限则选入，直到选满 $numWanted$。 哈希表 $cnt$ 记录各标签已用次数。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是集合中的元素个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1090.Largest%20Values%20From%20Labels/README.md
namespace method1 {
class Solution {
public:
    int largestValsFromLabels(vector<int>& values, vector<int>& labels, int numWanted, int useLimit) {
        int n = values.size();
        vector<pair<int, int>> pairs(n);
        for (int i = 0; i < n; ++i) {
            pairs[i] = {-values[i], labels[i]};
        }
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(pairs.begin(), pairs.end());
        unordered_map<int, int> cnt;
        int ans = 0, num = 0;
        for (int i = 0; i < n && num < numWanted; ++i) {
            int v = -pairs[i].first, l = pairs[i].second;
            if (cnt[l] < useLimit) {
                ++cnt[l];
                ++num;
                ans += v;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
