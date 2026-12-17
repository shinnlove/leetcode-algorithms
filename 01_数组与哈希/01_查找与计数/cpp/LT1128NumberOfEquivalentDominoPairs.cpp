// LeetCode 1128 · 等价多米诺骨牌对的数量 / Number of Equivalent Domino Pairs · Easy
// 配套笔记  ../LT_1128_数组与哈希_等价多米诺骨牌对的数量.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,1],[3,4],[5,6]]] → 1
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #933
// https://leetcode.cn/problems/number-of-equivalent-domino-pairs/
// 计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1128.Number%20of%20Equivalent%20Domino%20Pairs/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数
// 等价对把 $[a,b]$ 与 $[b,a]$ 视为同一。若对每张牌扫描此前全部牌，时间为平方级。将较小数字放十位、较大放个位，得到 $0$ 到 $99$ 的键，遍历时答案累加该键已出现次数再入表，每张牌只与已见过的等价牌配对一次。 我们可以将每个多米诺骨牌的两个数字按照大小顺序拼接成一个两位数，这样就可以将等价的多米诺骨牌拼接成相同的两位数。例如，`[1, 2]` 和 `[2, 1]` 拼接成的两位数都是 `12`，`[3, 4]` 和 `[4, 3]` 拼接成的两位数都是 `34`。 然后我们遍历所有的多米诺骨牌，用一个哈希表或者一个长度为 $100$ 的数组 $cnt$ 记录每个两位数出现的次数。对于每个多米诺骨牌，我们拼接成的两位数为 $x$，那么答案就会增加 $cnt[x]$，接着我们将 $cnt[x]$ 的值加 $1$。继续遍历下一个多米诺骨牌，就可以统计出所有等价的多米诺骨牌对的数量。
// 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 是多米诺骨牌的数量，而 C 是多米诺骨牌中拼接成的两位数的最大数量，即 100。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1128.Number%20of%20Equivalent%20Domino%20Pairs/README.md
namespace method1 {
class Solution {
public:
    int numEquivDominoPairs(vector<vector<int>>& dominoes) {
        int cnt[100]{};
        int ans = 0;
        for (auto& e : dominoes) {
            int x = e[0] < e[1] ? e[0] * 10 + e[1] : e[1] * 10 + e[0];
            // 本轮对 ans 的贡献是 cnt[x]++。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += cnt[x]++;
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-equivalent-domino-pairs.cpp
namespace method2 {
// Time:  O(n)
// Space: O(n)

class Solution {
public:
    template <typename T>
    struct PairHash {
        size_t operator()(const pair<T, T>& p) const {
            size_t seed = 0;
            seed ^= std::hash<T>{}(p.first)  + 0x9e3779b9 + (seed<<6) + (seed>>2);
            seed ^= std::hash<T>{}(p.second) + 0x9e3779b9 + (seed<<6) + (seed>>2);
            return seed;
        }
    };

    int numEquivDominoPairs(vector<vector<int>>& dominoes) {
        unordered_map<pair<int, int>, int, PairHash<int>> count;
        for (const auto& domino : dominoes) {
            ++count[make_pair(*min_element(domino.cbegin(), domino.cend()),
                              *max_element(domino.cbegin(), domino.cend()))];
        }
        int result = 0;
        for (const auto& [k, v] : count) {
            result += v * (v - 1) / 2;
        }
        return result;
    }
};
}

using Solution = method1::Solution;
