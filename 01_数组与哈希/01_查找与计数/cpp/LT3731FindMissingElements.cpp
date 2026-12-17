// LeetCode 3731 · 找出缺失的元素 / Find Missing Elements · Easy
// 配套笔记  ../LT_3731_数组与哈希_找出缺失的元素.md
// 手算样例 1（参数列表 → 参考结果）  [[1,4,2,5]] → [3]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #715
// https://leetcode.cn/problems/find-missing-elements/
// 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3731.Find%20Missing%20Elements/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 范围由数组最小、最大值确定，缺失值即该闭区间中未出现者。 $n≤ 100$，放入集合后扫描 $(mn,mx)$ 即可按升序列出。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3731.Find%20Missing%20Elements/README.md
namespace method1 {
class Solution {
public:
    vector<int> findMissingElements(vector<int>& nums) {
        int mn = 100, mx = 0;
        unordered_set<int> s;
        for (int x : nums) {
            // mn 是滚动维护的历史最小值。新候选 x 不能改进时保留原值。
            mn = min(mn, x);
            mx = max(mx, x);
            s.insert(x);
        }
        vector<int> ans;
        for (int x = mn + 1; x < mx; ++x) {
            if (!s.count(x)) {
                ans.push_back(x);
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
