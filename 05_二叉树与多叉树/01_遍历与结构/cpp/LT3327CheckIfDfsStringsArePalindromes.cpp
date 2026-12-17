// LeetCode 3327 · 判断 DFS 字符串是否是回文串 / Check if DFS Strings Are Palindromes · Hard
// 配套笔记  ../LT_3327_二叉树与多叉树_判断_DFS_字符串是否是回文串.md
// 手算样例 1（参数列表 → 参考结果）  [[-1,0,0,1,1,2],"aababa"] → [true,true,false,true,true,true]
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1870
// https://leetcode.cn/problems/check-if-dfs-strings-are-palindromes/
// DFS + 字符串哈希、显式栈 + 字符串哈希、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3327.Check%20if%20DFS%20Strings%20Are%20Palindromes/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3327.%20Check%20if%20DFS%20Strings%20Are%20Palindromes
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS + 字符串哈希
// 以 dfs(j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 每个子树的 $dfsStr$ 是一段连续区间，需判断其是否回文。 $n ≤ 10^5$，不能对每个节点再扫描一遍字符串。 一次 DFS 按遍历顺序写出整棵树的 $dfsStr$，并记下每个节点对应的 $[l, r]$。 对正串与反串分别建哈希后， $O(1)$ 比较区间前半与反串对应前半是否相等，即可判断回文。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3327.Check%20if%20DFS%20Strings%20Are%20Palindromes/README.md
namespace method1 {
class Hashing {
private:
    vector<long long> p;
    vector<long long> h;
    long long mod;

public:
    Hashing(string word, long long base, int mod) {
        int n = word.size();
        p.resize(n + 1);
        h.resize(n + 1);
        p[0] = 1;
        this->mod = mod;
        for (int i = 1; i <= n; i++) {
            p[i] = (p[i - 1] * base) % mod;
            h[i] = (h[i - 1] * base + word[i - 1] - 'a') % mod;
        }
    }

    long long query(int l, int r) {
        return (h[r] - h[l - 1] * p[r - l + 1] % mod + mod) % mod;
    }
};

class Solution {
public:
    vector<bool> findAnswer(vector<int>& parent, string s) {
        int n = s.size();
        vector<int> g[n];
        for (int i = 1; i < n; ++i) {
            g[parent[i]].push_back(i);
        }
        string dfsStr;
        vector<pair<int, int>> pos(n);
        auto dfs = [&](this auto&& dfs, int i) -> void {
            int l = dfsStr.size() + 1;
            for (int j : g[i]) {
                dfs(j);
            }
            dfsStr.push_back(s[i]);
            int r = dfsStr.size();
            pos[i] = {l, r};
        };
        dfs(0);

        const int base = 13331;
        const int mod = 998244353;
        Hashing h1(dfsStr, base, mod);
        reverse(dfsStr.begin(), dfsStr.end());
        Hashing h2(dfsStr, base, mod);
        vector<bool> ans(n);
        for (int i = 0; i < n; ++i) {
            auto [l, r] = pos[i];
            int k = r - l + 1;
            long long v1 = h1.query(l, l + k / 2 - 1);
            long long v2 = h2.query(n - r + 1, n - r + 1 + k / 2 - 1);
            ans[i] = v1 == v2;
        }
        return ans;
    }
};
}

// 解法 2 · 显式栈 + 字符串哈希
// 每个子树的 $dfsStr$ 是一段连续区间，要判断它是不是回文。 $n ≤ 10^5$，对每个节点再扫一遍字符串是 $O(n^2)$；从根递归写下遍历序，链上的调用深度就是 $n$，会超出递归栈。 后序离开节点时才把自己的字符接到串尾，所以一个节点的区间正好盖住它先写完的所有子孙。孩子必须按邻接表原来的顺序处理，区间的左右端点才和递归遍历一致。 显式栈按 $(\text{节点}, \text{状态})$ 做后序。进入时先压出栈标记，再逆序压孩子，这样孩子仍从左到右弹出。离开时记下 $[l, r]$。正串和反串各建一次哈希， $O(1)$ 比较区间前半与反串对应前半。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3327.Check%20if%20DFS%20Strings%20Are%20Palindromes/README.md
namespace method2 {
class Hashing {
private:
    vector<long long> p;
    vector<long long> h;
    long long mod;

public:
    Hashing(string word, long long base, int mod) {
        int n = word.size();
        p.resize(n + 1);
        h.resize(n + 1);
        p[0] = 1;
        this->mod = mod;
        for (int i = 1; i <= n; i++) {
            p[i] = (p[i - 1] * base) % mod;
            h[i] = (h[i - 1] * base + word[i - 1] - 'a') % mod;
        }
    }

