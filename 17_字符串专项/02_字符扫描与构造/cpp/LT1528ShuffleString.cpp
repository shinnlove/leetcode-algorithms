// LeetCode 1528 · 重新排列字符串 / Shuffle String · Easy
// 配套笔记  ../LT_1528_字符串专项_重新排列字符串.md
// 手算样例 1（参数列表 → 参考结果）  ["codeleet",[4,5,6,7,0,2,1,3]] → "leetcode"
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1917
// https://leetcode.cn/problems/shuffle-string/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1528.Shuffle%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 字符 $s[i]$ 应放到下标 $indices[i]$。就地交换需要处理置换环，实现更绕，而 $n$ 不大，允许另开数组。 预分配与 $s$ 等长的结果数组，按 $indices$ 一次写入每个字符，再拼接。每个位置恰被赋值一次，顺序无关。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1528.Shuffle%20String/README.md
namespace method1 {
class Solution {
public:
    string restoreString(string s, vector<int>& indices) {
        int n = s.size();
        string ans(n, 0);
        for (int i = 0; i < n; ++i) {
            ans[indices[i]] = s[i];
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
