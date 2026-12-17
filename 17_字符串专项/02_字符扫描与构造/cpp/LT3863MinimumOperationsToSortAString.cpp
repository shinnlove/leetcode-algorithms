// LeetCode 3863 · 将一个字符串排序的最小操作次数 / Minimum Operations to Sort a String · Medium
// 配套笔记  ../LT_3863_字符串专项_将一个字符串排序的最小操作次数.md
// 手算样例 1（参数列表 → 参考结果）  ["dog"] → 1
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1998
// https://leetcode.cn/problems/minimum-operations-to-sort-a-string/
// 分类讨论
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3863.Minimum%20Operations%20to%20Sort%20a%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 分类讨论
// 每次只能排序一个真子串，求使整串非降的最少次数。 $|s| ≤ 10^5$，不能模拟多次排序。 一次操作可排好任意真子串，故答案只取决于最小、最大字符能否被一次或两次「搬到端点」。 已有序则 $0$；长度为 $2$ 且无序则无法选真子串覆盖全部，为 $-1$。最小已在首或最大已在尾，一次即可；二者之一在中间则两次；否则三次。 分类讨论覆盖全部情形，线性检查。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3863.Minimum%20Operations%20to%20Sort%20a%20String/README.md
namespace method1 {
class Solution {
public:
    int minOperations(string s) {
        int n = s.size();
        bool sorted = true;

        for (int i = 1; i < n; ++i) {
            if (s[i] < s[i - 1]) {
                sorted = false;
                break;
            }
        }

        if (sorted) {
            return 0;
        }

        if (n == 2) {
            return -1;
        }

        char mn = *min_element(s.begin(), s.end());
        char mx = *max_element(s.begin(), s.end());

        if (s[0] == mn || s[n - 1] == mx) {
            return 1;
        }

        for (int i = 1; i < n - 1; ++i) {
            if (s[i] == mn || s[i] == mx) {
                return 2;
            }
        }

        return 3;
    }
};
}

// 解法 2 · 贪心
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-operations-to-sort-a-string.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

// greedy
class Solution {
public:
    int minOperations(string s) {
        if (is_sorted(cbegin(s), cend(s))) {
            return 0;
        }
        if (size(s) == 2) {
            return -1;
        }
        const auto& [mn, mx] = minmax_element(next(cbegin(s)), prev(cend(s)));
        return (s[0] == ranges::min(s) || s.back() == ranges::max(s)) ? 1 : ((s[0] <= *mx || s.back() >= *mn) ? 2 : 3);
    }
};
}

using Solution = method1::Solution;
