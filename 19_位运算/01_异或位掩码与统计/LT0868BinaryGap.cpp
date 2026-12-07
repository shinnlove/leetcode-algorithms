// LeetCode 868 · 二进制间距 / Binary Gap · Easy
// 19_位运算 / 01_异或位掩码与统计 · 全局 #1075
// https://leetcode.cn/problems/binary-gap/
// 位运算、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0868.Binary%20Gap/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/868.%20Binary%20Gap
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 位运算
// 求二进制中两个相邻 $1$ 的最大距离。 $n≤ 10^9$，移位扫描全部比特即可，不必转成字符串。 记下上一个 $1$ 的位次，再遇到 $1$ 时用间距更新答案。没有两个 $1$ 则间距保持为 $0$。
// 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是题目给定的整数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0868.Binary%20Gap/README.md
namespace method1 {
class Solution {
public:
    int binaryGap(int n) {
        int ans = 0;
        for (int pre = 100, cur = 0; n != 0; n >>= 1) {
            if (n & 1) {
                ans = max(ans, cur - pre);
                pre = cur;
            }
            ++cur;
        }
        return ans;
    }
};
}

// 解法 2 · 逐项维护状态
// 完整实现位于本题的 C++ 文件。返回处 `return ans` 给出了这一版最终取值的位置。
// 时间 O(log n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/868.%20Binary%20Gap
namespace method2 {
class Solution {
 public:
  int binaryGap(int n) {
    int ans = 0;

    // d := the distance between any two 1s
    for (int d = -32; n; n /= 2, ++d)
      if (n % 2 == 1) {
        ans = max(ans, d);
        d = 0;
      }

    return ans;
  }
};
}

using Solution = method1::Solution;
