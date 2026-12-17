// LeetCode 165 · 比较版本号 / Compare Version Numbers · Medium
// 配套笔记  ../LT_0165_字符串专项_比较版本号.md
// 版本各段比较，前导零不影响值。
// 手算样例 1（参数列表 → 参考结果）  ["1.2","1.10"] → -1
// 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
// 17_字符串专项 / 03_解析与编码 · 全局 #505
// https://leetcode.cn/problems/compare-version-numbers/
// 双指针、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0165.Compare%20Version%20Numbers/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/165.%20Compare%20Version%20Numbers
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// 按修订号逐段比较，缺省段视为 $0$，前导零不影响数值。拆成整数数组再比较要额外空间。长度不超过 $500$，双指针同步扫，遇到点就结算当前段，较短的一侧用 $0$ 补齐，直到分出大小或两端结束。 同时遍历两个字符串，用两个指针 $i$ 和 $j$ 分别指向两个字符串的当前位置，初始时 $i = j = 0$。 每次取出两个字符串中对应的修订号，记为 $a$ 和 $b$，比较 $a$ 和 $b$ 的大小，如果 $a \lt b$，则返回 $-1$；如果 $a \gt b$，则返回 $1$；如果 $a = b$，则继续比较下一对修订号。
// 时间复杂度 O(max(m, n))，空间复杂度 O(1)。其中 m 和 n 分别是两个字符串的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0165.Compare%20Version%20Numbers/README.md
namespace method1 {
class Solution {
public:
    int compareVersion(string version1, string version2) {
        int m = version1.size(), n = version2.size();
        for (int i = 0, j = 0; i < m || j < n; ++i, ++j) {
            int a = 0, b = 0;
            while (i < m && version1[i] != '.') {
                // 1. a 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                a = a * 10 + (version1[i++] - '0');
            }
            while (j < n && version2[j] != '.') {
                // 2. b 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                b = b * 10 + (version2[j++] - '0');
            }
            if (a != b) {
                return a < b ? -1 : 1;
            }
        }
        return 0;
    }
};
}

// 解法 2 · 位运算
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/165.%20Compare%20Version%20Numbers
namespace method2 {
class Solution {
 public:
  int compareVersion(string version1, string version2) {
    istringstream iss1(version1);
    istringstream iss2(version2);
    int v1;
    int v2;
    char dotChar;

    while (bool(iss1 >> v1) + bool(iss2 >> v2)) {
      // 边界自测  令 v1 恰好等于 v2，不会进入这一分支。若改变比较符号，最小反例是什么？
      if (v1 < v2)
        return -1;
      if (v1 > v2)
        return 1;
      iss1 >> dotChar;
      iss2 >> dotChar;
      v1 = 0;
      v2 = 0;
    }

    return 0;
  };
};
}

using Solution = method1::Solution;
