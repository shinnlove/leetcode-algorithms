// LeetCode 594 · 最长和谐子序列 / Longest Harmonious Subsequence · Easy
// 配套笔记  ../LT_0594_数组与哈希_最长和谐子序列.md
// 候选值只能相差一，比较相邻频次。
// 手算样例 1（参数列表 → 参考结果）  [[1,3,2,2,5,2,3,7]] → 5
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #458
// https://leetcode.cn/problems/longest-harmonious-subsequence/
// 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0594.Longest%20Harmonious%20Subsequence/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 和谐子序列的最大值与最小值之差恰为 $1$。子序列可打乱顺序，因此只关心取值。枚举所有子序列不现实。 计数每个值的出现次数。对每个 $x$，若 $x+1$ 也出现，则 $cnt[x]+cnt[x+1]$ 就是以这两值为元素的最长和谐子序列。取这些长度的最大。 我们可以用一个哈希表 $cnt$ 记录数组 $nums$ 中每个元素出现的次数，然后遍历哈希表中的每个键值对 $(x, c)$，如果哈希表中存在键 $x + 1$，那么 $nums$ 中元素 $x$ 和 $x + 1$ 出现的次数之和 $c + cnt[x + 1]$ 就是一个和谐子序列，我们只需要在所有和谐子序列中找到最大的长度即可。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0594.Longest%20Harmonious%20Subsequence/README.md
namespace method1 {
class Solution {
public:
    int findLHS(vector<int>& nums) {
        unordered_map<int, int> cnt;
        for (int x : nums) {
            // 1. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[x];
        }
        int ans = 0;
        for (auto& [x, c] : cnt) {
            if (cnt.contains(x + 1)) {
                // 2. ans 是滚动维护的历史最大值。新候选 c + cnt[x + 1] 不能改进时保留原值。
                ans = max(ans, c + cnt[x + 1]);
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
