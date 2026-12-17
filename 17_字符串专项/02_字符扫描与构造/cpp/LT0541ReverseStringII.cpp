// LeetCode 541 · 反转字符串 II / Reverse String II · Easy
// 配套笔记  ../LT_0541_字符串专项_反转字符串_II.md
// 每 2k 个字符反转前 k 个。
// 手算样例 1（参数列表 → 参考结果）  ["abcdefg",2] → "bacdfeg"
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #402
// https://leetcode.cn/problems/reverse-string-ii/
// 双指针、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0541.Reverse%20String%20II/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/541.%20Reverse%20String%20II
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// 每 $2k$ 个字符中，只反转前 $k$ 个。直接按块处理即可，无需复杂结构。 把字符串转成数组，步长 $2k$ 切片反转前 $k$ 个字符。最后一块不足 $k$ 时，切片会自然截断。拼回字符串即得。 我们可以遍历字符串 $s$，每次遍历 $2k$ 个字符，然后利用双指针技巧，对这 $2k$ 个字符中的前 $k$ 个字符进行反转。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0541.Reverse%20String%20II/README.md
namespace method1 {
class Solution {
public:
    string reverseStr(string s, int k) {
        int n = s.size();
        for (int i = 0; i < n; i += 2 * k) {
            reverse(s.begin() + i, s.begin() + min(i + k, n));
        }
        return s;
    }
};
}

// 解法 2 · 双指针
// 时间 O(／s／k)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/541.%20Reverse%20String%20II
namespace method2 {
class Solution {
 public:
  string reverseStr(string s, int k) {
    for (size_t i = 0; i < s.length(); i += 2 * k) {
      int l = i;
      int r = min(i + k - 1, s.length() - 1);
      // 当 l 和 r 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
      while (l < r)
        swap(s[l++], s[r--]);
    }

    return s;
  }
};
}

using Solution = method1::Solution;
