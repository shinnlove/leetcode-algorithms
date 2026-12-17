// LeetCode 269 · 火星词典 / Alien Dictionary · Hard
// 配套笔记  ../LT_0269_图与网格搜索_火星词典.md
// 从相邻单词首个不同字符建边，还要检查非法前缀。
// 手算样例 1（参数列表 → 参考结果）  [["wrt","wrf","er","ett","rftt"]] → "wertf"
// 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
// 07_图与网格搜索 / 02_拓扑排序 · 全局 #228
// https://leetcode.cn/problems/alien-dictionary/
// 拓扑排序 + BFS、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0269.Alien%20Dictionary/README.md
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/alien-dictionary.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 拓扑排序 + BFS
// 字典序由相邻单词的第一处不同字母给出有向边。后一词是前一词前缀、或出现反向边，则无合法序。 对出现过的字母做拓扑排序：入度为 $0$ 的入队，排出顺序即为字母序；排出个数不足则有环。 用数组 $g$ 记录在火星字典中的字母先后关系， $g[i][j] = true$ 表示字母 $i + 'a'$ 在字母 $j + 'a'$ 的前面；用数组 $s$ 记录当前字典出现过的字母， $cnt$ 表示出现过的字母数。 出现矛盾的情况： - $g[i][j]$ = $g[j][i]$ = $true$； - 后一个单词是前一个单词的前缀； - 在拓扑排序后 $ans$ 的长度小于统计到的字母个数。 拓扑排序： - 统计所有出现的字母入度； - 将所有入度为 $0$ 的字母加入队列； - 当队列不空，出队并更新其他字母的入度，入度为 $0$ 则入队，同时出队时将当前字母加入 $ans$ 的结尾； - 得到的便是字母的拓扑序，也就是火星字典的字母顺序。
// 一个很简单的想法是遍历每一个单词，比较该单词和其后的所有单词，把所有的先后关系更新进数组 g，这样遍历时间复杂度为 O(n^3)；但是我们发现其实比较相邻的两个单词就可以了，比如 a < b < c 则比较 a < b 和 b < c， a 和 c 的关系便确定了。因此算法可以优化成比较相邻两个单词，时间复杂度为 O(n^2)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0269.Alien%20Dictionary/README.md
namespace method1 {
class Solution {
public:
    string alienOrder(vector<string>& words) {
        vector<vector<bool>> g(26, vector<bool>(26));
        vector<bool> s(26);
        int cnt = 0;
        int n = words.size();
        for (int i = 0; i < n - 1; ++i) {
            for (char c : words[i]) {
                if (cnt == 26) break;
                c -= 'a';
                if (!s[c]) {
                    ++cnt;
                    s[c] = true;
                }
            }
            int m = words[i].size();
            for (int j = 0; j < m; ++j) {
                if (j >= words[i + 1].size()) return "";
                char c1 = words[i][j], c2 = words[i + 1][j];
                if (c1 == c2) continue;
                if (g[c2 - 'a'][c1 - 'a']) return "";
                g[c1 - 'a'][c2 - 'a'] = true;
                break;
            }
        }
        for (char c : words[n - 1]) {
            if (cnt == 26) break;
            c -= 'a';
            if (!s[c]) {
                ++cnt;
                s[c] = true;
            }
        }
        vector<int> indegree(26);
        for (int i = 0; i < 26; ++i)
            for (int j = 0; j < 26; ++j)
                if (i != j && s[i] && s[j] && g[i][j])
                    ++indegree[j];
        queue<int> q;
        for (int i = 0; i < 26; ++i)
            if (s[i] && indegree[i] == 0)
                q.push(i);
        string ans = "";
        while (!q.empty()) {
            int t = q.front();
            ans += (t + 'a');
            q.pop();
            for (int i = 0; i < 26; ++i)
                if (i != t && s[i] && g[t][i])
                    // 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                    if (--indegree[i] == 0)
                        q.push(i);
        }
        return ans.size() < cnt ? "" : ans;
    }
};
}

