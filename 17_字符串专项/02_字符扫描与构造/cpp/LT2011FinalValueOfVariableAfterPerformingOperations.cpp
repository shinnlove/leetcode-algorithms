// LeetCode 2011 · 执行操作后的变量值 / Final Value of Variable After Performing Operations · Easy
// 配套笔记  ../LT_2011_字符串专项_执行操作后的变量值.md
// 手算样例 1（参数列表 → 参考结果）  [["--X","X++","X++"]] → 1
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1123
// https://leetcode.cn/problems/final-value-of-variable-after-performing-operations/
// 计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2011.Final%20Value%20of%20Variable%20After%20Performing%20Operations/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数
// 操作仅四种，且 $n ≤ 100$，顺序模拟即可。`++X` 与 `X++` 都使变量加一，`--X` 与 `X--` 都减一，真正起作用的是中间那个字符。 因此对每个串看 $s[1]$ 是否为 `'+'`，将 $+1$ 或 $-1$ 求和。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 operations 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2011.Final%20Value%20of%20Variable%20After%20Performing%20Operations/README.md
namespace method1 {
class Solution {
public:
    int finalValueAfterOperations(vector<string>& operations) {
        int ans = 0;
        for (auto& s : operations) {
            ans += s[1] == '+' ? 1 : -1;
        }
        return ans;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/final-value-of-variable-after-performing-operations.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    int finalValueAfterOperations(vector<string>& operations) {
        return accumulate(cbegin(operations), cend(operations), 0,
                          [](const auto& total, const auto& x) {
                              return total + ((x[1] == '+') ? 1 : -1);
                          });
    }
};
}

using Solution = method1::Solution;
