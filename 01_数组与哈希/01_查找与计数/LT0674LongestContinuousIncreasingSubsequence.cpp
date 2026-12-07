// LeetCode 674 · 最长连续递增序列 / Longest Continuous Increasing Subsequence · Easy
// 01_数组与哈希 / 01_查找与计数 · 全局 #760
// https://leetcode.cn/problems/longest-continuous-increasing-subsequence/
// 一次遍历、双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0674.Longest%20Continuous%20Increasing%20Subsequence/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 一次遍历
// 连续递增子数组必须相邻，不必做一般 LIS。一次扫描即可。 用 $cnt$ 记当前段长度，相邻递增则加一并更新答案，否则重置为 $1$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0674.Longest%20Continuous%20Increasing%20Subsequence/README.md
namespace method1 {
class Solution {
public:
    int findLengthOfLCIS(vector<int>& nums) {
        int ans = 1;
        for (int i = 1, cnt = 1; i < nums.size(); ++i) {
            if (nums[i - 1] < nums[i]) {
                ans = max(ans, ++cnt);
            } else {
                cnt = 1;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 双指针
// 计数扫描与双指针等价：外指针停在段首，内指针滑到段尾，长度 $j-i$，再把外指针跳到 $j$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0674.Longest%20Continuous%20Increasing%20Subsequence/README.md
namespace method2 {
class Solution {
public:
    int findLengthOfLCIS(vector<int>& nums) {
        int ans = 1;
        int n = nums.size();
        for (int i = 0; i < n;) {
            int j = i + 1;
            while (j < n && nums[j - 1] < nums[j]) {
                ++j;
            }
            ans = max(ans, j - i);
            i = j;
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
