// LeetCode 2465 · 不同的平均值数目 / Number of Distinct Averages · Easy
// 02_双指针 / 01_相向与同向指针 · 全局 #1181
// https://leetcode.cn/problems/number-of-distinct-averages/
// 排序、题解实现、排序, 双指针, 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2465.Number%20of%20Distinct%20Averages/README.md
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-distinct-averages.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序
// 每次取当前最小与最大，平均值种类数即不同的 $(min+max)$ 个数（差 $2$ 倍只是常数）。 $n ≤ 100$，排序后首尾配对，用集合去重。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2465.Number%20of%20Distinct%20Averages/README.md
namespace method1 {
class Solution {
public:
    int distinctAverages(vector<int>& nums) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(nums.begin(), nums.end());
        unordered_set<int> s;
        int n = nums.size();
        for (int i = 0; i < n >> 1; ++i) {
            s.insert(nums[i] + nums[n - i - 1]);
        }
        return s.size();
    }
};
}

// 解法 2 · 排序与位运算
// 方法一用集合长度。改为哈希计数，第一次出现某和时答案加一，种类数相同。
// 排序 O(n log n)，对称两端构造 n/2 个和，去重期望 O(n) 时间与 O(n) 空间。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2465.Number%20of%20Distinct%20Averages/README.md
namespace method2 {
class Solution {
public:
    int distinctAverages(vector<int>& nums) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(nums.begin(), nums.end());
        int cnt[201]{};
        int n = nums.size();
        int ans = 0;
        for (int i = 0; i < n >> 1; ++i) {
            if (++cnt[nums[i] + nums[n - i - 1]] == 1) {
                ++ans;
            }
        }
        return ans;
    }
};
}

// 解法 3 · 排序, 双指针, 哈希表
// 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-distinct-averages.cpp
namespace method3 {
// Time:  O(nlogn)
// Space: O(n)

// sort, two pointers, hash table
class Solution {
public:
    int distinctAverages(vector<int>& nums) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(begin(nums), end(nums));
        unordered_set<int> lookup;
        for (int left = 0, right = size(nums) - 1; left < right; ++left, --right) {
            lookup.emplace(nums[left] + nums[right]);
        }
        return size(lookup);
    }
};
}

using Solution = method1::Solution;
