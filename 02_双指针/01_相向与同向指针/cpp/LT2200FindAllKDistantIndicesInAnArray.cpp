// LeetCode 2200 · 找出数组中的所有 K 近邻下标 / Find All K-Distant Indices in an Array · Easy
// 配套笔记  ../LT_2200_双指针_找出数组中的所有_K_近邻下标.md
// 手算样例 1（参数列表 → 参考结果）  [[3,4,9,1,3,9,5],9,1] → [1,2,3,4,5,6]
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #845
// https://leetcode.cn/problems/find-all-k-distant-indices-in-an-array/
// 枚举、预处理 + 二分查找、双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2200.Find%20All%20K-Distant%20Indices%20in%20an%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// 题目要求所有与某个 $key$ 下标距离不超过 $k$ 的位置。若对每个 $i$ 都向左右各看 $k$ 格，或对每个 $i$ 再扫一遍全数组判断是否存在合格的 $j$，时间均为 $O(n^2)$。 $n ≤ 10^3$，该复杂度可以通过。 真正需要判断的只是「区间 $[i-k, i+k]$ 内是否出现过 $key$」，不必列出全部配对。因此固定 $i$ 后枚举 $j$，一旦发现 $|i-j| ≤ k$ 且 $nums[j] = key$ 即可收入 $i$ 并结束内层循环。
// 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2200.Find%20All%20K-Distant%20Indices%20in%20an%20Array/README.md
namespace method1 {
class Solution {
public:
    vector<int> findKDistantIndices(vector<int>& nums, int key, int k) {
        int n = nums.size();
        vector<int> ans;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                if (abs(i - j) <= k && nums[j] == key) {
                    ans.push_back(i);
                    break;
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 预处理 + 二分查找
// 方法一对每个 $i$ 都重新扫描，没有利用 $key$ 的出现位置可以预先收集这一事实。 $n$ 虽小，仍可将「区间内是否存在 $key$」从线性查询降为对数查询。 先扫一遍数组，把所有等于 $key$ 的下标按升序记入 $idx$。对每个 $i$，在有序的 $idx$ 上二分查找是否存在落在 $[i-k, i+k]$ 内的下标：左端用 $bisect\_left$，右端用 $bisect\_right$。若左右指针仍满足 $l ≤ r$，则 $i$ 合法。时间降为 $O(n log n)$。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2200.Find%20All%20K-Distant%20Indices%20in%20an%20Array/README.md
namespace method2 {
class Solution {
public:
    vector<int> findKDistantIndices(vector<int>& nums, int key, int k) {
        vector<int> idx;
        int n = nums.size();
        for (int i = 0; i < n; ++i) {
            if (nums[i] == key) {
                idx.push_back(i);
            }
        }
        vector<int> ans;
        for (int i = 0; i < n; ++i) {
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            auto it1 = lower_bound(idx.begin(), idx.end(), i - k);
            // 相等项也划归左侧。这个插入位置和左边界之差就是相等项的数量。
            auto it2 = upper_bound(idx.begin(), idx.end(), i + k) - 1;
            if (it1 <= it2) {
                ans.push_back(i);
            }
        }
        return ans;
    }
};
}

// 解法 3 · 双指针
// 方法二已经避免重复扫描 $key$，但仍要维护下标数组，并对每个 $i$ 做两次二分。注意到 $i$ 从左到右递增时，满足 $j ≥ i-k$ 且 $nums[j] = key$ 的最左下标也只会右移。 为此用指针 $j$ 单调前进：当 $j < i-k$，或当前格不是 $key$ 时将 $j$ 加一。若前进后仍有 $j ≤ i+k$，则 $i$ 是 K 近邻下标。一遍扫描即可，额外空间 $O(1)$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2200.Find%20All%20K-Distant%20Indices%20in%20an%20Array/README.md
namespace method3 {
class Solution {
public:
    vector<int> findKDistantIndices(vector<int>& nums, int key, int k) {
        int n = nums.size();
        vector<int> ans;
        for (int i = 0, j = 0; i < n; ++i) {
            while (j < i - k || (j < n && nums[j] != key)) {
                ++j;
            }
            if (j < n && j <= i + k) {
                ans.push_back(i);
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
