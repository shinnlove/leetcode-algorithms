// LeetCode 657 · 机器人能否返回原点 / Robot Return to Origin · Easy
// 配套笔记  ../LT_0657_字符串专项_机器人能否返回原点.md
// 维护坐标：判断移动序列是否回到原点，只需净位移为零。   维护坐标 (x,y)，按 `UDLR` 加减，最后看是否都为 0。
// 手算样例 1（参数列表 → 参考结果）  ["UD"] → true
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1004
// https://leetcode.cn/problems/robot-return-to-origin/
// 维护坐标
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0657.Robot%20Return%20to%20Origin/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 维护坐标
// 判断移动序列是否回到原点，只需净位移为零。 维护坐标 $(x,y)$，按 `UDLR` 加减，最后看是否都为 $0$。 我们可以维护一个坐标 $(x, y)$，分别表示机器人在水平方向和竖直方向上的移动。 遍历字符串 $moves$，根据当前字符的不同，更新坐标 $(x, y)$： - 如果当前字符是 `'U'`，则 $y$ 加 $1$； - 如果当前字符是 `'D'`，则 $y$ 减 $1$； - 如果当前字符是 `'L'`，则 $x$ 减 $1$； - 如果当前字符是 `'R'`，则 $x$ 加 $1$。 最后，判断 $x$ 和 $y$ 是否都为 $0$ 即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 moves 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0657.Robot%20Return%20to%20Origin/README.md
namespace method1 {
class Solution {
public:
    bool judgeCircle(string moves) {
        int x = 0, y = 0;
        for (char c : moves) {
            switch (c) {
            case 'U': y++; break;
            case 'D': y--; break;
            case 'L': x--; break;
            case 'R': x++; break;
            }
        }
        return x == 0 && y == 0;
    }
};
}

// 解法 2 · 哈希计数
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/robot-return-to-origin.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    bool judgeCircle(string moves) {
        unordered_map<char, int> count;
        for (const auto& m : moves) {
            // count 以 m 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++count[m];
        }
        return count['L'] == count['R'] && count['U'] == count['D'];
    }
};
}

using Solution = method1::Solution;
