// LeetCode 990 · 等式方程的可满足性 / Satisfiability of Equality Equations · Medium
// 配套笔记  ../LT_0990_图与网格搜索_等式方程的可满足性.md
// 等式先合并再检查不等式：先只处理==关系，把必须相等的字母并为同组；第二遍检查每条!=是否落在同组。顺序交错处理可能在后续合并后漏掉冲突。
// 手算样例 1（参数列表 → 参考结果）  [["a==b","b!=a"]] → false
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #746
// https://leetcode.cn/problems/satisfiability-of-equality-equations/
// 题解实现、并查集
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0990.Satisfiability%20of%20Equality%20Equations/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/990.%20Satisfiability%20of%20Equality%20Equations
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 先合并等式，再核验不等式
// 若干形如 $a = b$ / $a \ne b$ 的方程，判断能否同时成立。相等具有传递性，应先全部合并。并查集处理所有 `==`，再检查每条 `!=` 的两端是否已在同一连通块；若是则矛盾。
// n 条等式，至多 26 个变量。并查集时间 O(n·α(26))，辅助 O(26)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0990.Satisfiability%20of%20Equality%20Equations/README.md
namespace method1 {
class Solution {
public:
    vector<int> p;

    bool equationsPossible(vector<string>& equations) {
        p.resize(26);
        for (int i = 0; i < 26; ++i) p[i] = i;
        for (auto& e : equations) {
            int a = e[0] - 'a', b = e[3] - 'a';
            if (e[1] == '=') p[find(a)] = find(b);
        }
        for (auto& e : equations) {
            int a = e[0] - 'a', b = e[3] - 'a';
            if (e[1] == '!' && find(a) == find(b)) return false;
        }
        return true;
    }

    int find(int x) {
        // 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
        if (p[x] != x) p[x] = find(p[x]);
        return p[x];
    }
};
}

// 解法 2 · 并查集
// 时间 O(nlog n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/990.%20Satisfiability%20of%20Equality%20Equations
namespace method2 {
class UnionFind {
 public:
  UnionFind(int n) : id(n) {
    iota(id.begin(), id.end(), 0);
  }

  void union_(int u, int v) {
    id[find(u)] = find(v);
  }

  int find(int u) {
    return id[u] == u ? u : id[u] = find(id[u]);
  }

 private:
  vector<int> id;
};

class Solution {
 public:
  bool equationsPossible(vector<string>& equations) {
    UnionFind uf(26);

    for (const string& e : equations)
      if (e[1] == '=') {
        const int x = e[0] - 'a';
        const int y = e[3] - 'a';
        uf.union_(x, y);
      }

    for (const string& e : equations)
      if (e[1] == '!') {
        const int x = e[0] - 'a';
        const int y = e[3] - 'a';
        if (uf.find(x) == uf.find(y))
          return false;
      }

    return true;
  }
};
}

// 解法 3 · 栈
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/satisfiability-of-equality-equations.cpp
namespace method3 {
class Solution {
public:
    bool equationsPossible(vector<string>& equations) {
        vector<vector<int>> graph(26);
        for (const auto& eqn : equations) {
            int x = eqn[0] - 'a';
            int y = eqn[3] - 'a';
            if (eqn[1] == '!') {
                if (x == y) {
                    return false;
                }
            } else {
                graph[x].emplace_back(y);
                graph[y].emplace_back(x);
            }
        }

        vector<int> color(26);
        for (int i = 0, c = 0; i < color.size(); ++i) {
            if (color[i]) {
                continue;
            }
            ++c;
            vector<int> stack = {c};
            while (!stack.empty()) {
                int node = stack.back(); stack.pop_back();
                for (const auto& nei : graph[node]) {
                    if (!color[nei]) {
                        color[nei] = c;
                        stack.emplace_back(nei);
                    }
                }
            }
        }

        for (const auto& eqn : equations) {
            if (eqn[1] != '!') {
                continue;
            }
            int x = eqn[0] - 'a';
            int y = eqn[3] - 'a';
            if (color[x] && color[x] == color[y]) {
                return false;
            }
        }
        return true; 
    }
};
}

using Solution = method1::Solution;
