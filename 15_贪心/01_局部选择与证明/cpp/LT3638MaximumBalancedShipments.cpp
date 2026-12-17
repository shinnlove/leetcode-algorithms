// LeetCode 3638 · 平衡装运的最大数量 / Maximum Balanced Shipments · Medium
// 15_贪心 / 01_局部选择与证明 · 全局 #1842
// https://leetcode.cn/problems/maximum-balanced-shipments/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3638.Maximum%20Balanced%20Shipments/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 平衡装运要求最后一件严格小于该段最大值。装运越多越好，且分段互不重叠、保持原序。 贪心尽早截断：维护当前段最大值，一旦出现比它小的 $x$，即可在此处结束一段并清空最大值。 尽早截断把后面的元素留给后续装运，不会减少段数。一次遍历即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3638.Maximum%20Balanced%20Shipments/README.md
namespace method1 {
class Solution {
public:
    int maxBalancedShipments(vector<int>& weight) {
        int ans = 0;
        int mx = 0;
        for (int x : weight) {
            mx = max(mx, x);
            if (x < mx) {
                ++ans;
                mx = 0;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
