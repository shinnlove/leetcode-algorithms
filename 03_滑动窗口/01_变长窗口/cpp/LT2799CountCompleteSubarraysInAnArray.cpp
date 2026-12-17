// LeetCode 2799 · 统计完全子数组的数目 / Count Complete Subarrays in an Array · Medium
// 配套笔记  ../LT_2799_滑动窗口_统计完全子数组的数目.md
// 手算样例 1（参数列表 → 参考结果）  [[1,3,1,2,2]] → 4
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #612
// https://leetcode.cn/problems/count-complete-subarrays-in-an-array/
// 哈希表 + 枚举、哈希表 + 双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2799.Count%20Complete%20Subarrays%20in%20an%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 枚举
// 完全子数组须包含原数组的全部不同元素。枚举左右端点后对每个窗口建集合，在 $n≤ 1000$ 下可以接受。 先求出全局种类数 $cnt$，再枚举左端、向右扩张集合，一旦种类数达到 $cnt$ 就计入一个完全子数组。 我们先用哈希表统计数组中不同元素的数目，记为 $cnt$。 接下来，我们枚举子数组的左端点下标 $i$，并维护一个集合 $s$，用于存储子数组中的元素。每次向右移动右端点下标 $j$ 时，我们将 $nums[j]$ 加入集合 $s$ 中，并判断集合 $s$ 的大小是否等于 $cnt$。如果等于 $cnt$，则说明当前子数组是完全子数组，我们将答案增加 $1$。 枚举结束后，返回答案即可。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2799.Count%20Complete%20Subarrays%20in%20an%20Array/README.md
namespace method1 {
class Solution {
public:
    int countCompleteSubarrays(vector<int>& nums) {
        unordered_set<int> s(nums.begin(), nums.end());
        int cnt = s.size();
        int ans = 0, n = nums.size();
        for (int i = 0; i < n; ++i) {
            s.clear();
            for (int j = i; j < n; ++j) {
                s.insert(nums[j]);
                if (s.size() == cnt) {
                    ++ans;
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希表 + 双指针
// 方法一对每个左端重建集合，重复统计同一窗口。种类数随右端单调不减：右端纳入新元素后，一旦窗口已完全，以该右端为结尾、左端不超过当前 $i$ 的子数组都完全，个数为 $n-j$；再右移左端并维护计数。 与方法一类似，我们可以使用哈希表统计数组中不同元素的数目，记为 $cnt$。 接下来，我们使用双指针维护一个滑动窗口，滑动窗口的右端点下标为 $j$，左端点下标为 $i$。 每次固定左端点下标 $i$，然后向右移动右端点下标 $j$，当滑动窗口中的元素种类数等于 $cnt$ 时，这意味着从左端点下标 $i$ 到右端点下标 $j$ 以及右侧的所有子数组都是完全子数组，我们将答案增加 $n - j$，其中 $n$ 是数组的长度。然后我们将左端点下标 $i$ 右移一位，继续上述过程。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2799.Count%20Complete%20Subarrays%20in%20an%20Array/README.md
namespace method2 {
class Solution {
public:
    int countCompleteSubarrays(vector<int>& nums) {
        unordered_map<int, int> d;
        for (int x : nums) {
            d[x] = 1;
        }
        int cnt = d.size();
        d.clear();
        int ans = 0, n = nums.size();
        for (int i = 0, j = 0; j < n; ++j) {
            // 1. d 以 nums[j] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            d[nums[j]]++;
            while (d.size() == cnt) {
                // 2. 本轮对 ans 的贡献是 n - j。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += n - j;
                if (--d[nums[i]] == 0) {
                    d.erase(nums[i]);
                }
                ++i;
            }
        }
        return ans;
    }
};
}

// 解法 3 · 频数表, 双指针, 滑动窗口
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-complete-subarrays-in-an-array.cpp
namespace method3 {
// Time:  O(n)
// Space: O(n)

// freq table, two pointers, sliding window
class Solution {
public:
    int countCompleteSubarrays(vector<int>& nums) {
        unordered_set<int> nums_set(cbegin(nums), cend(nums));
        int result = 0, left = 0;
        unordered_map<int, int> cnt;
        for (int right = 0; right < size(nums); ++right) {
            // cnt 以 nums[right] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[nums[right]];
            for (; size(cnt) == size(nums_set); ++left) {
                if (--cnt[nums[left]] == 0) {
                    cnt.erase(nums[left]);
                }
            }
            result += left;
        }
        return result;
    }
};
}

using Solution = method1::Solution;
