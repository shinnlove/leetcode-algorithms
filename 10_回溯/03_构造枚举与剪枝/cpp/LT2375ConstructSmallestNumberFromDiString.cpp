// LeetCode 2375 · 根据模式串构造最小数字 / Construct Smallest Number From DI String · Medium
// 配套笔记  ../LT_2375_回溯_根据模式串构造最小数字.md
// 手算样例 1（参数列表 → 参考结果）  ["IIIDIDDD"] → "123549876"
// 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
// 10_回溯 / 03_构造枚举与剪枝 · 全局 #1165
// https://leetcode.cn/problems/construct-smallest-number-from-di-string/
// DFS、栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2375.Construct%20Smallest%20Number%20From%20DI%20String/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2375.%20Construct%20Smallest%20Number%20From%20DI%20String
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 以 dfs(0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 要用 $1..9$ 各至多一次排出满足 $I/D$ 的最短数字串，且字典序最小。 $pattern$ 长至多 $8$，全排列不超过 $9!$，按从小到大搜索即可。 DFS 按位尝试未用数字：已有前缀时用上一个模式约束升降。先试小数字，第一次填满的串即最小解，随即停止。
// 时间复杂度 O(n!)，空间复杂度 O(n)。其中 n 表示字符串 pattern 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2375.Construct%20Smallest%20Number%20From%20DI%20String/README.md
namespace method1 {
class Solution {
public:
    string ans = "";
    string pattern;
    vector<bool> vis;
    string t = "";

    string smallestNumber(string pattern) {
        this->pattern = pattern;
        vis.assign(10, false);
        dfs(0);
        return ans;
    }

    void dfs(int u) {
        if (ans != "") return;
        if (u == pattern.size() + 1) {
            ans = t;
            return;
        }
        for (int i = 1; i < 10; ++i) {
            if (!vis[i]) {
                if (u && pattern[u - 1] == 'I' && t.back() - '0' >= i) continue;
                if (u && pattern[u - 1] == 'D' && t.back() - '0' <= i) continue;
                // 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
                vis[i] = true;
                t += to_string(i);
                dfs(u + 1);
                t.pop_back();
                vis[i] = false;
            }
        }
    }
};
}

// 解法 2 · 栈
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2375.%20Construct%20Smallest%20Number%20From%20DI%20String
namespace method2 {
class Solution {
 public:
  string smallestNumber(string pattern) {
    string ans;
    stack<char> stack{{'1'}};

    for (const char c : pattern) {
      char maxSorFar = stack.top();
      if (c == 'I')
        while (!stack.empty()) {
          // maxSorFar 是滚动维护的历史最大值。新候选 stack.top() 不能改进时保留原值。
          maxSorFar = max(maxSorFar, stack.top());
          ans += stack.top(), stack.pop();
        }
      stack.push(maxSorFar + 1);
    }

    while (!stack.empty())
      ans += stack.top(), stack.pop();

    return ans;
  }
};
}

using Solution = method1::Solution;
