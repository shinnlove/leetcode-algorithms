// LeetCode 1202 · 交换字符串中的元素 / Smallest String With Swaps · Medium
// 配套笔记  ../LT_1202_图与网格搜索_交换字符串中的元素.md
// 手算样例 1（参数列表 → 参考结果）  ["dcab",[[0,3],[1,2]]] → "bacd"
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1328
// https://leetcode.cn/problems/smallest-string-with-swaps/
// 并查集、DFS、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1202.Smallest%20String%20With%20Swaps/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/155/c/1202.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 并查集
// 若对每次交换都尝试所有排列， $n$ 与 $pairs$ 均可达 $10^5$，搜索空间过大。 交换关系具有传递性：可交换的下标构成若干连通分量，分量内字符可任意重排。字典序最小串即在每个分量内把字符按升序填回原下标。 并查集维护下标连通性后，按根收集字符并逆序排序，再按位置依次弹出最小字符写回。并查集给出分量，排序给出该分量的最优填充顺序。
// 时间复杂度 O(n log n + m α(m))，空间复杂度 O(n)。其中 n 和 m 分别为字符串的长度和索引对的数量，而 α 为阿克曼函数的反函数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1202.Smallest%20String%20With%20Swaps/README.md
namespace method1 {
class Solution {
public:
    string smallestStringWithSwaps(string s, vector<vector<int>>& pairs) {
        int n = s.size();
        int p[n];
        iota(p, p + n, 0);
        vector<char> d[n];
        function<int(int)> find = [&](int x) -> int {
            if (p[x] != x) {
                // 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x]);
            }
            return p[x];
        };
        for (auto e : pairs) {
            int a = e[0], b = e[1];
            p[find(a)] = find(b);
        }
        for (int i = 0; i < n; ++i) {
            d[find(i)].push_back(s[i]);
        }
        for (auto& e : d) {
            sort(e.rbegin(), e.rend());
        }
        for (int i = 0; i < n; ++i) {
            auto& e = d[find(i)];
            s[i] = e.back();
            e.pop_back();
        }
        return s;
    }
};
}

// 解法 2 · DFS、排序
// 把下标 $0$ 到 $|s|-1$ 当作节点，$pairs$ 当作边，创建一个无向图 $G$。节点 $v$ 的点权为 $s_v$。 定理：$G$ 的同一个连通块中的点权可以随意交换。 证明。
// 时间复杂度：O(m + nlog n)，其中 n 是 s 的长度，m 是 pairs 的长度。 空间复杂度：O(n + m)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/155/c/1202.md
namespace method2 {
class Solution {
public:
    string smallestStringWithSwaps(string s, vector<vector<int>>& pairs) {
        int n = s.size();
        vector<vector<int>> g(n);
        for (auto& p : pairs) {
            int x = p[0], y = p[1];
            g[x].push_back(y);
            g[y].push_back(x);
        }

        vector<int8_t> vis(n);
        vector<int> idx;

        auto dfs = [&](this auto&& dfs, int x) -> void {
            // 1. 记录已访问的位置 x。若其他路径也能到达这里，需要判断标记的有效期。
            vis[x] = true;
            idx.push_back(x); // 收集这个连通块的下标
            for (int y : g[x]) {
                if (!vis[y]) {
                    dfs(y);
                }
            }
        };

        for (int start = 0; start < n; start++) {
            if (vis[start]) {
                continue;
            }

            idx.clear();
            dfs(start);
            // 2. 直接重排 idx 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            ranges::sort(idx); // 下标从小到大排序

            string t;
            for (int i : idx) {
                t += s[i];
            }
            // 3. 直接重排 t 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            ranges::sort(t); // 字母从小到大排序

            // 小的字母填入小的下标，大的字母填入大的下标
            for (int i = 0; i < t.size(); i++) {
                s[idx[i]] = t[i];
            }
        }

        return s;
    }
};
}

// 解法 3 · 并查集、排序、哈希计数
// 时间 O(nlog^* n + sort(s))，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1202.%20Smallest%20String%20With%20Swaps
namespace method3 {
class UnionFind {
 public:
  UnionFind(int n) : id(n), rank(n) {
    iota(id.begin(), id.end(), 0);
  }

  void unionByRank(int u, int v) {
    const int i = find(u);
    const int j = find(v);
    if (i == j)
      return;
    if (rank[i] < rank[j]) {
      id[i] = j;
    } else if (rank[i] > rank[j]) {
      id[j] = i;
    } else {
      id[i] = j;
      ++rank[j];
    }
  }

  int find(int u) {
    return id[u] == u ? u : id[u] = find(id[u]);
  }

 private:
  vector<int> id;
  vector<int> rank;
};

class Solution {
 public:
  string smallestStringWithSwaps(string s, vector<vector<int>>& pairs) {
    string ans;
    UnionFind uf(s.length());
    // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
    unordered_map<int, priority_queue<char, vector<char>, greater<>>>
        indexToLetters;

    for (const vector<int>& pair : pairs) {
      const int a = pair[0];
      const int b = pair[1];
      uf.unionByRank(a, b);
    }

    for (int i = 0; i < s.length(); ++i)
      indexToLetters[uf.find(i)].push(s[i]);

    for (int i = 0; i < s.length(); ++i)
      ans += indexToLetters[uf.find(i)].top(), indexToLetters[uf.find(i)].pop();

    return ans;
  }
};
}

using Solution = method1::Solution;
