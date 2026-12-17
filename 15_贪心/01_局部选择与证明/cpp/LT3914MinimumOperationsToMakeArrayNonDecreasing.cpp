// LeetCode 3914 · 使数组非递减需要的最小累计值 / Minimum Operations to Make Array Non Decreasing · Medium
// 配套笔记  ../LT_3914_贪心_使数组非递减需要的最小累计值.md
// 手算样例 1（参数列表 → 参考结果）  [[3,3,2,1]] → 2
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1523
// https://leetcode.cn/problems/minimum-operations-to-make-array-non-decreasing/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3914.Minimum%20Operations%20to%20Make%20Array%20Non%20Decreasing/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 每次只允许把某个元素加一，使数组非降。从左到右若出现下降，后面的元素必须至少抬到前一个的高度，且抬高不会影响更左侧已满足的关系。 因此对每一对相邻元素 $(a,b)$，若 $a>b$，贡献恰为 $a-b$，否则为 $0$。把这些局部差额求和即为最少操作次数。 $n≤ 10^5$，一次线性扫描即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3914.Minimum%20Operations%20to%20Make%20Array%20Non%20Decreasing/README.md
namespace method1 {
class Solution {
public:
    long long minOperations(vector<int>& nums) {
        long long ans = 0;
        for (int i = 1; i < nums.size(); ++i) {
            ans += max(nums[i - 1] - nums[i], 0);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
