// LeetCode 565 · 数组嵌套 / Array Nesting · Medium
// 配套笔记  ../LT_0565_数组与哈希_数组嵌套.md
// 手算样例 1（参数列表 → 参考结果）  [[5,4,0,3,1,6,2]] → 4
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1848
// https://leetcode.cn/problems/array-nesting/
// 图、原地标记
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0565.Array%20Nesting/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 图
// $A[i]$ 指向 $A[A[i]]$，形成若干互不相交的环。套的长度就是环长。从每个下标走环即可，但同一环不要重复走。 访问数组标记走过的下标；从尚未访问的起点沿指针走一圈并计数。环不相交，因此每个下标至多访问一次，最长环即答案。
// 时间复杂度 O(n)，空间复杂度 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0565.Array%20Nesting/README.md
namespace method1 {
class Solution {
public:
    int arrayNesting(vector<int>& nums) {
        int n = nums.size();
        vector<bool> vis(n);
        int res = 0;
        for (int i = 0; i < n; ++i) {
            if (vis[i]) continue;
            int cur = nums[i], m = 1;
            vis[cur] = true;
            while (nums[cur] != nums[i]) {
                cur = nums[cur];
                ++m;
                vis[cur] = true;
            }
            // res 是滚动维护的历史最大值。新候选 m 不能改进时保留原值。
            res = max(res, m);
        }
        return res;
    }
};
}

// 解法 2 · 原地标记
// 方法一额外用了 $O(n)$ 访问数组。值域恰为 $[0,n-1]$，可用哨兵 $n$ 原地标记已访问。 沿环把经过的 $nums[i]$ 写成 $n$，同时计数。遇到 $n$ 说明此位置已属于算过的环。空间降为常数，语义与方法一相同。
// 时间复杂度 O(n)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0565.Array%20Nesting/README.md
namespace method2 {
class Solution {
public:
    int arrayNesting(vector<int>& nums) {
        int ans = 0, n = nums.size();
        for (int i = 0; i < n; ++i) {
            int cnt = 0;
            int j = i;
            while (nums[j] < n) {
                int k = nums[j];
                nums[j] = n;
                j = k;
                ++cnt;
            }
            // ans 是滚动维护的历史最大值。新候选 cnt 不能改进时保留原值。
            ans = max(ans, cnt);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
