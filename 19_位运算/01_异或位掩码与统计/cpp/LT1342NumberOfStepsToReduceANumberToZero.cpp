// LeetCode 1342 · 将数字变成 0 的操作次数 / Number of Steps to Reduce a Number to Zero · Easy
// 19_位运算 / 01_异或位掩码与统计 · 全局 #744
// https://leetcode.cn/problems/number-of-steps-to-reduce-a-number-to-zero/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1342.Number%20of%20Steps%20to%20Reduce%20a%20Number%20to%20Zero/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 偶数移位、奇数减一
// 偶数除以 $2$，奇数减 $1$，问到 $0$ 的步数。 $num ≤ 10^6$，直接模拟即可：奇数则减一，否则右移，计数直到变为 $0$。
// 时间 O(n)，额外空间 O(1)，n 为送入扫描的元素数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1342.Number%20of%20Steps%20to%20Reduce%20a%20Number%20to%20Zero/README.md
namespace method1 {
class Solution {
public:
    int numberOfSteps(int num) {
        int ans = 0;
        while (num) {
            num = num & 1 ? num - 1 : num >> 1;
            ++ans;
        }
        return ans;
    }
};
}

// 解法 2 · 位运算
// 代码使用位集合。 完整实现位于本题的 C++ 文件。返回处 `return subtractSteps + divideSteps` 给出了这一版最终取值的位置。
// 时间 O(1)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1342.%20Number%20of%20Steps%20to%20Reduce%20a%20Number%20to%20Zero
namespace method2 {
class Solution {
 public:
  int numberOfSteps(unsigned num) {
    if (num == 0)
      return 0;
    const int subtractSteps = popcount(num);
    const int divideSteps = 31 - __builtin_clz(num);
    return subtractSteps + divideSteps;
  }
};
}

using Solution = method1::Solution;
