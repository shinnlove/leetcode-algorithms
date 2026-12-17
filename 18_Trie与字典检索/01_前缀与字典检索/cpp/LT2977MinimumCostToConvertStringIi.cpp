// LeetCode 2977 · 转换字符串的最小成本 II / Minimum Cost to Convert String II · Hard
// 配套笔记  ../LT_2977_Trie与字典检索_转换字符串的最小成本_II.md
// 手算样例 1（参数列表 → 参考结果）  ["abcd","acbe",["a","b","c","c","e","d"],["b","c","b","e","b","e"],[2,5,5,1,2,20]] → 28
// 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
// 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #1832
// https://leetcode.cn/problems/minimum-cost-to-convert-string-ii/
// 字典树 + Floyd 算法 + 记忆化搜索、字典树 + Floyd 算法 + 动态规划、动态规划、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2977.Minimum%20Cost%20to%20Convert%20String%20II/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2977.%20Minimum%20Cost%20to%20Convert%20String%20II
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 字典树 + Floyd 算法 + 记忆化搜索
// 以 dfs(0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 改写对象变成整段子串，且 $source$、 $target$ 须同步替换。候选串不超过 $100$，先用字典树编号，再在编号点上 Floyd 得到任意替换代价。剩余问题是按位置切分：能匹配一对原串/目标串则付 $g[p][q]$，或单字符相等则免费前进。 $dfs(i)$ 记忆化从 $i$ 切到末尾的最小代价，两指针同步走字典树。串长 $1000$，状态线性，转移与匹配长度同阶。
// 时间复杂度 O(m^3 + n^2 + mn)，空间复杂度 O(m^2 + mn + n)。其中 m 和 n 分别是数组 original 和 source 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2977.Minimum%20Cost%20to%20Convert%20String%20II/README.md
namespace method1 {
class Node {
public:
    Node* children[26]{};
    int v = -1;
    Node() {
        fill(children, children + 26, nullptr);
    }
};

class Solution {
private:
    const long long inf = 1LL << 60;
    Node* root = new Node();
    int idx = 0;

    vector<vector<long long>> g;
    string s;
    string t;
    vector<long long> f;

public:
    long long minimumCost(string source, string target, vector<string>& original, vector<string>& changed, vector<int>& cost) {
        int m = cost.size();
        g = vector<vector<long long>>(m << 1, vector<long long>(m << 1, inf));
        s = source;
        t = target;

        for (int i = 0; i < g.size(); ++i) {
            g[i][i] = 0;
        }

        for (int i = 0; i < m; ++i) {
            int x = insert(original[i]);
            int y = insert(changed[i]);
            g[x][y] = min(g[x][y], static_cast<long long>(cost[i]));
        }

        for (int k = 0; k < idx; ++k) {
            for (int i = 0; i < idx; ++i) {
                if (g[i][k] >= inf) {
                    continue;
                }
                for (int j = 0; j < idx; ++j) {
                    g[i][j] = min(g[i][j], g[i][k] + g[k][j]);
                }
            }
        }

        f = vector<long long>(s.length(), -1);
        long long ans = dfs(0);
        return ans >= inf ? -1 : ans;
    }

private:
    int insert(const string& w) {
        Node* node = root;
        for (char c : w) {
            int i = c - 'a';
            if (node->children[i] == nullptr) {
                node->children[i] = new Node();
            }
            node = node->children[i];
        }
        if (node->v < 0) {
            node->v = idx++;
        }
        return node->v;
    }

    long long dfs(int i) {
        if (i >= s.length()) {
            return 0;
        }
        if (f[i] != -1) {
            return f[i];
        }
        long long res = (s[i] == t[i]) ? dfs(i + 1) : inf;
        Node* p = root;
        Node* q = root;
        for (int j = i; j < s.length(); ++j) {
            p = p->children[s[j] - 'a'];
            q = q->children[t[j] - 'a'];
            if (p == nullptr || q == nullptr) {
                break;
            }
            if (p->v < 0 || q->v < 0) {
                continue;
            }
            long long temp = g[p->v][q->v];
            if (temp < inf) {
                // res 是滚动维护的历史最小值。新候选 temp + dfs(j + 1) 不能改进时保留原值。
                res = min(res, temp + dfs(j + 1));
            }
        }
        return f[i] = res;
    }
};
}

// 解法 2 · 字典树 + Floyd 算法 + 动态规划
// 把 $source$ 整段换成 $target$ 的每一种切法是指数级的。串长可以到 $1000$，而当前字符相等时第一次递归总是落到下一位置，调用深度就是 $n$。从下标 $i$ 起的最小代价只依赖更靠后的后缀。候选串不超过 $100$，先用字典树编号，Floyd 得到任意一对的替换代价。令 $f[n]=0$，按 $i$ 从 $n-1$ 降到 $0$：字符相等则可以免费用 $f[i+1]$，同时沿字典树同步走，每对已经编号的子串再用 $f[j+1]+g[x][y]$ 更新。 $f[0]$ 仍不小于哨兵时返回 $-1$。
// 时间复杂度 O(m^3 + n^2 + mn)，空间复杂度 O(m^2 + mn + n)。其中 m 和 n 分别是数组 original 和 source 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2977.Minimum%20Cost%20to%20Convert%20String%20II/README.md
namespace method2 {
class Node {
public:
    Node* children[26]{};
    int v = -1;
    Node() {
        fill(children, children + 26, nullptr);
    }
};

class Solution {
private:
    const long long inf = 1LL << 60;
    Node* root = new Node();
    int idx = 0;

