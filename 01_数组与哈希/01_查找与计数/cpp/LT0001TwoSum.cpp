// LeetCode 1 · 两数之和 / Two Sum · Easy
// 配套笔记  ../LT_0001_数组与哈希_两数之和.md
// 手算样例 1（参数列表 → 参考结果）  [[2,7,11,15],9] → [0,1]
// 自测  [3,3] 的目标是 6。若查到的是自身下标，这一对仍然无效。试一试把补数查询移到写入之前。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1
// https://leetcode.cn/problems/two-sum/
// 单遍哈希、带原下标排序与相向双指针、枚举下标对
// https://leetcode.cn/problems/two-sum/solution/liang-shu-zhi-he-by-leetcode-solution/
// 本版编写 · 排序与双指针对照
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 单遍哈希
// 先查询左侧前缀中的补数，再记录当前下标。查表时当前下标尚未入表，所以相等值也需要两个位置。
// 时间均摊 O(n)，空间 O(n)。
// 参考 https://leetcode.cn/problems/two-sum/solution/liang-shu-zhi-he-by-leetcode-solution/
namespace method1 {
class Solution {
public:
    vector<int> twoSum(vector<int>& nums, int target) {
        // 1. seen 把已读数值映射到一个可用的原下标，题目要返回位置。
        unordered_map<int, int> seen;
        for (int j = 0; j < static_cast<int>(nums.size()); ++j) {
            // 查询左侧已经出现的补数，再记录当前位置。
            auto it = seen.find(target - nums[j]);
            if (it != seen.end()) return {it->second, j};
            // 2. 写在查询之后，保证当前元素无法和自己配对。
            seen[nums[j]] = j;
        }
        throw invalid_argument("No pair");
    }
};
}

// 解法 2 · 带原下标排序与相向双指针
// 先建立数值和下标的对。若最小值与最大值之和仍偏小，可排除左端与任何更小值的组合。
// 时间 O(n log n)，空间 O(n)。
// 本版编写 · 排序与双指针对照
namespace method2 {
class Solution {
public:
    vector<int> twoSum(vector<int>& nums, int target) {
        vector<pair<int,int>> pairs;
        for (int i = 0; i < static_cast<int>(nums.size()); ++i) pairs.emplace_back(nums[i], i);
        // 1. 按值排序，保留成对的原下标供最后返回。
        sort(pairs.begin(), pairs.end());
        for (int lo = 0, hi = static_cast<int>(pairs.size()) - 1; lo < hi;) {
            long long total = static_cast<long long>(pairs[lo].first) + pairs[hi].first;
            // 2. 命中时返回原数组位置。排序后的左右游标不一定等于原位置。
            if (total == target) return {pairs[lo].second, pairs[hi].second};
            // 有序性使 lo 或 hi 的全部剩余候选配对可一起排除。
            if (total < target) ++lo; else --hi;
        }
        throw invalid_argument("No pair");
    }
};
}

// 解法 3 · 枚举下标对
// 依次固定左下标，只检查更靠右的位置，每个无序下标对仅出现一次。
// 时间 O(n²)，空间 O(1)。
// 参考 https://leetcode.cn/problems/two-sum/solution/liang-shu-zhi-he-by-leetcode-solution/
namespace method3 {
class Solution {
public:
    vector<int> twoSum(vector<int>& nums, int target) {
        for (int i = 0; i < static_cast<int>(nums.size()); ++i)
            // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for (int j = i + 1; j < static_cast<int>(nums.size()); ++j)
                // 固定第一个下标，只枚举严格位于它右侧的候选。
                if (static_cast<long long>(nums[i]) + nums[j] == target) return {i, j};
        throw invalid_argument("No pair");
    }
};
}

using Solution = method1::Solution;
