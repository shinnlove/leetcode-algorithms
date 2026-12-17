// LeetCode 481 · 神奇字符串 / Magical String · Medium
// 配套笔记  ../LT_0481_双指针_神奇字符串.md
// 手算样例 1（参数列表 → 参考结果）  [6] → 3
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #1458
// https://leetcode.cn/problems/magical-string/
// 模拟构造过程
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0481.Magical%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟构造过程
// 魔术串由自身的游程长度描述：第一组一个 $1$，第二组两个 $2$，之后 $1$ 与 $2$ 交替，组大小由串本身给出。要求前 $n$ 位中 $1$ 的个数。 从已知前缀 $122$ 出发，指针 $i$ 指向「下一组该出现几次」，末位决定下一组是 $1$ 还是 $2$（用 $3-pre$ 翻转），直到长度达到 $n$。 构造与计数同一趟完成。组大小读的是已经写下的字符，因此指针 $i$ 不会超过当前长度。
// 时间复杂度 O(n)，空间复杂度 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0481.Magical%20String/README.md
namespace method1 {
class Solution {
public:
    int magicalString(int n) {
        vector<int> s = {1, 2, 2};
        for (int i = 2; s.size() < n; ++i) {
            int pre = s.back();
            int cur = 3 - pre;
            for (int j = 0; j < s[i]; ++j) {
                s.emplace_back(cur);
            }
        }
        return count(s.begin(), s.begin() + n, 1);
    }
};
}

using Solution = method1::Solution;
