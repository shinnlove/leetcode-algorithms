// LeetCode 217 · 存在重复元素 / Contains Duplicate · Easy
// 配套笔记  ../LT_0217_数组与哈希_存在重复元素.md
// 判断是否有重复。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,1]] → true
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #236
// https://leetcode.cn/problems/contains-duplicate/
// 排序、哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0217.Contains%20Duplicate/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 双重循环比较任意一对元素可行，但 $n$ 较大时偏慢。相等元素在排序后必然相邻。 为此先排序，再检查相邻两项是否相等。 我们先对数组 `nums` 进行排序。 然后遍历数组，如果存在相邻两个元素相同，说明数组中存在重复元素，直接返回 `true`。 否则，遍历结束，返回 `false`。
// 时间复杂度 O(n log n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0217.Contains%20Duplicate/README.md
namespace method1 {
class Solution {
public:
    bool containsDuplicate(vector<int>& nums) {
        // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(nums.begin(), nums.end());
        for (int i = 0; i < nums.size() - 1; ++i) {
            if (nums[i] == nums[i + 1]) {
                return true;
            }
        }
        return false;
    }
};
}

// 解法 2 · 哈希表
// 排序改变相对次序且为 $O(n log n)$。只需判定是否出现过，哈希表一次扫描即可。 元素第二次进入集合则存在重复。 遍历数组，将出现过的元素记录在哈希表 $s$ 中。若元素第二次出现时，说明数组中存在重复元素，直接返回 `true`。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0217.Contains%20Duplicate/README.md
namespace method2 {
class Solution {
public:
    bool containsDuplicate(vector<int>& nums) {
        unordered_set<int> s(nums.begin(), nums.end());
        return s.size() < nums.size();
    }
};
}

using Solution = method1::Solution;
