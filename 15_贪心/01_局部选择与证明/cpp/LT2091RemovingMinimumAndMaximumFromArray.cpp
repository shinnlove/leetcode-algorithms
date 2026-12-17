// LeetCode 2091 · 从数组中移除最大值和最小值 / Removing Minimum and Maximum From Array · Medium
// 配套笔记  ../LT_2091_贪心_从数组中移除最大值和最小值.md
// 手算样例 1（参数列表 → 参考结果）  [[2,10,7,5,4,1,8,6]] → 5
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1861
// https://leetcode.cn/problems/removing-minimum-and-maximum-from-array/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2091.Removing%20Minimum%20and%20Maximum%20From%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 逐项维护状态
// 每次只能删两端，要删掉最小值与最大值所在位置。三种策略：只从左删到更靠右的那个，只从右删到更靠左的那个，或两端各删一段。 先定位 $mi,mx$ 并令 $mi<mx$，再取 $mx+1$、 $n-mi$、 $mi+1+n-mx$ 的最小。一次遍历定位最值。
// 时间 O(n)，额外空间 O(1)，n 为送入扫描的元素数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2091.Removing%20Minimum%20and%20Maximum%20From%20Array/README.md
namespace method1 {
class Solution {
public:
    int minimumDeletions(vector<int>& nums) {
        int mi = 0, mx = 0, n = nums.size();
        for (int i = 0; i < n; ++i) {
            if (nums[i] < nums[mi]) mi = i;
            if (nums[i] > nums[mx]) mx = i;
        }
        // 边界自测  令 mi 恰好等于 mx，不会进入这一分支。若改变比较符号，最小反例是什么？
        if (mi > mx) {
            int t = mi;
            mi = mx;
            mx = t;
        }
        return min(min(mx + 1, n - mi), mi + 1 + n - mx);
    }
};
}

using Solution = method1::Solution;
