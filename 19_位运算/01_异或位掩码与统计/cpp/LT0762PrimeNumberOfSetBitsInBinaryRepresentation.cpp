// LeetCode 762 · 二进制表示中质数个计算置位 / Prime Number of Set Bits in Binary Representation · Easy
// 配套笔记  ../LT_0762_位运算_二进制表示中质数个计算置位.md
// 手算样例 1（参数列表 → 参考结果）  [6,10] → 4
// 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
// 19_位运算 / 01_异或位掩码与统计 · 全局 #1367
// https://leetcode.cn/problems/prime-number-of-set-bits-in-binary-representation/
// 数学 + 位运算
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0762.Prime%20Number%20of%20Set%20Bits%20in%20Binary%20Representation/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数学 + 位运算
// 区间长度不超过 $10^4$，上界 $10^6$，二进制中 $1$ 的个数至多 $20$。枚举每个数统计比特再判断质数完全可行。 $20$ 以内质数只有八个，放进集合后 $bit\_count$ 一次查询即可。不必对每个个数做试除。
// 时间复杂度 O(n log m)。其中 n = right - left + 1，而 m 为 [left,.. right] 范围内的最大数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0762.Prime%20Number%20of%20Set%20Bits%20in%20Binary%20Representation/README.md
namespace method1 {
class Solution {
public:
    int countPrimeSetBits(int left, int right) {
        unordered_set<int> primes{2, 3, 5, 7, 11, 13, 17, 19};
        int ans = 0;
        for (int i = left; i <= right; ++i) {
            ans += primes.count(__builtin_popcount(i));
        }
        return ans;
    }
};
}

// 解法 2 · 哈希集合
// 时间 O(log(R - L)) = O(1)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/prime-number-of-set-bits-in-binary-representation.cpp
namespace method2 {
// Time:  O(log(R - L)) = O(1)
// Space: O(1)

class Solution {
public:
    int countPrimeSetBits(int L, int R) {
        static const unordered_set<uint32_t> primes{2, 3, 5, 7, 11, 13, 17, 19};
        int result = 0;
        for (int i = L; i <= R; ++i) {
            result += primes.count(bitCount(i));
        }
        return result;
    }

private:
    int bitCount(uint32_t n) {
        int count = 0;
        // 减一会翻转最低的 1 及它右边的所有位，再做按位与就只清除了这个 1。
        for (; n; n &= n - 1) {
            ++count;
        }
        return count;
    }
};
}

using Solution = method1::Solution;
