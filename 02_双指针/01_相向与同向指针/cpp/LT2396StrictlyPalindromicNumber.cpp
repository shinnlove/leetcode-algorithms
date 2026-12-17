// LeetCode 2396 · 严格回文的数字 / Strictly Palindromic Number · Medium
// 配套笔记  ../LT_2396_双指针_严格回文的数字.md
// 手算样例 1（参数列表 → 参考结果）  [9] → false
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #997
// https://leetcode.cn/problems/strictly-palindromic-number/
// 脑筋急转弯
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2396.Strictly%20Palindromic%20Number/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 脑筋急转弯
// 要求 $n$ 在每一个 $2..n-2$ 进制下都是回文。 $n ≥ 4$，可先看特殊进制而非真的转换所有进制。 $n=4$ 的二进制为 $100$； $n>4$ 时 $n-2$ 进制为 $12$。两者都不是回文，因此恒为假。 当 $n = 4$ 时，二进制表示为 $100$，不是回文串； 当 $n \gt 4$ 时，此时 $n - 2$ 进制表示为 $12$，不是回文串。 因此，我们可以直接返回 `false`。
// 时间复杂度 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2396.Strictly%20Palindromic%20Number/README.md
namespace method1 {
class Solution {
public:
    bool isStrictlyPalindromic(int n) {
        return false;
    }
};
}

using Solution = method1::Solution;
