// LeetCode 517 · 超级洗衣机 / Super Washing Machines · Hard
// 15_贪心 / 01_局部选择与证明 · 全局 #1382
// https://leetcode.cn/problems/super-washing-machines/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0517.Super%20Washing%20Machines/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 衣服总数若不能均分则无解。能均分时，平均每台应为 $k$。一次移动只能把一件衣服送到相邻机器，目标是最少移动次数。 将每台衣服数减去 $k$ 得到盈亏。前缀和 $s$ 表示需要净穿过当前边界的衣服件数，这些净流量必须发生。单台若超量 $x>0$，这些衣服也必须在该台各移出一次。答案取 $|s|$ 与单台超量的最大值。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为洗衣机的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0517.Super%20Washing%20Machines/README.md
namespace method1 {
class Solution {
public:
    int findMinMoves(vector<int>& machines) {
        int n = machines.size();
        int s = accumulate(machines.begin(), machines.end(), 0);
        if (s % n) {
            return -1;
        }
        int k = s / n;
        s = 0;
        int ans = 0;
        for (int x : machines) {
            x -= k;
            s += x;
            ans = max({ans, abs(s), x});
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
