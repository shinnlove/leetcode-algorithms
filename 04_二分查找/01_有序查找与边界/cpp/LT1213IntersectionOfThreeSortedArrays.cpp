// LeetCode 1213 · 三个有序数组的交集 / Intersection of Three Sorted Arrays · Easy
// 配套笔记  ../LT_1213_二分查找_三个有序数组的交集.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5],[1,2,5,7,9],[1,3,4,5,8]] → [1,5]
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1474
// https://leetcode.cn/problems/intersection-of-three-sorted-arrays/
// 计数、二分查找、哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1213.Intersection%20of%20Three%20Sorted%20Arrays/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/intersection-of-three-sorted-arrays.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数
// 三数组均已有序且长度不超过 $1000$，值域在 $2000$ 以内。将三个数组一并计数后，值为 $3$ 的元素即公共元素；因各数组内部元素互不相同，该计数不会被同一数组重复抬高。按 $arr1$ 的顺序输出即可保持升序。
// 时间复杂度 O(n)，空间复杂度 O(m)。其中 n 和 m 分别为数组的长度和数组中数字的范围。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1213.Intersection%20of%20Three%20Sorted%20Arrays/README.md
namespace method1 {
class Solution {
public:
    vector<int> arraysIntersection(vector<int>& arr1, vector<int>& arr2, vector<int>& arr3) {
        vector<int> ans;
        int cnt[2001]{};
        for (int x : arr1) {
            ++cnt[x];
        }
        for (int x : arr2) {
            ++cnt[x];
        }
        for (int x : arr3) {
            if (++cnt[x] == 3) {
                ans.push_back(x);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 二分查找
// 计数需要与值域成正比的额外数组。三个数组已有序，可在 $arr2$、 $arr3$ 上二分判断 $arr1$ 的每个值是否存在，额外空间降为常数，时间变为 $O(n log n)$。
// 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 为数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1213.Intersection%20of%20Three%20Sorted%20Arrays/README.md
namespace method2 {
class Solution {
public:
    vector<int> arraysIntersection(vector<int>& arr1, vector<int>& arr2, vector<int>& arr3) {
        vector<int> ans;
        for (int x : arr1) {
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            auto i = lower_bound(arr2.begin(), arr2.end(), x);
            // 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
            auto j = lower_bound(arr3.begin(), arr3.end(), x);
            if (*i == x && *j == x) {
                ans.push_back(x);
            }
        }
        return ans;
    }
};
}

// 解法 3 · 哈希表
// 时间: O(n + m + k) 空间: O(n + m + k)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/intersection-of-three-sorted-arrays.md
namespace method3 {
class Solution {
public:
    vector<int> arraysIntersection(vector<int>& arr1, vector<int>& arr2, vector<int>& arr3) {
        unordered_map<int, int> count;
        for (vector<int>* arr : {&arr1, &arr2, &arr3}) {
            for (int num : *arr) {
                count[num]++;
            }
        }

        vector<int> res;
        for (int num : arr1) {
            if (count[num] == 3) {
                res.push_back(num);
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;
