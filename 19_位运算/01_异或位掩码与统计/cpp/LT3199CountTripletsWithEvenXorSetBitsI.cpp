// LeetCode 3199 · 用偶数异或设置位计数三元组 I / Count Triplets with Even XOR Set Bits I · Easy
// 配套笔记  ../LT_3199_位运算_用偶数异或设置位计数三元组_I.md
// 手算样例 1（参数列表 → 参考结果）  [[1],[2],[3]] → 1
// 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
// 19_位运算 / 01_异或位掩码与统计 · 全局 #1970
// https://leetcode.cn/problems/count-triplets-with-even-xor-set-bits-i/
// 位运算、哈希表、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3199.Count%20Triplets%20with%20Even%20XOR%20Set%20Bits%20I/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-triplets-with-even-xor-set-bits-i.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 位运算
// 统计 $a_i\oplus b_j\oplus c_k$ 的置位数为偶数的三元组。三重循环在长度同为 $n$ 时是 $O(n^3)$。 异或的置位数奇偶等于三个数各自置位数奇偶之和的奇偶，只需 $0/1$ 两个桶。 分别统计三个数组的 $bit\_count\bmod 2$，再枚举 $i,j,k\in\{0,1\}$，当 $i+j+k$ 为偶数时累加桶的乘积。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 a、 b、 c 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3199.Count%20Triplets%20with%20Even%20XOR%20Set%20Bits%20I/README.md
namespace method1 {
class Solution {
public:
    int tripletCount(vector<int>& a, vector<int>& b, vector<int>& c) {
        int cnt1[2]{};
        int cnt2[2]{};
        int cnt3[2]{};
        for (int x : a) {
            ++cnt1[__builtin_popcount(x) & 1];
        }
        for (int x : b) {
            ++cnt2[__builtin_popcount(x) & 1];
        }
        for (int x : c) {
            ++cnt3[__builtin_popcount(x) & 1];
        }
        int ans = 0;
        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 2; ++j) {
                for (int k = 0; k < 2; ++k) {
                    if ((i + j + k) % 2 == 0) {
                        ans += cnt1[i] * cnt2[j] * cnt3[k];
                    }
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希表
// 时间: O(n + d ^ 3 log m) 空间: O(d)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-triplets-with-even-xor-set-bits-i.md
namespace method2 {
class Solution {
public:
    int tripletCount(vector<int>& a, vector<int>& b, vector<int>& c) {
        unordered_map<int, int> countA = count(a), countB = count(b), countC = count(c);
        int res = 0;
        for (auto& [x, p] : countA) {
            for (auto& [y, q] : countB) {
                for (auto& [z, r] : countC) {
                    if (__builtin_popcount(x ^ y ^ z) % 2 == 0) {
                        res += p * q * r;
                    }
                }
            }
        }
        return res;
    }

private:
    unordered_map<int, int> count(vector<int>& arr) {
        unordered_map<int, int> mp;
        for (int x : arr) {
            mp[x]++;
        }
        return mp;
    }
};
}

// 解法 3 · 枚举所有候选
// 时间: O(n ^ 3 log m) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-triplets-with-even-xor-set-bits-i.md
namespace method3 {
class Solution {
public:
    int tripletCount(vector<int>& a, vector<int>& b, vector<int>& c) {
        int res = 0;
        for (int x : a) {
            for (int y : b) {
                for (int z : c) {
                    if (__builtin_popcount(x ^ y ^ z) % 2 == 0) {
                        res++;
                    }
                }
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;
