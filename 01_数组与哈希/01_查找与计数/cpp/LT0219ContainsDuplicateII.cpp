// LeetCode 219 · 存在重复元素 II / Contains Duplicate II · Easy
// 配套笔记  ../LT_0219_数组与哈希_存在重复元素_II.md
// 增加下标距离限制，维护最近出现位置。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,1],3] → true
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #135
// https://leetcode.cn/problems/contains-duplicate-ii/
// 哈希表、哈希集合、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0219.Contains%20Duplicate%20II/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/contains-duplicate-ii.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 除值相等外，还要求下标差不超过 $k$。排序会打乱下标，需额外记录位置。 哈希表保存每个值最近一次出现的下标，扫到相同值时检查间距即可。 我们用一个哈希表 $d$ 存放最近遍历到的数以及对应的下标。 遍历数组 $nums$，对于当前遍历到的元素 $nums[i]$，如果在哈希表中存在，并且下标与当前元素的下标之差不超过 $k$，则返回 $true$，否则将当前元素加入哈希表中。 遍历结束后，返回 $false$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0219.Contains%20Duplicate%20II/README.md
namespace method1 {
class Solution {
public:
    bool containsNearbyDuplicate(vector<int>& nums, int k) {
        unordered_map<int, int> d;
        for (int i = 0; i < nums.size(); ++i) {
            if (d.count(nums[i]) && i - d[nums[i]] <= k) {
                return true;
            }
            d[nums[i]] = i;
        }
        return false;
    }
};
}

// 解法 2 · 哈希集合
// We only need to check for duplicates within a sliding window of size `k`. Using a hash set, we maintain exactly the elements in the current window. If a new element already exists in the set, we found a duplicate within distance `k`. We slide the window by removing the leftmost element when the window exceeds size `k`.
// 时间: O(n) 空间: O(min(n, k))
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/contains-duplicate-ii.md
namespace method2 {
class Solution {
public:
    bool containsNearbyDuplicate(vector<int>& nums, int k) {
        unordered_set<int> window;
        int L = 0;

        for (int R = 0; R < nums.size(); R++) {
            if (R - L > k) {
                window.erase(nums[L]);
                L++;
            }
            // 在 window 中查找 nums[R]。用 find 查询可以避免下标访问在缺失时插入新键。
            if (window.find(nums[R]) != window.end()) {
                return true;
            }
            window.insert(nums[R]);
        }
        return false;
    }
};
}

// 解法 3 · 枚举所有候选
// The simplest approach is to check every pair of elements. For each element, we look at all elements within distance `k` and check if any of them are equal. This guarantees finding a duplicate if one exists within the required distance.
// 时间: O(n * min(n, k)) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/contains-duplicate-ii.md
namespace method3 {
class Solution {
public:
    bool containsNearbyDuplicate(vector<int>& nums, int k) {
        for (int L = 0; L < nums.size(); L++) {
            for (int R = L + 1; R < min((int)nums.size(), L + k + 1); R++) {
                if (nums[L] == nums[R]) {
                    return true;
                }
            }
        }
        return false;
    }
};
}

using Solution = method1::Solution;
