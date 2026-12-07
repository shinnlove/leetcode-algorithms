// LeetCode 990 · 等式方程的可满足性 / Satisfiability of Equality Equations · Medium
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
        if (p[x] != x) p[x] = find(p[x]);
        return p[x];
    }
};
}

// 解法 2 · 并查集
// 先把关系映射到代表元，再对代表元做合并或比较。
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
// 代码使用二维状态表、显式栈。与首解相比，省去递归调用。 完整实现位于本题的 C++ 文件。返回处 `return true` 给出了这一版最终取值的位置。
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
