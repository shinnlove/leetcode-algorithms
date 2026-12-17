// LeetCode 3314 · 构造最小位运算数组 I / Construct the Minimum Bitwise Array I · Easy
// 配套笔记  ../LT_3314_位运算_构造最小位运算数组_I.md
// 手算样例 1（参数列表 → 参考结果）  [[2,3,5,7]] → [-1,1,4,3]
// 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
// 19_位运算 / 01_异或位掩码与统计 · 全局 #1552
// https://leetcode.cn/problems/construct-the-minimum-bitwise-array-i/
// 位运算
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3314.Construct%20the%20Minimum%20Bitwise%20Array%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 位运算
// $a \lor (a+1)$ 总会把 $a$ 最低的 $0$ 置 $1$，结果必为奇数。本题元素为质数，偶数只有 $2$，故 $2$ 无解。 对奇数 $x$，最小的 $a$ 是把 $x$ 中最低 $0$ 的下一位 $1$ 打掉，使 $a \lor (a+1)$ 仍等于 $x$。 从低到高找第一个为 $0$ 的位 $i$，令 $a = x \oplus 2^{i-1}$。 $n ≤ 100$ 且 $x ≤ 10^3$，逐位扫描即可。
// 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 和 M 分别是数组 nums 的长度和数组中的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3314.Construct%20the%20Minimum%20Bitwise%20Array%20I/README.md
namespace method1 {
class Solution {
public:
    vector<int> minBitwiseArray(vector<int>& nums) {
        vector<int> ans;
        for (int x : nums) {
            if (x == 2) {
                ans.push_back(-1);
            } else {
                for (int i = 1; i < 32; ++i) {
                    // 把目标位移到最低位，再用掩码 1 去掉更高位，所得结果只能是 0 或 1。
                    if (x >> i & 1 ^ 1) {
                        ans.push_back(x ^ 1 << (i - 1));
                        break;
                    }
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 枚举
// 时间 O(n * r)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/construct-the-minimum-bitwise-array-i.cpp
namespace method2 {
class Solution {
public:
    vector<int> minBitwiseArray(vector<int>& nums) {
        vector<int> result(size(nums), -1);
        for (int i = 0; i < size(nums); ++i) {
            for (int j = 0; j < nums[i]; ++j) {
                if ((j | (j + 1)) == nums[i]) {
                    result[i] = j;
                    break;
                }
            }
        }
        return result;
    }
};
}

// 解法 3 · 递归调用实现
// 时间 O(\Sigma lognums[i]) \approx O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3314.%20Construct%20the%20Minimum%20Bitwise%20Array%20I
namespace method3 {
class Solution {
 public:
  vector<int> minBitwiseArray(vector<int>& nums) {
    vector<int> ans;

    for (const int num : nums)
      ans.push_back(num == 2 ? -1 : num - getLeadingOneOfLastGroupOfOnes(num));

    return ans;
  }

 private:
  // Returns the leading one of the last group of 1s in the binary
  // representation of num. For example, if num = 0b10111, the leading one of
  // the last group of 1s is 0b100.
  int getLeadingOneOfLastGroupOfOnes(int num) {
    int leadingOne = 1;
    while ((num & leadingOne) > 0)
      leadingOne <<= 1;
    return leadingOne >> 1;
  }
};
}

using Solution = method1::Solution;
