// LeetCode 1090 · 受标签影响的最大值 / Largest Values From Labels · Medium
// 配套笔记  ../LT_1090_数组与哈希_受标签影响的最大值.md
// 手算样例 1（参数列表 → 参考结果）  [[5,4,3,2,1],[1,1,2,2,3],3,1] → 9
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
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
        // 1. 先确定 pairs 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
        sort(pairs.begin(), pairs.end());
        unordered_map<int, int> cnt;
        int ans = 0, num = 0;
        for (int i = 0; i < n && num < numWanted; ++i) {
            int v = -pairs[i].first, l = pairs[i].second;
            if (cnt[l] < useLimit) {
                // 2. cnt 以 l 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                ++cnt[l];
                ++num;
                // 3. 本轮对 ans 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += v;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
