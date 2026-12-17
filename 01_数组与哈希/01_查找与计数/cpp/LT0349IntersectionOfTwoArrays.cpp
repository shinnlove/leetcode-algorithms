// LeetCode 349 · 两个数组的交集 / Intersection of Two Arrays · Easy
// 配套笔记  ../LT_0349_数组与哈希_两个数组的交集.md
// 交集只保留不同值。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,2,1],[2,2]] → [2]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #253
// https://leetcode.cn/problems/intersection-of-two-arrays/
// 哈希表或数组、排序 + 双指针、哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0349.Intersection%20of%20Two%20Arrays/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/intersection-of-two-arrays.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表或数组
// 先从 s[x] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
// 两数组的去重交集。双重循环配对数为 $O(nm)$。值域或哈希可 $O(1)$ 查询。 把一边放入集合，扫另一边并在命中后删除以免重复。代码直接求两集合之交。 我们先用哈希表或者一个长度为 $1001$ 的数组 $s$ 记录数组 $nums1$ 中出现的元素，然后遍历数组 $nums2$ 中每个元素，如果元素 $x$ 在 $s$ 中，那么将 $x$ 加入答案，并且从 $s$ 中移除 $x$。 遍历结束后，返回答案数组即可。
// 时间复杂度 O(n+m)，空间复杂度 O(n)。其中 n 和 m 分别是数组 nums1 和 nums2 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0349.Intersection%20of%20Two%20Arrays/README.md
namespace method1 {
class Solution {
public:
    vector<int> intersection(vector<int>& nums1, vector<int>& nums2) {
        bool s[1001];
        memset(s, false, sizeof(s));
        for (int x : nums1) {
            s[x] = true;
        }
        vector<int> ans;
        for (int x : nums2) {
            if (s[x]) {
                ans.push_back(x);
                s[x] = false;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 排序 + 双指针
// By sorting both arrays, we can use two pointers to efficiently find common elements. We advance the pointer pointing to the smaller element. When both pointers point to equal elements, we found an intersection. We skip duplicates to ensure each element appears only once in the result.
// 时间: O(n log n + m log m) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/intersection-of-two-arrays.md
namespace method2 {
class Solution {
public:
    vector<int> intersection(vector<int>& nums1, vector<int>& nums2) {
        // 先把 nums1 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        sort(nums1.begin(), nums1.end());
        sort(nums2.begin(), nums2.end());

        int n = nums1.size(), m = nums2.size();
        vector<int> res;
        int i = 0, j = 0;

        while (i < n && j < m) {
            while (j < m && nums2[j] < nums1[i]) {
                ++j;
            }
            if (j < m) {
                if (nums1[i] == nums2[j]) {
                    res.push_back(nums1[i]);
                }
                ++i;
                while (i < n && nums1[i] == nums1[i - 1]) {
                    ++i;
                }
            }
        }
        return res;
    }
};
}

// 解法 3 · 哈希表
// 先从 seen[num] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
// We use a hash map to track which elements from `nums1` we have seen. We mark each element with value `1`. When iterating through `nums2`, if we find a marked element, we add it to the result and set its value to `0` to prevent duplicates.
// 时间: O(n + m) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/intersection-of-two-arrays.md
namespace method3 {
class Solution {
public:
    vector<int> intersection(vector<int>& nums1, vector<int>& nums2) {
        unordered_map<int, int> seen;
        for (int num : nums1) {
            seen[num] = 1;
        }

        vector<int> res;
        for (int num : nums2) {
            if (seen[num] == 1) {
                seen[num] = 0;
                res.push_back(num);
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;
