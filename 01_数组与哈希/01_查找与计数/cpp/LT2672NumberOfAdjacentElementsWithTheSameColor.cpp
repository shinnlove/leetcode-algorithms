// LeetCode 2672 · 有相同颜色的相邻元素数目 / Number of Adjacent Elements With the Same Color · Medium
// 配套笔记  ../LT_2672_数组与哈希_有相同颜色的相邻元素数目.md
// 手算样例 1（参数列表 → 参考结果）  [4,[[0,2],[1,2],[3,1],[1,1],[2,1]]] → [0,1,1,0,2]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1249
// https://leetcode.cn/problems/number-of-adjacent-elements-with-the-same-color/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2672.Number%20of%20Adjacent%20Elements%20With%20the%20Same%20Color/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 局部更新相邻同色对的贡献
// 每次只改一个位置的颜色，要报告当前相邻同色对数。若每次重扫整列， $n,q ≤ 10^5$ 平方。一对相邻关系只受该点及其左右影响。 改色前先撤掉与左右已形成的同色对，写入新色后再按新值补上。未着色（ $0$）不计入。维护全局计数 $x$。
// 逐项更新有限状态、频率或当前位置。按 n 个输入和 q 次单点更新计，期望 O(n+q) 时间，O(n+q) 辅助上界。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2672.Number%20of%20Adjacent%20Elements%20With%20the%20Same%20Color/README.md
namespace method1 {
class Solution {
public:
    vector<int> colorTheArray(int n, vector<vector<int>>& queries) {
        vector<int> nums(n);
        vector<int> ans;
        int x = 0;
        for (auto& q : queries) {
            int i = q[0], c = q[1];
            if (i > 0 && nums[i] > 0 && nums[i - 1] == nums[i]) {
                --x;
            }
            if (i < n - 1 && nums[i] > 0 && nums[i + 1] == nums[i]) {
                --x;
            }
            if (i > 0 && nums[i - 1] == c) {
                ++x;
            }
            if (i < n - 1 && nums[i + 1] == c) {
                ++x;
            }
            ans.push_back(x);
            nums[i] = c;
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
