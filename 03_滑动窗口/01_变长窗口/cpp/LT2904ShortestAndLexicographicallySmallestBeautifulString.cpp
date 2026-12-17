// LeetCode 2904 · 最短且字典序最小的美丽子字符串 / Shortest and Lexicographically Smallest Beautiful String · Medium
// 配套笔记  ../LT_2904_滑动窗口_最短且字典序最小的美丽子字符串.md
// 手算样例 1（参数列表 → 参考结果）  ["100011001",3] → "11001"
// 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
// 03_滑动窗口 / 01_变长窗口 · 全局 #1532
// https://leetcode.cn/problems/shortest-and-lexicographically-smallest-beautiful-string/
// 枚举、双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2904.Shortest%20and%20Lexicographically%20Smallest%20Beautiful%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// 美丽子串含恰好 $k$ 个 $1$。 $n ≤ 100$，枚举全部 $O(n^2)$ 个子串并统计 $1$ 的个数可行。对每个合法子串，按「更短优先，长度相同则字典序更小」更新答案即可。 实现中左端点 $i$ 固定后，右端点从 $i+k$ 起扫，因至少需要 $k$ 个字符才能放下 $k$ 个 $1$。
// 时间复杂度 O(n^3)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2904.Shortest%20and%20Lexicographically%20Smallest%20Beautiful%20String/README.md
namespace method1 {
class Solution {
public:
    string shortestBeautifulSubstring(string s, int k) {
        int n = s.size();
        string ans = "";
        for (int i = 0; i < n; ++i) {
            for (int j = i + k; j <= n; ++j) {
                string t = s.substr(i, j - i);
                int cnt = count(t.begin(), t.end(), '1');
                if (cnt == k && (ans == "" || j - i < ans.size() || (j - i == ans.size() && t < ans))) {
                    ans = t;
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · 双指针
// 枚举在 $n=100$ 时尚可，但对每个子串调用 $count$ 会重复扫描同一区间。美丽子串对应窗口内 $1$ 的个数恰为 $k$，且去掉前导 $0$ 不会减少 $1$ 的个数，因而最短候选必无前导零。 用双指针维护窗口：右端纳入字符，当 $1$ 的个数超过 $k$ 或左端为 $0$ 时收缩左端。每当个数恰为 $k$，再与当前最优串比较长度与字典序。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2904.Shortest%20and%20Lexicographically%20Smallest%20Beautiful%20String/README.md
namespace method2 {
class Solution {
public:
    string shortestBeautifulSubstring(string s, int k) {
        int i = 0, j = 0, cnt = 0;
        int n = s.size();
        string ans = "";
        // 边界自测  令 j 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while (j < n) {
            cnt += s[j] == '1';
            while (cnt > k || (i < j && s[i] == '0')) {
                cnt -= s[i++] == '1';
            }
            ++j;
            string t = s.substr(i, j - i);
            if (cnt == k && (ans == "" || j - i < ans.size() || (j - i == ans.size() && t < ans))) {
                ans = t;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
