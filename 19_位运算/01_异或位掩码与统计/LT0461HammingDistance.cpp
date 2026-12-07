// LeetCode 461 · 汉明距离 / Hamming Distance · Easy
// 19_位运算 / 01_异或位掩码与统计 · 全局 #643
// https://leetcode.cn/problems/hamming-distance/
// 位运算、位异或
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0461.Hamming%20Distance/README.md
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/hamming-distance.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 位运算
// 汉明距离是二进制不同位的个数。逐位比较需要循环 $32$ 次。 $x\oplus y$ 的 $1$ 位恰是不同位，对其做 $bit\_count$ 即可。 异或把比较收成一次字运算，再数 $1$ 的硬件指令或循环均可。 我们将 $x$ 和 $y$ 按位异或，得到的结果中的 $1$ 的个数就是汉明距离。
// 时间复杂度 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0461.Hamming%20Distance/README.md
namespace method1 {
class Solution {
public:
    int hammingDistance(int x, int y) {
        return __builtin_popcount(x ^ y);
    }
};
}

// 解法 2 · 位异或
// 完整实现位于本题的 C++ 文件。返回处 `return distance` 给出了这一版最终取值的位置。
// 时间 O(1)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/hamming-distance.cpp
namespace method2 {
// Time:  O(1)
// Space: O(1)

class Solution {
public:
    int hammingDistance(int x, int y) {
        int distance = 0;
        for (int z = x ^ y; z; z &= z - 1) {
            ++distance;
        }
        return distance;
    }
};
}

using Solution = method1::Solution;