    vector<vector<long long>> g;

    int insert(const string& w) {
        Node* node = root;
        for (char c : w) {
            int i = c - 'a';
            if (node->children[i] == nullptr) {
                node->children[i] = new Node();
            }
            node = node->children[i];
        }
        if (node->v < 0) {
            node->v = idx++;
        }
        return node->v;
    }

public:
    long long minimumCost(string source, string target, vector<string>& original, vector<string>& changed, vector<int>& cost) {
        int m = cost.size();
        g = vector<vector<long long>>(m << 1, vector<long long>(m << 1, inf));
        for (int i = 0; i < (int) g.size(); ++i) {
            g[i][i] = 0;
        }
        for (int i = 0; i < m; ++i) {
            int x = insert(original[i]);
            int y = insert(changed[i]);
            g[x][y] = min(g[x][y], static_cast<long long>(cost[i]));
        }
        for (int k = 0; k < idx; ++k) {
            for (int i = 0; i < idx; ++i) {
                if (g[i][k] >= inf) {
                    continue;
                }
                for (int j = 0; j < idx; ++j) {
                    g[i][j] = min(g[i][j], g[i][k] + g[k][j]);
                }
            }
        }
        int n = source.size();
        vector<long long> f(n + 1, inf);
        f[n] = 0;
        for (int i = n - 1; i >= 0; --i) {
            long long res = source[i] == target[i] ? f[i + 1] : inf;
            Node* p = root;
            Node* q = root;
            for (int j = i; j < n; ++j) {
                p = p->children[source[j] - 'a'];
                q = q->children[target[j] - 'a'];
                if (p == nullptr || q == nullptr) {
                    break;
                }
                if (p->v < 0 || q->v < 0) {
                    continue;
                }
                long long w = g[p->v][q->v];
                if (w < inf) {
                    // res 是滚动维护的历史最小值。新候选 w + f[j + 1] 不能改进时保留原值。
                    res = min(res, w + f[j + 1]);
                }
            }
            f[i] = res;
        }
        return f[0] >= inf ? -1 : f[0];
    }
};
}

// 解法 3 · 动态规划、哈希集合
// 时间 O(／original／^3 + ／source／／original／)，空间 O(／original／^2 + ／source／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2977.%20Minimum%20Cost%20to%20Convert%20String%20II
namespace method3 {
class Solution {
 public:
  long long minimumCost(string source, string target, vector<string>& original,
                        vector<string>& changed, vector<int>& cost) {
    const unordered_set<int> subLengths = getSubLengths(original);
    const unordered_map<string, int> subToId = getSubToId(original, changed);
    const int subCount = subToId.size();
    // dist[u][v] := the minimum distance to change the substring with id u to
    // the substring with id v
    vector<vector<long>> dist(subCount, vector<long>(subCount, LONG_MAX));
    // dp[i] := the minimum cost to change the first i letters of `source` into
    // `target`, leaving the suffix untouched
    vector<long> dp(source.length() + 1, LONG_MAX);

    for (int i = 0; i < cost.size(); ++i) {
      const int u = subToId.at(original[i]);
      const int v = subToId.at(changed[i]);
      dist[u][v] = min(dist[u][v], static_cast<long>(cost[i]));
    }

    for (int k = 0; k < subCount; ++k)
      for (int i = 0; i < subCount; ++i)
        if (dist[i][k] < LONG_MAX)
          for (int j = 0; j < subCount; ++j)
            if (dist[k][j] < LONG_MAX)
              dist[i][j] = min(dist[i][j], dist[i][k] + dist[k][j]);

    dp[0] = 0;

    for (int i = 0; i < source.length(); ++i) {
      if (dp[i] == LONG_MAX)
        continue;
      if (target[i] == source[i])
        // 1. 写入 dp[i + 1] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
        dp[i + 1] = min(dp[i + 1], dp[i]);
      for (const int subLength : subLengths) {
        if (i + subLength > source.length())
          continue;
        const string subSource = source.substr(i, subLength);
        const string subTarget = target.substr(i, subLength);
        if (!subToId.contains(subSource) || !subToId.contains(subTarget))
          continue;
        const int u = subToId.at(subSource);
        const int v = subToId.at(subTarget);
        if (dist[u][v] < LONG_MAX)
          // 2. 写入 dp[i + subLength] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
          dp[i + subLength] = min(dp[i + subLength], dp[i] + dist[u][v]);
      }
    }

    return dp[source.length()] == LONG_MAX ? -1 : dp[source.length()];
  }

 private:
  unordered_map<string, int> getSubToId(const vector<string>& original,
                                        const vector<string>& changed) {
    unordered_map<string, int> subToId;
    for (const string& s : original)
      if (!subToId.contains(s))
        subToId[s] = subToId.size();
    for (const string& s : changed)
      if (!subToId.contains(s))
        subToId[s] = subToId.size();
    return subToId;
  }

  unordered_set<int> getSubLengths(const vector<string>& original) {
    unordered_set<int> subLengths;
    for (const string& s : original)
      subLengths.insert(s.length());
    return subLengths;
  }
};
}

using Solution = method1::Solution;
