// LeetCode 247 · 中心对称数 II / Strobogrammatic Number II · Medium
// 配套笔记  ../LT_0247_字符串专项_中心对称数_II.md
// 手算样例 1（参数列表 → 参考结果）  [2] → ["11","69","88","96"]
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1067
// https://leetcode.cn/problems/strobogrammatic-number-ii/
// 递归、Iteration (Level Order Traversal)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0247.Strobogrammatic%20Number%20II/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/strobogrammatic-number-ii.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// 以 dfs(u - 2) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 长度为 $n$ 的中心对称数由更短的合法串左右加配对数字得到。长度为 $1$ 只有 $0,1,8$，长度为 $0$ 为空串。 $dfs(u)$ 在 $dfs(u-2)$ 两侧加 $11,88,69,96$；仅当 $u\neq n$ 时才允许加 $00$，以免出现前导零。 若长度为 $1$，则中心对称数只有 $0, 1, 8$；若长度为 $2$，则中心对称数只有 $11, 69, 88, 96$。 我们设计递归函数 $dfs(u)$，其返回长度为 $u$ 的中心对称数。答案为 $dfs(n)$。 若 $u$ 为 $0$，返回包含一个空串的列表，即 `[""]`；若 $u$ 为 $1$，返回列表 `["0", "1", "8"]`。 若 $u$ 大于 $1$，我们对长度为 $u - 2$ 的所有中心对称数进行遍历，对于每个中心对称数 $v$，在其左右两侧分别添加 $1, 8, 6, 9$，即可得到长度为 `u` 的中心对称数。
// 时间复杂度 O(2^{n+2})。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0247.Strobogrammatic%20Number%20II/README.md
namespace method1 {
class Solution {
public:
    const vector<pair<char, char>> pairs = {{'1', '1'}, {'8', '8'}, {'6', '9'}, {'9', '6'}};

    vector<string> findStrobogrammatic(int n) {
        function<vector<string>(int)> dfs = [&](int u) {
            if (u == 0) return vector<string>{""};
            if (u == 1) return vector<string>{"0", "1", "8"};
            vector<string> ans;
            for (auto& v : dfs(u - 2)) {
                for (auto& [l, r] : pairs) ans.push_back(l + v + r);
                if (u != n) ans.push_back('0' + v + '0');
            }
            return ans;
        };
        return dfs(n);
    }
};
}

// 解法 2 · 迭代推进 (Level Order Traversal)
// Instead of recursion, we can build strobogrammatic numbers iteratively using a BFS-like approach. Start from the center and expand outward level by level. For odd-length numbers, begin with single digits (0, 1, 8). For even-length numbers, begin with an empty string. Each iteration adds two digits to the current strings, growing them symmetrically until we reach the target length.
// 时间: O(N · 5^{⌊ N/2 ⌋ + 1}) 空间: O(N · 5^{⌊ N/2 ⌋})
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/strobogrammatic-number-ii.md
namespace method2 {
class Solution {
public:
    vector<vector<char>> reversiblePairs = {
        {'0', '0'}, {'1', '1'},
        {'6', '9'}, {'8', '8'}, {'9', '6'}
    };

    vector<string> findStrobogrammatic(int n) {
        queue<string> q;
        int currStringsLength;

        // When n is even, it means when decreasing by 2 we will go till 0.
        if (n % 2 == 0) {
            // We will start with 0-digit strobogrammatic numbers.
            currStringsLength = 0;
            q.push("");
        } else {
            // We will start with 1-digit strobogrammatic numbers.
            currStringsLength = 1;
            q.push("0");
            q.push("1");
            q.push("8");
        }

        // 边界自测  令 currStringsLength 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while (currStringsLength < n) {
            currStringsLength += 2;
            for (int i = q.size(); i > 0; --i) {
                string number = q.front();
                q.pop();

                for (vector<char>& pair : reversiblePairs) {
                    if (currStringsLength != n || pair[0] != '0') {
                        q.push(pair[0] + number + pair[1]);
                    }
                }
            }
        }

        vector<string> stroboNums;
        while (!q.empty()) {
            stroboNums.push_back(q.front());
            q.pop();
        }

        return stroboNums;
    }
};
}

// 解法 3 · 逐项维护状态
// 时间 O(5^n)，空间 O(／ans／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/247.%20Strobogrammatic%20Number%20II
namespace method3 {
class Solution {
 public:
  vector<string> findStrobogrammatic(int n) {
    return helper(n, n);
  }

 private:
  vector<string> helper(int n, int k) {
    if (n == 0)
      return {""};
    if (n == 1)
      return {"0", "1", "8"};

    vector<string> ans;

    for (const string& inner : helper(n - 2, k)) {
      // 边界自测  令 n 恰好等于 k，不会进入这一分支。若改变比较符号，最小反例是什么？
      if (n < k)
        ans.push_back("0" + inner + "0");
      ans.push_back("1" + inner + "1");
      ans.push_back("6" + inner + "9");
      ans.push_back("8" + inner + "8");
      ans.push_back("9" + inner + "6");
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
