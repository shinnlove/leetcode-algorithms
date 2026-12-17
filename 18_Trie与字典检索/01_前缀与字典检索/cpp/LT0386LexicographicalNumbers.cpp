// LeetCode 386 · 字典序排数 / Lexicographical Numbers · Medium
// 配套笔记  ../LT_0386_Trie与字典检索_字典序排数.md
// 手算样例 1（参数列表 → 参考结果）  [13] → [1,10,11,12,13,2,3,4,5,6,7,8,9]
// 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
// 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #740
// https://leetcode.cn/problems/lexicographical-numbers/
// 迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0386.Lexicographical%20Numbers/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 迭代
// 输出 $[1,n]$ 的字典序。排序全部数字为 $O(n log n log n)$。十叉树上前序遍历即字典序。 从 $1$ 出发：能乘 $10$ 则深入下一层；否则若个位为 $9$ 或 $v+1>n$ 则回退，再加一到兄弟。迭代 $n$ 次恰好枚举每个数一次。 我们首先定义一个变量 $v$，初始时 $v = 1$。然后我们从 $1$ 开始迭代，每次迭代都将 $v$ 添加到答案数组中。然后，如果 $v × 10 ≤ n$，我们将 $v$ 更新为 $v × 10$；否则，如果 $v \bmod 10 = 9$ 或者 $v + 1 > n$，我们就循环将 $v$ 除以 $10$。循环结束后，我们将 $v$ 加一。继续迭代，直到我们添加了 $n$ 个数到答案数组中。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是给定的整数 n。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0386.Lexicographical%20Numbers/README.md
namespace method1 {
class Solution {
public:
    vector<int> lexicalOrder(int n) {
        vector<int> ans;
        int v = 1;
        for (int i = 0; i < n; ++i) {
            ans.push_back(v);
            if (v * 10 <= n) {
                v *= 10;
            } else {
                while (v % 10 == 9 || v + 1 > n) {
                    v /= 10;
                }
                ++v;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
