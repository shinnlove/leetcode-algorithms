// LeetCode 433 · 最小基因变化 / Minimum Genetic Mutation · Medium
// 配套笔记  ../LT_0433_图与网格搜索_最小基因变化.md
// 字符集缩为基因碱基，仍是变换图最短路。
// 手算样例 1（参数列表 → 参考结果）  ["AACCGGTT","AACCGGTA",["AACCGGTA"]] → 1
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #254
// https://leetcode.cn/problems/minimum-genetic-mutation/
// BFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0433.Minimum%20Genetic%20Mutation/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 一次突变只改一个字符且必须落在基因库中，求最少步数。这是无权图最短路，深度搜索得不到最小步数。 从起始基因 BFS，每步扫描库中尚未访问、恰好相差一位的串。第一次到达终点的深度即为答案；队列空则不可达。 库规模很小，按差一位建边即可，不必枚举四个字母的每一位替换。访问集合避免重复入队。 我们定义一个队列 `q`，用于存储当前基因序列以及变化的次数，定义一个集合 `vis`，用于存储已经访问过的基因序列。初始时，将起始基因序列 `start` 加入队列 `q`，并将其加入集合 `vis`。 然后，我们不断从队列 `q` 中取出一个基因序列，如果该基因序列等于目标基因序列，则返回当前的变化次数。否则，我们遍历基因库 `bank`，计算当前基因序列与基因库中的基因序列的差异值，如果差异值为 $1$，且基因库中的基因序列没有被访问过，则将其加入队列 `q`，并将其加入集合 `vis`。 如果队列 `q` 为空，说明无法完成基因变化，返回 $-1$。
// 时间复杂度 O(C × nm)，空间复杂度 O(nm)。其中 n 和 m 分别表示基因序列的长度和基因库的长度，而 C 表示基因序列的字符集大小，本题中 C = 4。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0433.Minimum%20Genetic%20Mutation/README.md
namespace method1 {
class Solution {
public:
    int minMutation(string startGene, string endGene, vector<string>& bank) {
        queue<pair<string, int>> q{{{startGene, 0}}};
        unordered_set<string> vis = {startGene};
        while (!q.empty()) {
            auto [gene, depth] = q.front();
            q.pop();
            if (gene == endGene) {
                return depth;
            }
            for (const string& next : bank) {
                int c = 2;
                for (int k = 0; k < 8 && c; ++k) {
                    c -= gene[k] != next[k];
                }
                if (c && !vis.contains(next)) {
                    vis.insert(next);
                    q.push({next, depth + 1});
                }
            }
        }
        return -1;
    }
};
}

// 解法 2 · 哈希表、队列
// 时间 O(n * b), n is the length of gene string, b is size of bank，辅助 O(b)
// 参考 https://github.com/zqfang/leetcode/blob/e9deacf0082492474a2576ac662e4a601e233f21/C%2B%2B/minimum-genetic-mutation.cpp
namespace method2 {
// Time:  O(n * b), n is the length of gene string, b is size of bank
// Space: O(b)

class Solution {
public:
    int minMutation(string start, string end, vector<string>& bank) {
        unordered_map<string, bool> lookup;
        for (const auto& b : bank) {
            lookup.emplace(b, false);
        }

        queue<pair<string, int>> q;
        q.emplace(start, 0);
        while (!q.empty()) {
            string cur;
            int level;
            tie(cur, level) = q.front(); q.pop();

            if (cur == end) {
                return level;
            }

            for (int i = 0; i < cur.size(); ++i) {
                auto cur_copy = cur;
                for (const auto& c : {'A', 'T', 'C', 'G'}) {
                    if (cur_copy[i] == c) {
                        continue;
                    }
                    cur_copy[i] = c;
                    if (lookup.count(cur_copy) && lookup[cur_copy] == false) {
                        q.emplace(cur_copy, level + 1);
                        lookup[cur_copy] = true;
                    }
                }
            }
        }

        return -1;
    }
};
}

using Solution = method1::Solution;
