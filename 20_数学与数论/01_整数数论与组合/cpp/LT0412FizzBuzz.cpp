// LeetCode 412 · Fizz Buzz / Fizz Buzz · Easy
// 配套笔记  ../LT_0412_数学与数论_Fizz_Buzz.md
// 先检查同时整除三与五的情况。
// 手算样例 1（参数列表 → 参考结果）  [3] → ["1","2","Fizz"]
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #326
// https://leetcode.cn/problems/fizz-buzz/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0412.Fizz%20Buzz/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 按规则输出 $1$ 到 $n$ 的读法，约束下线性扫描即可。 对每个 $i$ 先判断能否被 $15$ 整除，再判断 $3$ 与 $5$，最后才写入数字本身。先判 $15$，避免同时满足两个条件时漏写 $FizzBuzz$。 我们遍历从 1 到 n 的每个整数，对于每个整数，我们检查它是否是 3 和 5 的倍数，或者只是 3 的倍数，或者只是 5 的倍数。根据检查的结果，我们将相应的字符串添加到答案数组中。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是题目给定的整数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0412.Fizz%20Buzz/README.md
namespace method1 {
class Solution {
public:
    vector<string> fizzBuzz(int n) {
        vector<string> ans;
        for (int i = 1; i <= n; ++i) {
            string s = "";
            if (i % 3 == 0) {
                s += "Fizz";
            }
            if (i % 5 == 0) {
                s += "Buzz";
            }
            if (s.empty()) {
                s = to_string(i);
            }
            ans.push_back(s);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
