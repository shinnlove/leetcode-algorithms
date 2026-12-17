// LeetCode 1593 · 拆分字符串使唯一子字符串的数目最大 / Split a String Into the Max Number of Unique Substrings · Medium
// 配套笔记  ../LT_1593_回溯_拆分字符串使唯一子字符串的数目最大.md
// 手算样例 1（参数列表 → 参考结果）  ["ababccc"] → 5
// 自测  沿一个必然失败的分支走到返回处。下一个兄弟分支不应继承上一个分支的临时选择。
// 10_回溯 / 02_约束搜索与剪枝 · 全局 #1214
// https://leetcode.cn/problems/split-a-string-into-the-max-number-of-unique-substrings/
// 回溯 + 剪枝
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1593.Split%20a%20String%20Into%20the%20Max%20Number%20of%20Unique%20Substrings/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 回溯 + 剪枝
// 把字符串拆成尽量多段互不相同的子串。 $n≤ 16$，回溯全部拆法可行，但若当前段数加上剩余字符数已不超过已知答案，继续搜也不会更优。 从下标 $i$ 枚举下一段结束位置 $j$，仅当 $s[i:j]$ 尚未用过时纳入集合并递归。用集合判重，并用 $len(st)+n-i≤ ans$ 剪枝。
// 时间复杂度 O(n^2 2^n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1593.Split%20a%20String%20Into%20the%20Max%20Number%20of%20Unique%20Substrings/README.md
namespace method1 {
class Solution {
public:
    int maxUniqueSplit(string s) {
        unordered_set<string> st;
        int n = s.size();
        int ans = 0;
        auto dfs = [&](this auto&& dfs, int i) -> void {
            if (st.size() + n - i <= ans) {
                return;
            }
            if (i >= n) {
                // 1. ans 是滚动维护的历史最大值。新候选 (int) st.size() 不能改进时保留原值。
                ans = max(ans, (int) st.size());
                return;
            }
            // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for (int j = i + 1; j <= n; ++j) {
                string t = s.substr(i, j - i);
                if (!st.contains(t)) {
                    st.insert(t);
                    dfs(j);
                    st.erase(t);
                }
            }
        };
        dfs(0);
        return ans;
    }
};
}

// 解法 2 · 哈希集合、位运算
// 时间 O(n * 2^(n - 1))，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/split-a-string-into-the-max-number-of-unique-substrings.cpp
namespace method2 {
// Time:  O(n * 2^(n - 1))
// Space: O(n)

class Solution {
public:
    int maxUniqueSplit(string s) {
        int result = 1;
        int total = 1 << (size(s) - 1);
        for (uint32_t mask = 0; mask < total;)  {
            if(__builtin_popcount(mask) < result) {
                ++mask;
                continue;
            }
            unordered_set<string> lookup;
            string curr;
            bool unique = true;
            for (uint32_t i = 0, base = total / 2; i < size(s); ++i, base >>= 1) {
                curr.push_back(s[i]);
                if ((mask & base) || base == 0) {
                    if (!lookup.emplace(curr).second) {
                        unique = false;
                        mask = base ? (mask | (base - 1)) + 1 : mask + 1;  // pruning, try next mask without base
                        break;
                    }
                    curr.clear();
                }
            }
            if (!unique) {
                continue;
            }
            // result 是滚动维护的历史最大值。新候选 int(size(lookup)) 不能改进时保留原值。
            result = max(result, int(size(lookup)));
            ++mask;
        }
        return result;
    }
};
}

using Solution = method1::Solution;
