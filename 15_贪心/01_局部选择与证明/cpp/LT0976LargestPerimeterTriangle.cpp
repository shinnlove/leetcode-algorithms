// LeetCode 976 · 三角形的最大周长 / Largest Perimeter Triangle · Easy
// 15_贪心 / 01_局部选择与证明 · 全局 #745
// https://leetcode.cn/problems/largest-perimeter-triangle/
// 排序 + 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0976.Largest%20Perimeter%20Triangle/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 贪心
// 三边 $a≤ b≤ c$ 能围成三角形当且仅当 $a+b>c$，周长尽量大。枚举所有三元组为立方级。排序后从大到小枚举 $c$，取紧邻的两条边；一旦满足不等式即为最大周长，否则该 $c$ 不可能。 我们不妨假设三角形的三条边长分别为 $a ≤ b ≤ c$，则三角形的面积不为零等价于 $a + b \gt c$。 我们可以枚举最大的边长 $c$，然后从剩下的边长中选取两个最大的边长 $a$ 和 $b$，如果 $a + b \gt c$，则可以构成一个面积不为零的三角形，且该三角形的周长最大；否则继续枚举下一个最大的边长 $c$。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0976.Largest%20Perimeter%20Triangle/README.md
namespace method1 {
class Solution {
public:
    int largestPerimeter(vector<int>& nums) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        ranges::sort(nums);
        for (int i = nums.size() - 1; i > 1; --i) {
            int c = nums[i - 1] + nums[i - 2];
            if (c > nums[i]) {
                return c + nums[i];
            }
        }
        return 0;
    }
};
}

using Solution = method1::Solution;
