// LeetCode 1486 · 数组异或操作 / XOR Operation in an Array · Easy
// 配套笔记  ../LT_1486_位运算_数组异或操作.md
// 手算样例 1（参数列表 → 参考结果）  [5,0] → 8
// 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
// 19_位运算 / 01_异或位掩码与统计 · 全局 #1658
// https://leetcode.cn/problems/xor-operation-in-an-array/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1486.XOR%20Operation%20in%20an%20Array/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// $n≤ 1000$，按下标生成 $start+2i$ 并依次异或即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1486.XOR%20Operation%20in%20an%20Array/README.md
namespace method1 {
class Solution {
public:
    int xorOperation(int n, int start) {
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            ans ^= start + 2 * i;
        }
        return ans;
    }
};
}

// 解法 2 · 递归调用实现
// 时间 O(1)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/xor-operation-in-an-array.cpp
namespace method2 {
// Time:  O(1)
// Space: O(1)

class Solution {
public:
    int xorOperation(int n, int start) {
        return int(n % 2 && start % 2) + 2 * xorNums(n, start / 2);
    }

private:    
    int xorNums(int n, int start) {
        return (start % 2)
               ? start ^ xorNumsBeginEven(n - 1, start + 1)
               : xorNumsBeginEven(n, start);
    }
    
    int xorNumsBeginEven(int n, int start) {
        assert(start % 2 == 0);
        // 2*i ^ (2*i+1) = 1
        return ((n / 2) % 2) ^ ((n % 2) ? (start + n - 1) : 0);
    }
};
}

using Solution = method1::Solution;
