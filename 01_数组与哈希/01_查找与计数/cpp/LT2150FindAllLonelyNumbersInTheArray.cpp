// LeetCode 2150 · 找出数组中的所有孤独数字 / Find All Lonely Numbers in the Array · Medium
// 配套笔记  ../LT_2150_数组与哈希_找出数组中的所有孤独数字.md
// 手算样例 1（参数列表 → 参考结果）  [[10,6,5,8]] → [10,8]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1892
// https://leetcode.cn/problems/find-all-lonely-numbers-in-the-array/
// 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2150.Find%20All%20Lonely%20Numbers%20in%20the%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 孤独数字出现恰好一次，且相邻整数都不在数组中。排序后看左右邻居需要处理重复与边界，哈希计数可一次完成三项条件。 先统计频次，再筛选 $v=1$ 且 $x-1$、 $x+1$ 均未出现的键。 时间和空间均为 $O(n)$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2150.Find%20All%20Lonely%20Numbers%20in%20the%20Array/README.md
namespace method1 {
class Solution {
public:
    vector<int> findLonely(vector<int>& nums) {
        unordered_map<int, int> cnt;
        for (int x : nums) {
            // cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[x]++;
        }
        vector<int> ans;
        for (auto& [x, v] : cnt) {
            if (v == 1 && !cnt.contains(x - 1) && !cnt.contains(x + 1)) {
                ans.push_back(x);
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
