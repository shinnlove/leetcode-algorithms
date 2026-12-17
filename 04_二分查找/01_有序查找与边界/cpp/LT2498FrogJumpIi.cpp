// LeetCode 2498 · 青蛙过河 II / Frog Jump II · Medium
// 04_二分查找 / 01_有序查找与边界 · 全局 #1136
// https://leetcode.cn/problems/frog-jump-ii/
// 脑筋急转弯
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2498.Frog%20Jump%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 脑筋急转弯
// 去程与回程必须访问所有石块且方向各一次，最小化最大跳距。 $n ≤ 10^5$，最优是间隔跳：去程走偶数下标，回程走奇数（或反之），最大跨度即相邻隔一块的距离，还要计入第一步 $stones[1]-stones[0]$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 stones 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2498.Frog%20Jump%20II/README.md
namespace method1 {
class Solution {
public:
    int maxJump(vector<int>& stones) {
        int ans = stones[1] - stones[0];
        for (int i = 2; i < stones.size(); ++i) ans = max(ans, stones[i] - stones[i - 2]);
        return ans;
    }
};
}

using Solution = method1::Solution;
