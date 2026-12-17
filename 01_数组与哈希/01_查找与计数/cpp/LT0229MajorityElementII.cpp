// LeetCode 229 · 多数元素 II / Majority Element II · Medium
// 配套笔记  ../LT_0229_数组与哈希_多数元素_II.md
// 阈值改为三分之一，只需两个候选且必须验票。
// 手算样例 1（参数列表 → 参考结果）  [[3,2,3]] → [3]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #295
// https://leetcode.cn/problems/majority-element-ii/
// 题解实现、排序、Frequency Count
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0229.Majority%20Element%20II/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/majority-element-ii.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 抵消候选后核验频次
// 出现超过 $⌊ n/3⌋$ 次的值至多两个，哈希计数可行但要用额外空间。Boyer–Moore 可同时维护两个候选及其抵消计数。 扫描时与候选相同则加票，否则在两计数均为正时同时减一；最后再扫一遍确认真实次数。
// 两轮扫描均为 O(n)，两个候选及计数使用 O(1) 空间。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0229.Majority%20Element%20II/README.md
namespace method1 {
class Solution {
public:
    vector<int> majorityElement(vector<int>& nums) {
        int n1 = 0, n2 = 0;
        int m1 = 0, m2 = 1;
        for (int m : nums) {
            if (m == m1)
                ++n1;
            else if (m == m2)
                ++n2;
            else if (n1 == 0) {
                m1 = m;
                ++n1;
            } else if (n2 == 0) {
                m2 = m;
                ++n2;
            } else {
                --n1;
                --n2;
            }
        }
        vector<int> ans;
        if (count(nums.begin(), nums.end(), m1) > nums.size() / 3) ans.push_back(m1);
        if (count(nums.begin(), nums.end(), m2) > nums.size() / 3) ans.push_back(m2);
        return ans;
    }
};
}

// 解法 2 · 排序
// After sorting, identical elements are grouped together. We can scan through and count consecutive runs of each element. If a run's length exceeds `n/3`, we add that element to our result. This approach avoids the nested loops of brute force.
// 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/majority-element-ii.md
namespace method2 {
class Solution {
public:
    vector<int> majorityElement(vector<int>& nums) {
        // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(nums.begin(), nums.end());
        vector<int> res;
        int n = nums.size();

        int i = 0;
        while (i < n) {
            int j = i + 1;
            while (j < n && nums[i] == nums[j]) {
                j++;
            }
            if (j - i > n / 3) {
                res.push_back(nums[i]);
            }
            i = j;
        }

        return res;
    }
};
}

// 解法 3 · Frequency Count
// We can count each element's frequency in a single pass using a hash map. Then we iterate through the map and collect all elements whose count exceeds `n/3`. This trades space for time compared to the brute force approach.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/majority-element-ii.md
namespace method3 {
class Solution {
public:
    vector<int> majorityElement(vector<int>& nums) {
        unordered_map<int, int> count;
        for (int num : nums) {
            // count 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[num]++;
        }

        vector<int> res;
        for (auto& pair : count) {
            if (pair.second > nums.size() / 3) {
                res.push_back(pair.first);
            }
        }

        return res;
    }
};
}

using Solution = method1::Solution;
