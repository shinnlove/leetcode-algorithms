// LeetCode 1945 · 字符串转化后的各位数字之和 / Sum of Digits of String After Convert · Easy
// 配套笔记  ../LT_1945_字符串专项_字符串转化后的各位数字之和.md
// 手算样例 1（参数列表 → 参考结果）  ["zbax",2] → 8
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1733
// https://leetcode.cn/problems/sum-of-digits-of-string-after-convert/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1945.Sum%20of%20Digits%20of%20String%20After%20Convert/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 先把字母换成位置数字再做 $k$ 次数位和。变换规则已给定，按描述模拟即可。 字母映射后字符串长度仍为 $O(n)$，随后每次数位和使值迅速变小，循环 $k$ 次后转回整数。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1945.Sum%20of%20Digits%20of%20String%20After%20Convert/README.md
namespace method1 {
class Solution {
public:
    int getLucky(string s, int k) {
        string t;
        for (char c : s) {
            t += to_string(c - 'a' + 1);
        }
        s = t;
        while (k--) {
            int t = 0;
            for (char c : s) {
                t += c - '0';
            }
            s = to_string(t);
        }
        return stoi(s);
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n + logn + log(logn) + ...) = O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sum-of-digits-of-string-after-convert.cpp
namespace method2 {
// Time:  O(n + logn + log(logn) + ...) = O(n)
// Space: O(1)

class Solution {
public:
    int getLucky(string s, int k) {
        int total = accumulate(cbegin(s), cend(s), 0,
                               [](const auto& total, const auto& x) {
                                   const auto num = x - 'a' + 1;
                                   return total + num / 10 + num % 10;
                               });
        while (--k && total > 9) {
            int new_total = 0;
            for (; total; total /= 10) {
                new_total += total % 10;
            }
            total = new_total;
        }
        return total;
    }
};
}

// 解法 3 · 乘除取位、递归调用实现
// 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1945.%20Sum%20of%20Digits%20of%20String%20After%20Convert
namespace method3 {
class Solution {
 public:
  int getLucky(string s, int k) {
    int ans = convert(s);
    for (int i = 1; i < k; ++i)
      ans = getDigitSum(ans);
    return ans;
  }

 private:
  int convert(string s) {
    int sum = 0;
    for (const char c : s) {
      const int val = c - 'a' + 1;
      // Do one transform to prevent integer overflow.
      sum += val < 10 ? val : (val % 10 + val / 10);
    }
    return sum;
  }

  int getDigitSum(int num) {
    int digitSum = 0;
    // 边界自测  令 num 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
    while (num > 0) {
      digitSum += num % 10;
      num /= 10;
    }
    return digitSum;
  }
};
}

using Solution = method1::Solution;
