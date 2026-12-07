// LeetCode 2832 · 每个元素为最大值的最大范围 / Maximal Range That Each Element Is Maximum in It · Medium
// 06_栈与队列 / 02_单调栈与队列 · 全局 #1722
// https://leetcode.cn/problems/maximal-range-that-each-element-is-maximum-in-it/
// 单调栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2832.Maximal%20Range%20That%20Each%20Element%20Is%20Maximum%20in%20It/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 单调栈
// 每个位置作为区间最大值的最长范围，由左右第一个严格更大的元素决定。单调栈一次扫描即可得到两侧边界， $right[i]-left[i]-1$ 即为所求长度。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2832.Maximal%20Range%20That%20Each%20Element%20Is%20Maximum%20in%20It/README.md
namespace method1 {
class Solution {
public:
    vector<int> maximumLengthOfRanges(vector<int>& nums) {
        int n = nums.size();
        vector<int> left(n, -1);
        vector<int> right(n, n);
        stack<int> stk;
        for (int i = 0; i < n; ++i) {
            while (!stk.empty() && nums[stk.top()] <= nums[i]) {
                stk.pop();
            }
            if (!stk.empty()) {
                left[i] = stk.top();
            }
            stk.push(i);
        }
        stk = stack<int>();
        for (int i = n - 1; ~i; --i) {
            while (!stk.empty() && nums[stk.top()] <= nums[i]) {
                stk.pop();
            }
            if (!stk.empty()) {
                right[i] = stk.top();
            }
            stk.push(i);
        }
        vector<int> ans(n);
        for (int i = 0; i < n; ++i) {
            ans[i] = right[i] - left[i] - 1;
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
