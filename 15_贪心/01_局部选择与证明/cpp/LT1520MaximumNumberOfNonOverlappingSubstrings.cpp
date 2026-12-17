// LeetCode 1520 · 最多的不重叠子字符串 / Maximum Number of Non-Overlapping Substrings · Hard
// 配套笔记  ../LT_1520_贪心_最多的不重叠子字符串.md
// 手算样例 1（参数列表 → 参考结果）  ["adefaddaccc"] → ["e","f","ccc"]
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1197
// https://leetcode.cn/problems/maximum-number-of-non-overlapping-substrings/
// 贪心、DFS、二分查找、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1520.Maximum%20Number%20of%20Non-Overlapping%20Substrings/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/198/c/1520.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 要选出尽量多段互不重叠的子串，且每段必须覆盖其中每个字符在整个字符串里的全部出现。 $n≤ 10^5$，不能枚举全部子串再验证。 每个字符有确定的首次与末次出现。从某一左端出发，不断把区间扩大到内部字符的最右出现，得到一条不可再缩的合法段。所有这样的极小段构成区间图，按右端点贪心选取互不重叠者，即可同时达到数量最多且总长度最短。
// 时间复杂度 O(n／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 s 的长度，而 ／\Sigma／ 是字符集的大小。本题中 ／\Sigma／ = 26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1520.Maximum%20Number%20of%20Non-Overlapping%20Substrings/README.md
namespace method1 {
class Solution {
public:
    vector<string> maxNumOfSubstrings(string s) {
        int n = s.size();
        int first[26], last[26];
        memset(first, -1, sizeof(first));
        for (int i = 0; i < n; ++i) {
            int x = s[i] - 'a';
            if (first[x] == -1) {
                first[x] = i;
            }
            last[x] = i;
        }
        vector<pair<int, int>> segs;
        for (int x = 0; x < 26; ++x) {
            if (first[x] == -1) {
                continue;
            }
            int l = first[x], r = last[x];
            int i = l;
            for (; i <= r; ++i) {
                int y = s[i] - 'a';
                if (first[y] < l) {
                    break;
                }
                // r 是滚动维护的历史最大值。新候选 last[y] 不能改进时保留原值。
                r = max(r, last[y]);
            }
            if (i > r) {
                segs.emplace_back(l, r);
            }
        }
        sort(segs.begin(), segs.end(), [](const auto& a, const auto& b) {
            return a.second < b.second;
        });
        vector<string> ans;
        int end = -1;
        for (auto [l, r] : segs) {
            if (l > end) {
                ans.emplace_back(s.substr(l, r - l + 1));
                end = r;
            }
        }
        return ans;
    }
};
}

// 解法 2 · DFS、二分查找、排序
// 根据题目的第二个要求，如果子串包含字母 $a$，那么最左边的 $a$ 和最右边的 $a$ 一定要在子串中。把子串的下标区间记作 $A$。 如果子串中还有字母 $b$，那么同理，最左边的 $b$ 和最右边的 $b$ 也一定要在子串中。如果这些 $b$ 的下标在 $A$ 外面，我们就需要扩大 $A$ 的范围。 如果扩大后，又需要包含其他字母呢？ 为了方便分析，把上述问题用有向图建模： - 设最左边的 $a$ 和最右边的 $a$ 对应的下标区间为 $A$。 - 如果区间 $A$ 包含字母 $b$，那么连一条从 $a$ 到 $b$ 的有向边。预处理字母的下标列表，在列表中二分查找，可以判断区间是否包含某个字母。 - 为什么不是无向边？例如 $s=aba$，那么 $b$ 对应的区间并没有包含字母 $a$。 - 图中每个节点（字母）额外保存该字母在 $s$ 中的最左边的下标和最右边的下标。
// 时间复杂度：O(n+／\Sigma／^2log n)，其中 n 是 s 的长度，／\Sigma／=26 是字符集合的大小。 空间复杂度：O(n + ／\Sigma／^2)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/198/c/1520.md
namespace method2 {
class Solution {
public:
    vector<string> maxNumOfSubstrings(string s) {
        // 记录每种字母的出现位置
        vector<int> pos[26];
        for (int i = 0; i < s.size(); i++) {
            pos[s[i] - 'a'].push_back(i);
        }

        // 构建有向图
        vector<int> g[26];
        for (int i = 0; i < 26; i++) {
            if (pos[i].empty()) {
                continue;
            }
            int l = pos[i][0], r = pos[i].back();
            for (int j = 0; j < 26; j++) {
                if (j == i) {
                    continue;
                }
                auto& q = pos[j];
                // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                int k = ranges::lower_bound(q, l) - q.begin();
                // [l, r] 包含第 j 个小写字母
                if (k < q.size() && q[k] <= r) {
                    g[i].push_back(j);
                }
            }
        }

        // 遍历有向图
        bool vis[26];
        int l, r;
        auto dfs = [&](this auto&& dfs, int x) -> void {
            vis[x] = true;
            l = min(l, pos[x][0]); // 合并区间
            // 1. r 是滚动维护的历史最大值。新候选 pos[x].back() 不能改进时保留原值。
            r = max(r, pos[x].back());
            for (int y : g[x]) {
                if (!vis[y]) {
                    dfs(y);
                }
            }
        };

        vector<pair<int, int>> intervals;
        for (int i = 0; i < 26; i++) {
            if (pos[i].empty()) {
                continue;
            }
            // 如果要包含第 i 个小写字母，最终得到的区间是什么？
            ranges::fill(vis, false);
            l = INT_MAX;
            r = 0;
            dfs(i);
            intervals.emplace_back(l, r);
        }

        // 435. 无重叠区间
        // 直接计算所选子串
        vector<string> ans;
        // 2. 先使 intervals 有序，后面的二分才能根据中点判断整侧元素。
        ranges::sort(intervals, {}, &pair<int, int>::second);
        int pre_r = -1;
        for (auto& [l, r] : intervals) {
            if (l > pre_r) {
                ans.push_back(s.substr(l, r - l + 1));
                pre_r = r;
            }
        }
        return ans;
    }
};
}

// 解法 3 · 逐项维护状态
// 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-number-of-non-overlapping-substrings.cpp
namespace method3 {
// Time:  O(n)
// space: O(1)

class Solution {
public:
    vector<string> maxNumOfSubstrings(string s) {
        vector<int> first(26, numeric_limits<int>::max());
        vector<int> last(26, numeric_limits<int>::min());
        for (int i = 0; i < s.length(); ++i) {
            first[s[i] - 'a'] = min(first[s[i] - 'a'], i);
            last[s[i] - 'a'] = max(last[s[i] - 'a'], i);
        }
        vector<string> result(1);
        int right = numeric_limits<int>::max();
        for (int left = 0; left < s.length(); ++left) {
            if (left != first[s[left] - 'a']) {
                continue;
            }
            int new_right = findRightFromLeft(s, first, last, left);
            if (new_right == -1) {
                continue;
            }
            if (left > right) {
                result.emplace_back();     
            }
            right = new_right;
            result.back() = s.substr(left, right - left + 1);
        }
        return result;
    }

private:
    int findRightFromLeft(const string &s,
                          const vector<int>& first,
                          const vector<int>& last,
                          int left) {
        int right = last[s[left] - 'a'];
        for (auto i = left; i <= right; ++i) {
            if (first[s[i] - 'a'] < left) {
                return -1;
            }
            // right 是滚动维护的历史最大值。新候选 last[s[i] - 'a'] 不能改进时保留原值。
            right = max(right, last[s[i] - 'a']);
        }
        return right;
    }
};
}

using Solution = method1::Solution;
