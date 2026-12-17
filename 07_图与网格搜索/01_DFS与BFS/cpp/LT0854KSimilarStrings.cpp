// LeetCode 854 · 相似度为 K 的字符串 / K-Similar Strings · Hard
// 配套笔记  ../LT_0854_图与网格搜索_相似度为_K_的字符串.md
// 手算样例 1（参数列表 → 参考结果）  ["ab","ba"] → 1
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #1403
// https://leetcode.cn/problems/k-similar-strings/
// BFS、A\* 算法（进阶）
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0854.K-Similar%20Strings/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 每次交换 $s1$ 中两个字符，使之变成 $s2$，求最少次数。二者为异位词且长度 $≤ 20$，字母种类很少，应把整串当状态做 BFS。 扩展时只交换「当前第一处不匹配」与后面某个能补上该位的字符，避免无用交换。层数即最少交换次数。
// 有 n 个字符，最多 n! 种排列。BFS/A* 每状态尝试 O(n²) 次交换；计入复制与优先队列的保守上界 O(n!·n³·log(n!+1))，存储 O(n!·n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0854.K-Similar%20Strings/README.md
namespace method1 {
class Solution {
public:
    int kSimilarity(string s1, string s2) {
        queue<string> q{{s1}};
        unordered_set<string> vis{{s1}};
        int ans = 0;
        while (1) {
            // 1. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for (int i = q.size(); i; --i) {
                auto s = q.front();
                q.pop();
                if (s == s2) {
                    return ans;
                }
                for (auto& nxt : next(s, s2)) {
                    if (!vis.count(nxt)) {
                        vis.insert(nxt);
                        q.push(nxt);
                    }
                }
            }
            ++ans;
        }
    }

    vector<string> next(string& s, string& s2) {
        int i = 0, n = s.size();
        for (; s[i] == s2[i]; ++i) {}
        vector<string> res;
        // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
        for (int j = i + 1; j < n; ++j) {
            if (s[j] == s2[i] && s[j] != s2[j]) {
                swap(s[i], s[j]);
                res.push_back(s);
                swap(s[i], s[j]);
            }
        }
        return res;
    }
};
}

// 解法 2 · A\* 算法（进阶）
// 普通 BFS 按层扩展，未匹配位数的一半是可采纳启发：一次交换最多修正两位。用 $dist+h$ 优先出队。 邻居生成与方法一相同，松弛条件仍是边权 $1$。启发不会高估，最优性保持，错位较少的串会更早出队。
// 有 n 个字符，最多 n! 种排列。BFS/A* 每状态尝试 O(n²) 次交换；计入复制与优先队列的保守上界 O(n!·n³·log(n!+1))，存储 O(n!·n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0854.K-Similar%20Strings/README.md
namespace method2 {
using pis = pair<int, string>;

class Solution {
public:
    int kSimilarity(string s1, string s2) {
        // 1. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<pis, vector<pis>, greater<pis>> q;
        q.push({f(s1, s2), s1});
        unordered_map<string, int> dist;
        dist[s1] = 0;
        while (1) {
            auto [_, s] = q.top();
            q.pop();
            if (s == s2) {
                return dist[s];
            }
            for (auto& nxt : next(s, s2)) {
                if (!dist.count(nxt) || dist[nxt] > dist[s] + 1) {
                    dist[nxt] = dist[s] + 1;
                    q.push({dist[nxt] + f(nxt, s2), nxt});
                }
            }
        }
    }

    int f(string& s, string& s2) {
        int cnt = 0;
        for (int i = 0; i < s.size(); ++i) {
            cnt += s[i] != s2[i];
        }
        return (cnt + 1) >> 1;
    }

    vector<string> next(string& s, string& s2) {
        int i = 0, n = s.size();
        for (; s[i] == s2[i]; ++i) {}
        vector<string> res;
        // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
        for (int j = i + 1; j < n; ++j) {
            if (s[j] == s2[i] && s[j] != s2[j]) {
                swap(s[i], s[j]);
                res.push_back(s);
                swap(s[i], s[j]);
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;
