// LeetCode 1927 · 求和游戏 / Sum Game · Medium
// 配套笔记  ../LT_1927_贪心_求和游戏.md
// 手算样例 1（参数列表 → 参考结果）  ["5023"] → false
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1774
// https://leetcode.cn/problems/sum-game/
// 分类讨论
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1927.Sum%20Game/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 分类讨论
// 双方交替填 `?`，Alice 要使左右半和不同。完整博弈树随问号个数指数增长，但最优策略可归结为问号奇偶与两侧已有数字之差。 问号总数为奇数时 Alice 先手多填一次，必能使两侧不等。偶数时双方总能把剩余问号对冲到同一侧，Bob 能逼平当且仅当已有和之差恰好等于 $9$ 乘以两侧问号数之差的一半。 因此扫描左右半的问号个数与数字和，按上述等式判断即可，无需模拟对局。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1927.Sum%20Game/README.md
namespace method1 {
class Solution {
public:
    bool sumGame(string num) {
        int n = num.size();
        int cnt1 = 0, cnt2 = 0;
        int s1 = 0, s2 = 0;
        for (int i = 0; i < n / 2; ++i) {
            if (num[i] == '?') {
                cnt1++;
            } else {
                s1 += num[i] - '0';
            }
        }
        for (int i = n / 2; i < n; ++i) {
            if (num[i] == '?') {
                cnt2++;
            } else {
                s2 += num[i] - '0';
            }
        }
        return (cnt1 + cnt2) % 2 == 1 || (s1 - s2) != 9 * (cnt2 - cnt1) / 2;
    }
};
}

// 解法 2 · 递归调用实现
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1927.%20Sum%20Game
namespace method2 {
class Solution {
 public:
  bool sumGame(string num) {
    const int n = num.length();
    double ans = 0.0;

    for (int i = 0; i < n / 2; ++i)
      // 本轮对 ans 的贡献是 getExpectation(num[i])。手推时保留累加前后的两个值，检查是否多算了一次。
      ans += getExpectation(num[i]);

    for (int i = n / 2; i < n; ++i)
      ans -= getExpectation(num[i]);

    return ans != 0.0;
  }

 private:
  double getExpectation(char c) {
    return c == '?' ? 4.5 : c - '0';
  }
};
}

using Solution = method1::Solution;
