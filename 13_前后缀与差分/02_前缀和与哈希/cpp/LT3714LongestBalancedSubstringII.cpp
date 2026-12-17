// LeetCode 3714 · 最长的平衡子串 II / Longest Balanced Substring II · Medium
// 配套笔记  ../LT_3714_前后缀与差分_最长的平衡子串_II.md
// 手算样例 1（参数列表 → 参考结果）  ["abbac"] → 4
// 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
// 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #898
// https://leetcode.cn/problems/longest-balanced-substring-ii/
// 枚举 + 前缀和 + 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3714.Longest%20Balanced%20Substring%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举 + 前缀和 + 哈希表
// 字符集只有 $\{a,b,c\}$ 且 $n≤ 10^5$，上一题的平方枚举不再适用。平衡子串按出现种类分成一段、两段与三段：单种即最长连续段；两种在去掉第三种后化为差分为 $0$ 的最长区间；三种则用二维差分 $(c_a-c_b,c_b-c_c)$ 首次出现的位置。 答案分为以下三种情况： 1. 平衡子串中只有一种字符，例如 `"aaa"`。 2. 平衡子串中有两种字符，例如 `"aabb"`。 3. 平衡子串中有三种字符，例如 `"abc"`。 我们分别定义三个函数 $calc1(s)$, $calc2(s, a, b)$ 和 $calc3(s)$ 来计算上述三种情况的最长平衡子串长度，最后返回三者的最大值。 对于 $calc1(s)$，我们只需要遍历字符串 $s$，统计每个连续字符的长度，取最大值即可。 对于 $calc2(s, a, b)$，我们可以使用前缀和和哈希表来计算最长的平衡子串长度。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3714.Longest%20Balanced%20Substring%20II/README.md
namespace method1 {
class Solution {
public:
    int longestBalanced(string s) {
        int x = calc1(s);
        int y = max({calc2(s, 'a', 'b'), calc2(s, 'b', 'c'), calc2(s, 'a', 'c')});
        int z = calc3(s);
        return max({x, y, z});
    }

private:
    int calc1(const string& s) {
        int res = 0;
        int i = 0, n = s.size();
        while (i < n) {
            int j = i + 1;
            while (j < n && s[j] == s[i]) {
                ++j;
            }
            // 1. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            res = max(res, j - i);
            i = j;
        }
        return res;
    }

    int calc2(const string& s, char a, char b) {
        int res = 0;
        int i = 0, n = s.size();
        while (i < n) {
            while (i < n && s[i] != a && s[i] != b) {
                ++i;
            }

            unordered_map<int, int> pos;
            pos[0] = i - 1;

            int d = 0;
            while (i < n && (s[i] == a || s[i] == b)) {
                d += (s[i] == a) ? 1 : -1;
                auto it = pos.find(d);
                if (it != pos.end()) {
                    res = max(res, i - it->second);
                } else {
                    pos[d] = i;
                }
                i++;
            }
        }
        return res;
    }

    static long long f(int x, int y) {
        return ((long long) (x + 100000) << 20) | (long long) (y + 100000);
    }

    int calc3(const string& s) {
        unordered_map<long long, int> pos;
        pos[f(0, 0)] = -1;

        int cnt[3] = {0, 0, 0};
        int res = 0;

        for (int i = 0; i < (int) s.size(); i++) {
            char c = s[i];
            // 2. cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[c - 'a'];
            int x = cnt[0] - cnt[1];
            int y = cnt[1] - cnt[2];
            long long k = f(x, y);

            auto it = pos.find(k);
            if (it != pos.end()) {
                res = max(res, i - it->second);
            } else {
                pos[k] = i;
            }
        }
        return res;
    }
};
}

// 解法 2 · 哈希表, 前缀和
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/longest-balanced-substring-ii.cpp
namespace method2 {
// Time:  O(n)
// Space: O(n)

// hash table, prefix sum
class Solution {
private:
    template <typename T>
    struct PairHash {
        size_t operator()(const pair<T, T>& p) const {
            size_t seed = 0;
            seed ^= std::hash<T>{}(p.first)  + 0x9e3779b9 + (seed<<6) + (seed>>2);
            seed ^= std::hash<T>{}(p.second) + 0x9e3779b9 + (seed<<6) + (seed>>2);
            return seed;
        }
    };

public:
    int longestBalanced(string s) {
        const auto& count1 = [&]() {
            int result = 0, cnt = 0;
            for (int i = 0; i < size(s); ++i) {
                ++cnt;
                if (i + 1 == size(s) || s[i + 1] != s[i]) {
                    // 1. result 是滚动维护的历史最大值。新候选 cnt 不能改进时保留原值。
                    result = max(result, cnt);
                    cnt = 0;
                }
            }
            return result;
        };

        const auto& count2 = [&](auto a, auto b) {
            int result = 0, cnt = 0;
            unordered_map<int, int> lookup = {{cnt, -1}};
            for (int i = 0; i < size(s); ++i) {
                if (s[i] == a) {
                    ++cnt;
                } else if (s[i] == b) {
                    --cnt;
                } else {
                    cnt = 0;
                    lookup = {{cnt, i}};
                    continue;
                }
                if (lookup.count(cnt)) {
                    // 2. result 是滚动维护的历史最大值。新候选 i - lookup[cnt] 不能改进时保留原值。
                    result = max(result, i - lookup[cnt]);
                } else {
                    lookup[cnt] = i;
                }
            }
            return result;
        };
    
        const auto& count3 = [&]() {
            int result = 0, a = 0, b = 0;
            unordered_map<pair<int, int>, int, PairHash<int>> lookup = {{{a, b}, -1}};
            for (int i = 0; i < size(s); ++i) {
                if (s[i] == 'a') {
                    ++a;
                } else if (s[i] == 'b') {
                    ++b;
                } else {
                    --a;
                    --b;
                }
                if (lookup.count({a, b})) {
                    // 3. result 是滚动维护的历史最大值。新候选 i - lookup[{a, b}] 不能改进时保留原值。
                    result = max(result, i - lookup[{a, b}]);
                } else {
                    lookup[{a, b}] = i;
                }
            }
            return result;
        };
        
        return max({count1(), 
                    count2('a', 'b'), count2('b', 'c'), count2('c', 'a'),
                    count3()});
    }
};
}

using Solution = method1::Solution;
