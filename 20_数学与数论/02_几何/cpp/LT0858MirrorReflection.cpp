// LeetCode 858 · 镜面反射 / Mirror Reflection · Medium
// 配套笔记  ../LT_0858_数学与数论_镜面反射.md
// 手算样例 1（参数列表 → 参考结果）  [2,1] → 2
// 自测  画出边界上恰好相接的情形，核对坐标差的符号以及几何判定是否允许等号。
// 20_数学与数论 / 02_几何 · 全局 #1772
// https://leetcode.cn/problems/mirror-reflection/
// 数学
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0858.Mirror%20Reflection/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数学
// 光线在正方形房间内反射，可展成网格上的直线，首次碰到的受体对应「横向奇数/偶数个房间、纵向奇数/偶数个房间」。 约去 $p,q$ 的最大公因数后看二者奇偶：同奇则受体 $1$，横奇纵偶为 $0$，横偶纵奇为 $2$。
// 时间复杂度 O(log p)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0858.Mirror%20Reflection/README.md
namespace method1 {
class Solution {
public:
    int mirrorReflection(int p, int q) {
        int g = __gcd(p, q);
        p = (p / g) % 2;
        q = (q / g) % 2;
        if (p == 1 && q == 1) {
            return 1;
        }
        return p == 1 ? 0 : 2;
    }
};
}

// 解法 2 · 递归调用实现
// 时间 O(log(max(p, q))) = O(1) due to 32-bit integer，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/mirror-reflection.cpp
namespace method2 {
class Solution {
public:
    int mirrorReflection(int p, int q) {
        const auto lcm = p * q / gcd(p, q);
        // let a = lcm / p, b = lcm / q
        if (lcm / p % 2 == 1) {
            if (lcm / q % 2 == 1) {
                return 1;  // a is odd, b is odd <=> (p & -p) == (q & -q)
            }
            return 2;  // a is odd, b is even <=> (p & -p) > (q & -q)
        }
        return 0;  // a is even, b is odd <=> (p & -p) < (q & -q)
    }

private:
    int gcd(int a, int b) {
        while (b != 0) {
            int tmp = b;
            b = a % b;
            a = tmp;
        }
        return a;
    }
};
}

using Solution = method1::Solution;
