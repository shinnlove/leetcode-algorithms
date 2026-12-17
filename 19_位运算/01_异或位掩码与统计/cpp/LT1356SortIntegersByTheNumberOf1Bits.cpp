// LeetCode 1356 · 根据数字二进制下 1 的数目排序 / Sort Integers by The Number of 1 Bits · Easy
// 配套笔记  ../LT_1356_位运算_根据数字二进制下_1_的数目排序.md
// 手算样例 1（参数列表 → 参考结果）  [[0,1,2,3,4,5,6,7,8]] → [0,1,2,4,8,3,5,6,7]
// 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
// 19_位运算 / 01_异或位掩码与统计 · 全局 #1365
// https://leetcode.cn/problems/sort-integers-by-the-number-of-1-bits/
// 自定义排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1356.Sort%20Integers%20by%20The%20Number%20of%201%20Bits/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 自定义排序
// 先按二进制中 $1$ 的个数升序，个数相同再按数值升序。自定义排序键 $(x.bit\_count(), x)$ 一次比较即可同时满足两级次序。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1356.Sort%20Integers%20by%20The%20Number%20of%201%20Bits/README.md
namespace method1 {
class Solution {
public:
    vector<int> sortByBits(vector<int>& arr) {
        for (int& x : arr) {
            x += __builtin_popcount(x) * 100000;
        }
        // 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        ranges::sort(arr);
        for (int& x : arr) {
            x %= 100000;
        }
        return arr;
    }
};
}

// 解法 2 · 排序、位运算
// 时间 O(sort)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1356.%20Sort%20Integers%20by%20The%20Number%20of%201%20Bits
namespace method2 {
class Solution {
 public:
  vector<int> sortByBits(vector<int>& arr) {
    // 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
    ranges::sort(arr, ranges::less{}, [](const int a) {
      const int bitCount = bitset<32>(a).count();
      return pair<int, int>{bitCount, a};
    });
    return arr;
  }
};
}

using Solution = method1::Solution;
