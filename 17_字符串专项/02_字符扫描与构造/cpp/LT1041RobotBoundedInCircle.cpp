// LeetCode 1041 · 困于环中的机器人 / Robot Bounded In Circle · Medium
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1252
// https://leetcode.cn/problems/robot-bounded-in-circle/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1041.Robot%20Bounded%20In%20Circle/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 指令可无限重复，不能真的走无限步。一轮之后机器人的位移与朝向完全决定以后是否循环：若已回到原点，或朝向不再向北，则反复执行会在平面上转圈。 用 $k\in[0,3]$ 表示北南西东，数组 $dist$ 记录四个方向走了多少步。左加一、右加三，前进累加当前方向。 一轮结束时南北相等且东西相等，或 $k\neq 0$，即判定为有界。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为指令字符串 instructions 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1041.Robot%20Bounded%20In%20Circle/README.md
namespace method1 {
class Solution {
public:
    bool isRobotBounded(string instructions) {
        int dist[4]{};
        int k = 0;
        for (char& c : instructions) {
            if (c == 'L') {
                k = (k + 1) % 4;
            } else if (c == 'R') {
                k = (k + 3) % 4;
            } else {
                ++dist[k];
            }
        }
        return (dist[0] == dist[2] && dist[1] == dist[3]) || k;
    }
};
}

using Solution = method1::Solution;