    long long query(int l, int r) {
        return (h[r] - h[l - 1] * p[r - l + 1] % mod + mod) % mod;
    }
};

class Solution {
public:
    vector<bool> findAnswer(vector<int>& parent, string s) {
        int n = s.size();
        vector<vector<int>> g(n);
        for (int i = 1; i < n; ++i) {
            g[parent[i]].push_back(i);
        }
        string dfsStr;
        vector<pair<int, int>> pos(n);
        vector<array<int, 2>> stk{{0, 0}};
        while (!stk.empty()) {
            auto [i, state] = stk.back();
            stk.pop_back();
            if (state == 0) {
                pos[i].first = (int) dfsStr.size() + 1;
                stk.push_back({i, 1});
                for (int t = (int) g[i].size() - 1; t >= 0; --t) {
                    stk.push_back({g[i][t], 0});
                }
            } else {
                dfsStr.push_back(s[i]);
                pos[i].second = (int) dfsStr.size();
            }
        }

        const int base = 13331;
        const int mod = 998244353;
        Hashing h1(dfsStr, base, mod);
        reverse(dfsStr.begin(), dfsStr.end());
        Hashing h2(dfsStr, base, mod);
        vector<bool> ans(n);
        for (int i = 0; i < n; ++i) {
            auto [l, r] = pos[i];
            int k = r - l + 1;
            long long v1 = h1.query(l, l + k / 2 - 1);
            long long v2 = h2.query(n - r + 1, n - r + 1 + k / 2 - 1);
            ans[i] = v1 == v2;
        }
        return ans;
    }
};
}

// 解法 3 · DFS与位运算
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3327.%20Check%20if%20DFS%20Strings%20Are%20Palindromes
namespace method3 {
class Solution {
 public:
  vector<bool> findAnswer(vector<int>& parent, string s) {
    const int n = parent.size();
    vector<bool> ans(n);
    vector<vector<int>> tree(n);
    vector<int> start(n);  // start[i] := the start index of `dfsStr` of node i
    vector<int> end(n);    // end[i] := the end index of `dfsStr` of node i
    string dfsStr;

    for (int i = 1; i < n; ++i)
      tree[parent[i]].push_back(i);

    dfs(tree, 0, /*index=*/0, s, start, end, dfsStr);
    const string t = join('@' + dfsStr + '$', /*delimiter=*/'#');
    const vector<int> p = manacher(t);

    for (int i = 0; i < n; ++i)
      ans[i] = isPalindrome(start[i], end[i], p);

    return ans;
  }

 private:
  // Returns the start index of the "DFS string" of u's next node.
  int dfs(const vector<vector<int>>& tree, int u, int index, const string& s,
          vector<int>& start, vector<int>& end, string& dfsStr) {
    start[u] = index;
    for (const int v : tree[u])
      index = dfs(tree, v, index, s, start, end, dfsStr);
    end[u] = index;
    dfsStr += s[u];
    return index + 1;
  }

  // Returns an array `p` s.t. `p[i]` is the length of the longest palindrome
  // centered at `t[i]`, where `t` is a string with delimiters and sentinels.
  vector<int> manacher(const string& t) {
    vector<int> p(t.length());
    int center = 0;
    for (int i = 1; i < t.length() - 1; ++i) {
      const int rightBoundary = center + p[center];
      const int mirrorIndex = center - (i - center);
      // 边界自测  令 rightBoundary 恰好等于 i，不会进入这一分支。若改变比较符号，最小反例是什么？
      if (rightBoundary > i)
        p[i] = min(rightBoundary - i, p[mirrorIndex]);
      // Try to expand the palindrome centered at i.
      while (t[i + 1 + p[i]] == t[i - 1 - p[i]])
        ++p[i];
      // If a palindrome centered at i expands past `rightBoundary`, adjust
      // the center based on the expanded palindrome.
      if (i + p[i] > rightBoundary)
        center = i;
    }
    return p;
  }

  // Returns true if `dfsStr[s..e]` is a palindrome by using the precomputed
  // array `p` from the Manacher's algorithm.
  //
  // The precomputed array `p` is based on the string `t` with delimiters and
  // sentinels. Let `t = '#'.join('@' + dfsStr + '$')`. Then, the center of
  // `dfsStr` maps to `t[s + e + 2]` since `dfsStr[s]` maps to `t[2 * s + 2]`
  // and `dfsStr[e]` maps to `t[2 * e + 2]`. So, the center of `dfsStr` is
  // `t[(2 * s + 2 + 2 * e + 2) / 2] = t[s + e + 2]`.
  bool isPalindrome(int s, int e, const vector<int>& p) {
    const int length = e - s + 1;
    const int center = s + e + 2;
    return p[center] >= length;
  }

  string join(const string& s, char delimiter) {
    string joined;
    for (int i = 0; i < s.length() - 1; ++i) {
      joined += s[i];
      joined += delimiter;
    }
    joined += s.back();
    return joined;
  }
};
}

using Solution = method1::Solution;
