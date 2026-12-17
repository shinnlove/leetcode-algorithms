// LeetCode 697 · 数组的度 / Degree of an Array · Easy
// 配套笔记  ../LT_0697_数组与哈希_数组的度.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,2,3,1]] → 2
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1536
// https://leetcode.cn/problems/degree-of-an-array/
// 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0697.Degree%20of%20an%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 先从 left[v] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
// 数组的度是众数出现次数，要最短子数组保持同一度。该子数组必须覆盖某个众数的首次与末次出现。 计数得度，再记每个值的左右端点。只对达到度的值算 $right-left+1$，取最小。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0697.Degree%20of%20an%20Array/README.md
namespace method1 {
class Solution {
public:
    int findShortestSubArray(vector<int>& nums) {
        unordered_map<int, int> cnt;
        unordered_map<int, int> left;
        unordered_map<int, int> right;
        int degree = 0;
        for (int i = 0; i < nums.size(); ++i) {
            int v = nums[i];
            // degree 是滚动维护的历史最大值。新候选 ++cnt[v] 不能改进时保留原值。
            degree = max(degree, ++cnt[v]);
            if (!left.count(v)) {
                left[v] = i;
            }
            right[v] = i;
        }
        int ans = 1e6;
        for (int v : nums) {
            if (cnt[v] == degree) {
                int t = right[v] - left[v] + 1;
                if (ans > t) {
                    ans = t;
                }
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
