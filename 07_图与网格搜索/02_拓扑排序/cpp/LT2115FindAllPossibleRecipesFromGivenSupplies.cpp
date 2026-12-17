// LeetCode 2115 · 从给定原材料中找到所有可以做出的菜 / Find All Possible Recipes from Given Supplies · Medium
// 配套笔记  ../LT_2115_图与网格搜索_从给定原材料中找到所有可以做出的菜.md
// 手算样例 1（参数列表 → 参考结果）  [["bread"],[["yeast","flour"]],["yeast","flour","corn"]] → ["bread"]
// 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
// 07_图与网格搜索 / 02_拓扑排序 · 全局 #626
// https://leetcode.cn/problems/find-all-possible-recipes-from-given-supplies/
// 拓扑排序、BFS、哈希计数、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2115.Find%20All%20Possible%20Recipes%20from%20Given%20Supplies/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2115.%20Find%20All%20Possible%20Recipes%20from%20Given%20Supplies
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 拓扑排序
// 一道菜能否做成取决于其原料是否都能从初始供应或已做成的菜中获得，依赖关系构成有向图。若对每道菜反复检查原料，可能因相互等待而重复扫描，也难以处理链式解锁。 将原料指向依赖它的菜，入度为该菜所需原料种数。初始供应相当于入度为零的起点，拓扑序中入度降为零的菜即可做成，并可作为新的供应继续解锁。 为此建图后把 $supplies$ 当作队列做拓扑排序，入度归零的菜加入答案。
// V 个配方及原料，E 个依赖。记录邻接表和入度，拓扑推进时间、辅助空间均 O(V+E)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2115.Find%20All%20Possible%20Recipes%20from%20Given%20Supplies/README.md
namespace method1 {
class Solution {
public:
    vector<string> findAllRecipes(vector<string>& recipes, vector<vector<string>>& ingredients, vector<string>& supplies) {
        unordered_map<string, vector<string>> g;
        unordered_map<string, int> indeg;
        for (int i = 0; i < recipes.size(); ++i) {
            for (auto& v : ingredients[i]) {
                g[v].push_back(recipes[i]);
            }
            indeg[recipes[i]] = ingredients[i].size();
        }
        queue<string> q;
        for (auto& s : supplies) {
            q.push(s);
        }
        vector<string> ans;
        while (!q.empty()) {
            for (int n = q.size(); n; --n) {
                auto i = q.front();
                q.pop();
                for (auto j : g[i]) {
                    // 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                    if (--indeg[j] == 0) {
                        ans.push_back(j);
                        q.push(j);
                    }
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · BFS、哈希计数、哈希集合
// 时间 O(／V／ + ／E／)，空间 O(／V／ + ／E／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2115.%20Find%20All%20Possible%20Recipes%20from%20Given%20Supplies
namespace method2 {
class Solution {
 public:
  vector<string> findAllRecipes(vector<string>& recipes,
                                vector<vector<string>>& ingredients,
                                vector<string>& supplies) {
    vector<string> ans;
    unordered_set<string> suppliesSet(supplies.begin(), supplies.end());
    unordered_map<string, vector<string>> graph;
    unordered_map<string, int> inDegrees;
    queue<string> q;

    // Build the graph.
    for (int i = 0; i < recipes.size(); ++i)
      for (const string& ingredient : ingredients[i])
        if (!suppliesSet.contains(ingredient)) {
          graph[ingredient].push_back(recipes[i]);
          ++inDegrees[recipes[i]];
        }

    // Perform topological sorting.
    for (const string& recipe : recipes)
      if (!inDegrees.contains(recipe))
        q.push(recipe);

    while (!q.empty()) {
      const string u = q.front();
      q.pop();
      ans.push_back(u);
      if (!graph.contains(u))
        continue;
      for (const string& v : graph[u])
        if (--inDegrees[v] == 0)
          q.push(v);
    }

    return ans;
  }
};
}

// 解法 3 · 哈希计数、哈希集合
// 时间 O(／E／)，空间 O(／E／)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-all-possible-recipes-from-given-supplies.cpp
namespace method3 {
// Time:  O(|E|)
// Space: O(|E|)

class Solution {
public:
    vector<string> findAllRecipes(vector<string>& recipes, vector<vector<string>>& ingredients, vector<string>& supplies) {
        unordered_map<string, int> indegree;
        unordered_map<string, vector<string>> adj;
        for (int i = 0; i < size(recipes); ++i) {
            indegree[recipes[i]] = size(ingredients[i]);
            for (const auto& ing : ingredients[i]) {
                adj[ing].emplace_back(recipes[i]);
            }
        }
        vector<string> result;
        unordered_set<string> recipes_set(cbegin(recipes), cend(recipes));
        vector<string> q = supplies;
        while (!empty(q)) { 
            vector<string> new_q;
            for (const auto& u : q) {
                if (recipes_set.count(u)) {
                    result.emplace_back(u);
                }
                for (const auto& v : adj[u]) {
                    // 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                    if (!--indegree[v]) {
                        new_q.emplace_back(v);
                    }
                }
            }
            q = move(new_q);
        }
        return result ;
    }
};
}

using Solution = method1::Solution;
