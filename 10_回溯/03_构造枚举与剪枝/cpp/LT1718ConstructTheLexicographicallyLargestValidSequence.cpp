// LeetCode 1718 · 构建字典序最大的可行序列 / Construct the Lexicographically Largest Valid Sequence · Medium
// 配套笔记  ../LT_1718_回溯_构建字典序最大的可行序列.md
// 按降序试填与回溯：在最左空位优先放更大的数i，同时预留距离i的第二个位置；1只放一次。首次完整解就是字典序最大解，失败时成对撤销。
// 手算样例 1（参数列表 → 参考结果）  [3] → [3,1,2,3,2]
// 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
// 10_回溯 / 03_构造枚举与剪枝 · 全局 #857
// https://leetcode.cn/problems/construct-the-lexicographically-largest-valid-sequence/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1718.Construct%20the%20Lexicographically%20Largest%20Valid%20Sequence/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 以 dfs(1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 长度为 $2n-1$ 的序列中， $1$ 出现一次， $2..n$ 各出现两次且间距恰为该数。 $n$ 较小，可回溯搜索。 字典序最大要求优先放置较大的数。从左到右填空位，对每个空位从 $n$ 试到 $2$，再试 $1$。 $path$ 记录已填值， $cnt$ 记录剩余次数。数 $i$ 占用 $u$ 与 $u+i$；一旦填满 $2n-1$ 个位置即得到题目保证存在的解。
// 回溯按降序尝试 n 个数。保守上界 O(n!·n²)，路径、位置表 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1718.Construct%20the%20Lexicographically%20Largest%20Valid%20Sequence/README.md
namespace method1 {
class Solution {
public:
    int n;
    vector<int> cnt, path;

    vector<int> constructDistancedSequence(int _n) {
        n = _n;
        cnt.resize(n * 2, 2);
        path.resize(n * 2);
        cnt[1] = 1;
        dfs(1);
        vector<int> ans;
        for (int i = 1; i < n * 2; ++i) ans.push_back(path[i]);
        return ans;
    }

    bool dfs(int u) {
        if (u == n * 2) return 1;
        if (path[u]) return dfs(u + 1);
        for (int i = n; i > 1; --i) {
            if (cnt[i] && u + i < n * 2 && !path[u + i]) {
                path[u] = path[u + i] = i;
                cnt[i] = 0;
                if (dfs(u + 1)) return 1;
                cnt[i] = 2;
                path[u] = path[u + i] = 0;
            }
        }
        if (cnt[1]) {
            path[u] = 1;
            cnt[1] = 0;
            if (dfs(u + 1)) return 1;
            cnt[1] = 1;
            path[u] = 0;
        }
        return 0;
    }
};
}

// 解法 2 · 深度优先搜索、位运算
// 以 dfs(n, 0, 0, ans) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 时间 O(2^n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1718.%20Construct%20the%20Lexicographically%20Largest%20Valid%20Sequence
namespace method2 {
class Solution {
 public:
  vector<int> constructDistancedSequence(int n) {
    vector<int> ans(2 * n - 1);
    dfs(n, 0, 0, ans);
    return ans;
  }

 private:
  bool dfs(int n, int i, int mask, vector<int>& ans) {
    if (i == ans.size())
      return true;
    if (ans[i] > 0)
      return dfs(n, i + 1, mask, ans);

    // Greedily fill in `ans` in descending order.
    for (int num = n; num >= 1; --num) {
      if (mask >> num & 1)
        continue;
      if (num == 1) {
        ans[i] = num;
        if (dfs(n, i + 1, mask | 1 << num, ans))
          return true;
        ans[i] = 0;
      } else {  // num in [2, n]
        if (i + num >= ans.size() || ans[i + num] > 0)
          continue;
        ans[i] = num;
        ans[i + num] = num;
        if (dfs(n, i + 1, mask | 1 << num, ans))
          return true;
        ans[i + num] = 0;
        ans[i] = 0;
      }
    }

    return false;
  }
};
}

// 解法 3 · 回溯
// 时间 O(n!)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/construct-the-lexicographically-largest-valid-sequence.cpp
namespace method3 {
// Time:  O(n!)
// Space: O(n)

class Solution {
public:
    vector<int> constructDistancedSequence(int n) {
        vector<int> result(2 * n - 1);
        vector<bool> lookup(n + 1);
        backtracking(n, 0, &lookup, &result);
        return result;
    }

private:
    bool backtracking(int n, int i, vector<bool> *lookup, vector<int> *result) {
        if (i == size(*result)) {
            return true;
        }
        if ((*result)[i]) {
            return backtracking(n, i + 1, lookup, result);
        }
        for (int x = n; x >= 1; --x) {
            int j = (x == 1) ? i : i + x;
            if ((*lookup)[x] || j >= size(*result) || (*result)[j]) {
                continue;
            }
            (*result)[i] = (*result)[j] = x, (*lookup)[x] = true;
            if (backtracking(n, i + 1, lookup, result)) {
                return true;
            }
            (*result)[i] = (*result)[j] = 0, (*lookup)[x] = false;
            
        }
        return false;
    }
};
}

using Solution = method1::Solution;