// 解法 2 · 哈希集合
// ；时间 O(26 + n)，空间 O(26 + n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/alien-dictionary.cpp
namespace method2 {
class Solution {
public:
    string alienOrder(vector<string>& words) {
        // Find ancestors of each node by DFS.
        unordered_set<char> nodes;
        unordered_map<char, vector<char>> ancestors;
        for (int i = 0; i < words.size(); ++i) {
            for (const auto& c : words[i]) {
                nodes.emplace(c);
            }
            // 边界自测  令 i 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
            if (i > 0) {
                findEdges(words[i - 1], words[i], &ancestors);
            }
        }

        // Output topological order by DFS.
        string result;
        unordered_map<char, char> visited;
        for (const auto& node : nodes) {
            if (topSortDFS(node, node, &ancestors, &visited, &result)) {
                return "";
            }
        }
        
        return result;
    }

private:
    // Construct the graph.
    void findEdges(const string &word1, const string &word2,
                   unordered_map<char, vector<char>> *ancestors) {
        const int len = min(word1.length(), word2.length());
        for (int i = 0; i < len; ++i) {
            if (word1[i] != word2[i]) {
                (*ancestors)[word2[i]].emplace_back(word1[i]);
                break;
            }
        }
    }

    // Topological sort, return whether there is a cycle.
    bool topSortDFS(const char& root,
                    const char& node,
                    unordered_map<char, vector<char>> *ancestors,
                    unordered_map<char, char> *visited,
                    string *result) {
        if (visited->emplace(make_pair(node, root)).second) {
            for (auto& ancestor: (*ancestors)[node]) {
                if (topSortDFS(root, ancestor, ancestors, visited, result)) {
                    return true;
                }
            }
            result->push_back(node);
        } else if ((*visited)[node] == root) {
            // Visited from the same root in the DFS path.
            // So it is cyclic.
            return true;
        }
        return false;
    } 
};
}

// 解法 3 · 广度优先搜索、哈希集合
// 时间 O(26 + n)，空间 O(26 + n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/269.%20Alien%20Dictionary
namespace method3 {
class Solution {
 public:
  string alienOrder(vector<string>& words) {
    unordered_map<char, unordered_set<char>> graph;
    vector<int> inDegrees(26);
    buildGraph(graph, words, inDegrees);
    return topology(graph, inDegrees);
  }

 private:
  void buildGraph(unordered_map<char, unordered_set<char>>& graph,
                  const vector<string>& words, vector<int>& inDegrees) {
    // Create a node for each character in each word.
    for (const string& word : words)
      for (const char c : word)
        if (!graph.contains(c))
          graph[c] = unordered_set<char>();

    for (int i = 1; i < words.size(); ++i) {
      const string& first = words[i - 1];
      const string& second = words[i];
      const int length = min(first.length(), second.length());
      for (int j = 0; j < length; ++j) {
        const char u = first[j];
        const char v = second[j];
        if (u != v) {
          if (!graph[u].contains(v)) {
            graph[u].insert(v);
            ++inDegrees[v - 'a'];
          }
          break;  // The order of characters after this are meaningless.
        }
        // e.g. first = "ab", second = "a" -> invalid
        if (j == length - 1 && first.length() > second.length()) {
          graph.clear();
          return;
        }
      }
    }
  }

  string topology(unordered_map<char, unordered_set<char>>& graph,
                  vector<int>& inDegrees) {
    string s;
    queue<char> q;

    for (const auto& [c, _] : graph)
      if (inDegrees[c - 'a'] == 0)
        q.push(c);

    while (!q.empty()) {
      const char u = q.front();
      q.pop();
      // 本轮对 s 的贡献是 u。手推时保留累加前后的两个值，检查是否多算了一次。
      s += u;
      for (const char v : graph[u])
        if (--inDegrees[v - 'a'] == 0)
          q.push(v);
    }

    // e.g. words = ["z", "x", "y", "x"]
    return s.length() == graph.size() ? s : "";
  }
};
}

using Solution = method1::Solution;
