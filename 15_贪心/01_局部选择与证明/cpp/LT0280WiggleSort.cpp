// LeetCode 280 · 摆动排序 / Wiggle Sort · Medium
// 配套笔记  ../LT_0280_贪心_摆动排序.md
// 相邻比较修正摆动：按位置奇偶检查相邻大小关系，不符合时交换相邻元素。修正当前边不会破坏上一条已经成立的边，因为两条边的不等号方向相反。
// 手算样例 1（参数列表 → 参考结果）  [[3,5,2,1,6,4]] → [3,5,1,6,2,4]
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1007
// https://leetcode.cn/problems/wiggle-sort/
// 题解实现、Max-堆、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0280.Wiggle%20Sort/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/wiggle-sort.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 按相邻奇偶位约束交换
// 摆动只需相邻满足 $a_0≤ a_1≥ a_2≤ a_3…$，不必全局排序。从左扫到每个位置，若与前一项关系不符则交换。 奇数位应不小于前一项，偶数位应不大于前一项；局部交换不会破坏更早已经摆好的相邻对。
// 时间 O(n)，额外空间 O(1)，n 为送入扫描的元素数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0280.Wiggle%20Sort/README.md
namespace method1 {
class Solution {
public:
    void wiggleSort(vector<int>& nums) {
        for (int i = 1; i < nums.size(); ++i) {
            if ((i % 2 == 1 && nums[i] < nums[i - 1]) || (i % 2 == 0 && nums[i] > nums[i - 1])) {
                swap(nums[i], nums[i - 1]);
            }
        }
    }
};
}

// 解法 2 · Max-堆
// For a wiggle sorted array, odd indices should hold larger values and even indices should hold smaller values relative to their neighbors. Using a max-heap, we can extract elements in descending order and strategically place the largest values at odd indices first, then fill even indices with the remaining values. This ensures the wiggle property is maintained.
// 时间: O(n log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/wiggle-sort.md
namespace method2 {
class Solution {
public:
    void wiggleSort(vector<int>& nums) {
        // 默认优先队列先取最大值。若存放的是相反数，比较时要把符号换回。
        priority_queue<int> maxHeap;
        for (int& num : nums) {
            maxHeap.push(num);
        }

        for (int i = 1; i < nums.size(); i += 2) {
            nums[i] = maxHeap.top();
            maxHeap.pop();
        }
        for (int i = 0; i < nums.size(); i += 2) {
            nums[i] = maxHeap.top();
            maxHeap.pop();
        }
    }
};
}

// 解法 3 · 排序
// After sorting the array, we can create the wiggle pattern by swapping adjacent pairs starting from index 1. When we swap elements at positions 1 and 2, then 3 and 4, and so on, we create local peaks at odd indices. This works because after sorting, swapping pushes the slightly larger element to the odd index position.
// 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/wiggle-sort.md
namespace method3 {
class Solution {
public:
    void wiggleSort(vector<int>& nums) {
        // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(nums.begin(), nums.end());
        for (int i = 1; i < nums.size() - 1; i += 2) {
            swap(nums[i], nums[i + 1]);
        }
    }
};
}

using Solution = method1::Solution;
