// LeetCode 2553 · 分割数组中数字的数位 / Separate the Digits in an Array · Easy
// 配套笔记  ../LT_2553_数组与哈希_分割数组中数字的数位.md
// 手算样例 1（参数列表 → 参考结果）  [[13,25,83,77]] → [1,3,2,5,8,3,7,7]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1251
// https://leetcode.cn/problems/separate-the-digits-in-an-array/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2553.Separate%20the%20Digits%20in%20an%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 按原顺序把每个整数拆成十进制数位。除十得到的是逆序数位，收集后反转再拼到答案即可。
// 时间复杂度 O(n log_{10} M)，空间复杂度 O(n log_{10} M)。其中 n 为数组 nums 的长度，而 M 为数组 nums 中的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2553.Separate%20the%20Digits%20in%20an%20Array/README.md
namespace method1 {
class Solution {
public:
    vector<int> separateDigits(vector<int>& nums) {
        vector<int> ans;
        for (int x : nums) {
            vector<int> t;
            for (; x; x /= 10) {
                t.push_back(x % 10);
            }
            while (t.size()) {
                ans.push_back(t.back());
                t.pop_back();
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
