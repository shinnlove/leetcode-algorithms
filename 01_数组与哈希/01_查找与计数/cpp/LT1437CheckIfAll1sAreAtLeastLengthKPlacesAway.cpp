// LeetCode 1437 · 是否所有 1 都至少相隔 k 个元素 / Check If All 1's Are at Least Length K Places Away · Easy
// 配套笔记  ../LT_1437_数组与哈希_是否所有_1_都至少相隔_k_个元素.md
// 手算样例 1（参数列表 → 参考结果）  [[1,0,0,0,1,0,0,1],2] → true
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1483
// https://leetcode.cn/problems/check-if-all-1s-are-at-least-length-k-places-away/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1437.Check%20If%20All%201%27s%20Are%20at%20Least%20Length%20K%20Places%20Away/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// $n≤ 10^5$，记录上一个 $1$ 的下标 $j$，遇到新的 $1$ 时检查中间 $0$ 的个数 $i-j-1$ 是否小于 $k$。一遍扫描即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1437.Check%20If%20All%201%27s%20Are%20at%20Least%20Length%20K%20Places%20Away/README.md
namespace method1 {
class Solution {
public:
    bool kLengthApart(vector<int>& nums, int k) {
        int j = -(k + 1);
        for (int i = 0; i < nums.size(); ++i) {
            if (nums[i] == 1) {
                if (i - j - 1 < k) {
                    return false;
                }
                j = i;
            }
        }
        return true;
    }
};
}

using Solution = method1::Solution;
