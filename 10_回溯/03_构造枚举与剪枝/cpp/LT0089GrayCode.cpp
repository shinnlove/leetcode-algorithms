// LeetCode 89 · 格雷编码 / Gray Code · Medium
// 配套笔记  ../LT_0089_回溯_格雷编码.md
// 手算样例 1（参数列表 → 参考结果）  [2] → [0,1,3,2]
// 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
// 10_回溯 / 03_构造枚举与剪枝 · 全局 #1234
// https://leetcode.cn/problems/gray-code/
// 二进制码转格雷码
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0089.Gray%20Code/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二进制码转格雷码
// 从 $0$ 出发回溯，每次翻转一个尚未使用的比特，直到得到 $2^n$ 个数，可以构造出一条格雷码序列。 $n ≤ 16$ 搜索能完成，但要显式判重，还要保证首尾也只差一位。 其实不必搜索。二进制反射格雷码有闭式： $i$ 对应 $i \oplus (i \gg 1)$。该公式保证相邻整数的码只差一位，且 $0$ 与 $2^n - 1$ 也只差最高位。 因此直接把 $[0, 2^n)$ 映射过去即可得到答案。
// 时间复杂度 O(2^n)，空间复杂度 O(1)。其中 n 为题目给定的整数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0089.Gray%20Code/README.md
namespace method1 {
class Solution {
public:
    vector<int> grayCode(int n) {
        vector<int> ans;
        for (int i = 0; i < 1 << n; ++i) {
            ans.push_back(i ^ (i >> 1));
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
