// LeetCode 1733 · 需要教语言的最少人数 / Minimum Number of People to Teach · Medium
// 配套笔记  ../LT_1733_贪心_需要教语言的最少人数.md
// 手算样例 1（参数列表 → 参考结果）  [2,[[1],[2],[1,2]],[[1,2],[1,3],[2,3]]] → 1
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1311
// https://leetcode.cn/problems/minimum-number-of-people-to-teach/
// 模拟 + 统计、暴力枚举、计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1733.Minimum%20Number%20of%20People%20to%20Teach/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/44/b/1733.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟 + 统计
// 只能教一种语言，且只需让当前不能沟通的好友对变得能沟通。好友关系无跨对传递，不必考虑间接连通。 先收集所有「语言集合不相交」的好友两端，这些人构成必须被考虑的集合 $s$。 在 $s$ 中统计各语言的掌握人数，教掌握最多的那种，需教人数为 $|s|$ 减去该最大值。
// 时间复杂度 O(m^2k)。其中 m 为语言的数量，而 k 为好友关系的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1733.Minimum%20Number%20of%20People%20to%20Teach/README.md
namespace method1 {
class Solution {
public:
    int minimumTeachings(int n, vector<vector<int>>& languages, vector<vector<int>>& friendships) {
        unordered_set<int> s;
        auto check = [&](int u, int v) {
            for (int x : languages[u - 1]) {
                for (int y : languages[v - 1]) {
                    if (x == y) {
                        return true;
                    }
                }
            }
            return false;
        };
        for (auto& e : friendships) {
            int u = e[0], v = e[1];
            if (!check(u, v)) {
                s.insert(u);
                s.insert(v);
            }
        }
        if (s.empty()) {
            return 0;
        }
        vector<int> cnt(n + 1);
        for (int u : s) {
            for (int& l : languages[u - 1]) {
                // cnt 以 l 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                ++cnt[l];
            }
        }
        return s.size() - ranges::max(cnt);
    }
};
}

// 解法 2 · 暴力枚举
// 时间复杂度：O(nm+nf)，其中 n 是语言种数，m 是 languages 的长度，f 是 friendships 的长度。 空间复杂度：O(nm + f)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/44/b/1733.md
namespace method2 {
class Solution {
public:
    int minimumTeachings(int n, vector<vector<int>>& languages, vector<vector<int>>& friendships) {
        int m = languages.size();
        vector learned(m, vector<int8_t>(n + 1));
        for (int i = 0; i < m; i++) {
            for (int x : languages[i]) {
                learned[i][x] = true;
            }
        }

        vector<pair<int, int>> todo_list;
        for (auto& f : friendships) {
            int u = f[0] - 1, v = f[1] - 1; // 减一，下标从 0 开始
            bool ok = false;
            for (int x : languages[u]) {
                if (learned[v][x]) { // 两人可以相互沟通，无需学习语言
                    ok = true;
                    break;
                }
            }
            if (!ok) {
                todo_list.emplace_back(u, v);
            }
        }

        int ans = m;
        for (int k = 1; k <= n; k++) { // 枚举需要教的语言 k
            unordered_set<int> st;
            for (auto& [u, v] : todo_list) {
                if (!learned[u][k]) { // u 需要学习语言 k
                    st.insert(u);
                }
                if (!learned[v][k]) { // v 需要学习语言 k
                    st.insert(v);
                }
            }
            ans = min(ans, (int) st.size()); // st.size() 是需要学习语言 k 的人数
        }
        return ans;
    }
};
}

// 解法 3 · 计数
// 时间复杂度：O(nm + nf)，其中 n 是语言种数，m 是 languages 的长度，f 是 friendships 的长度。 空间复杂度：O(nm)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/44/b/1733.md
namespace method3 {
class Solution {
public:
    int minimumTeachings(int n, vector<vector<int>>& languages, vector<vector<int>>& friendships) {
        int m = languages.size();
        vector learned(m, vector<int8_t>(n + 1));
        for (int i = 0; i < m; i++) {
            for (int x : languages[i]) {
                learned[i][x] = true;
            }
        }

        int total = 0;
        vector<int8_t> vis(m);
        vector<int> cnt(n + 1);

        auto add = [&](int u) -> void {
            if (vis[u]) {
                return;
            }
            vis[u] = true; // 避免重复统计
            total++;
            for (int x : languages[u]) {
                // cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[x]++;
            }
        };

        for (auto& f : friendships) {
            int u = f[0] - 1, v = f[1] - 1; // 下标从 0 开始
            bool ok = false;
            for (int x : languages[u]) {
                if (learned[v][x]) { // 两人可以相互沟通，无需学习语言
                    ok = true;
                    break;
                }
            }
            if (!ok) {
                add(u);
                add(v);
            }
        }

        return total - ranges::max(cnt);
    }
};
}

using Solution = method1::Solution;
