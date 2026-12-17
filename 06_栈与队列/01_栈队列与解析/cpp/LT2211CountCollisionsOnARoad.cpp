// LeetCode 2211 · 统计道路上的碰撞次数 / Count Collisions on a Road · Medium
// 配套笔记  ../LT_2211_栈与队列_统计道路上的碰撞次数.md
// 手算样例 1（参数列表 → 参考结果）  ["RLRSLL"] → 5
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #1862
// https://leetcode.cn/problems/count-collisions-on-a-road/
// 脑筋急转弯
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2211.Count%20Collisions%20on%20a%20Road/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 脑筋急转弯
// 相向而行记 $2$ 次碰撞，与静止车相撞记 $1$ 次，最终所有会相遇的车都停下。 $n ≤ 10^5$，不宜逐步模拟每对碰撞。 前缀中一直向左开的车左边没有障碍，后缀中一直向右开的车右边没有障碍，这两段永远不会撞上。去掉它们之后，中间剩下的每个非静止车最终都会停下来，各贡献 $1$。 因此先剥去前缀 $L$ 与后缀 $R$，再统计剩余串中非 $S$ 的个数。
// 时间复杂度 O(n)，空间复杂度 O(n) 或 O(1)。其中 n 是字符串 directions 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2211.Count%20Collisions%20on%20a%20Road/README.md
namespace method1 {
class Solution {
public:
    int countCollisions(string s) {
        int n = s.size();
        int l = 0, r = n - 1;
        while (l < n && s[l] == 'L') {
            ++l;
        }
        while (r >= 0 && s[r] == 'R') {
            --r;
        }
        return r - l + 1 - count(s.begin() + l, s.begin() + r + 1, 'S');
    }
};
}

using Solution = method1::Solution;
