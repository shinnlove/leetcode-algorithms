// LeetCode 942 · 增减字符串匹配 / DI String Match · Easy
// 配套笔记  ../LT_0942_贪心_增减字符串匹配.md
// 手算样例 1（参数列表 → 参考结果）  ["IDID"] → [0,4,1,3,2]
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1079
// https://leetcode.cn/problems/di-string-match/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0942.DI%20String%20Match/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 用 $0..n$ 各一次构造排列，使 `'I'`/`'D'` 对应相邻升降。 $n≤ 10^5$，不能回溯。遇 `'I'` 放当前最小剩余，遇 `'D'` 放当前最大剩余，最后补上剩下的那个数，贪心即可满足所有相邻关系。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0942.DI%20String%20Match/README.md
namespace method1 {
class Solution {
public:
    vector<int> diStringMatch(string s) {
        int n = s.size();
        int low = 0, high = n;
        vector<int> ans(n + 1);
        for (int i = 0; i < n; ++i) {
            if (s[i] == 'I') {
                ans[i] = low++;
            } else {
                ans[i] = high--;
            }
        }
        ans[n] = low;
        return ans;
    }
};
}

using Solution = method1::Solution;
