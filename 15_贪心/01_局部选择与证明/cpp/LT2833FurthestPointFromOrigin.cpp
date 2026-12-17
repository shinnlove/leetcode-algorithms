// LeetCode 2833 · 距离原点最远的点 / Furthest Point From Origin · Easy
// 配套笔记  ../LT_2833_贪心_距离原点最远的点.md
// 手算样例 1（参数列表 → 参考结果）  ["L_RL__R"] → 3
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1391
// https://leetcode.cn/problems/furthest-point-from-origin/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2833.Furthest%20Point%20From%20Origin/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 下划线可任意走向，最远距离在把全部空位加到较多的那一侧时取到。因而答案是 $|\#L-\#R|$ 加上下划线个数，不必分别模拟两种定向。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2833.Furthest%20Point%20From%20Origin/README.md
namespace method1 {
class Solution {
public:
    int furthestDistanceFromOrigin(string moves) {
        auto cnt = [&](char c) {
            return count(moves.begin(), moves.end(), c);
        };
        return abs(cnt('L') - cnt('R')) + cnt('_');
    }
};
}

using Solution = method1::Solution;
